package com.example.ui.games

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.IslamicArtBank
import com.example.domain.ScienceBank
import kotlinx.coroutines.delay

private data class SortItem(val emoji: String, val name: String, val bin: String)
private data class SortSet(val instruction: String, val bins: List<Pair<String, String>>, val items: List<SortItem>)

private fun buildSortSet(mode: String): SortSet = when (mode) {
    "sci_food" -> SortSet(
        "Masukkan hewan ke kelompok makanannya!",
        listOf("herbivora" to "🌿 Herbivora", "karnivora" to "🥩 Karnivora", "omnivora" to "🍽️ Omnivora"),
        ScienceBank.animals.shuffled().take(12).map { SortItem(it.emoji, it.name, it.diet) }
    )
    "sci_breathe" -> SortSet(
        "Hewan ini bernapas dengan apa?",
        listOf("paru-paru" to "🫁 Paru-paru", "insang" to "🐟 Insang", "trakea" to "🐜 Trakea"),
        ScienceBank.animals.filter { it.breathe in setOf("paru-paru", "insang", "trakea") }
            .groupBy { it.breathe }.flatMap { (_, v) -> v.shuffled().take(4) }.shuffled()
            .map { SortItem(it.emoji, it.name, it.breathe) }
    )
    "sbi" -> SortSet(
        "Kelompokkan benda seni & ibadah ini!",
        listOf("busana" to "👕 Busana", "musik" to "🥁 Alat musik", "masjid" to "🕌 Bagian masjid"),
        IslamicArtBank.items.filter { it[3] != "ibadah" }.shuffled().map { SortItem(it[1], it[0], it[3]) }
    )
    else -> SortSet(
        "Benda ini berwujud apa?",
        listOf("padat" to "🧱 Padat", "cair" to "💧 Cair", "gas" to "💨 Gas"),
        ScienceBank.matter.shuffled().take(12).map { SortItem(it[1], it[0], it[2]) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val set = remember { buildSortSet(info.mode) }
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var mistakes by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("") }
    var locked by remember { mutableStateOf(false) }
    var flashBin by remember { mutableStateOf<String?>(null) }
    var flashGood by remember { mutableStateOf(true) }
    val shake = remember { Animatable(0f) }
    val over = index >= set.items.size

    val current = set.items.getOrNull(index)

    LaunchedEffect(index) {
        current?.let { cb.onSpeak(it.name, "id-ID") }
        if (index == 0) delay(300)
    }

    var advanceKey by remember { mutableIntStateOf(0) }
    LaunchedEffect(advanceKey) {
        if (advanceKey > 0) {
            delay(700)
            flashBin = null
            feedback = ""
            index++
            locked = false
        }
    }
    var wrongKey by remember { mutableIntStateOf(0) }
    LaunchedEffect(wrongKey) {
        if (wrongKey > 0) {
            shake.snapTo(0f)
            for (x in listOf(18f, -18f, 12f, -12f, 0f)) shake.animateTo(x, spring(stiffness = Spring.StiffnessHigh))
            delay(250)
            flashBin = null
        }
    }

    val stars = when {
        mistakes <= 1 -> 3
        mistakes <= 4 -> 2
        else -> 1
    }
    LaunchedEffect(over) { if (over) cb.onFinish(score, stars) }

    if (over || current == null) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Kamu mengelompokkan $score benda dengan benar ($mistakes kali salah).",
            onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(info = info, score = score, status = "Benda ${index + 1}/${set.items.size}  •  Salah: $mistakes", onExit = cb.onExit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(set.instruction, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
            AnimatedContent(
                targetState = index,
                transitionSpec = { (scaleIn(initialScale = 0.3f) + fadeIn()) togetherWith (scaleOut(targetScale = 0.3f) + fadeOut()) },
                label = "item"
            ) { i ->
                val item = set.items.getOrNull(i) ?: return@AnimatedContent
                Surface(
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White,
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .widthIn(min = 200.dp)
                        .offset(x = shake.value.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 28.dp, vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(item.emoji, fontSize = 84.sp)
                        Text(item.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    }
                }
            }
            Text(
                text = if (feedback.isNotEmpty()) feedback else "Ketuk kotak yang tepat 👇",
                style = MaterialTheme.typography.titleMedium,
                color = info.subject.accentColor
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                set.bins.forEach { (key, label) ->
                    val highlighted = flashBin == key
                    val pulse = remember { Animatable(1f) }
                    LaunchedEffect(highlighted) {
                        if (highlighted) {
                            pulse.snapTo(1.15f)
                            pulse.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
                        }
                    }
                    Surface(
                        onClick = {
                            if (locked) return@Surface
                            if (key == current.bin) {
                                locked = true
                                score++
                                flashGood = true
                                flashBin = key
                                feedback = "✅ Benar! ${current.name} → ${label.drop(2).trim()}"
                                cb.onCorrect()
                                advanceKey++
                            } else {
                                mistakes++
                                flashGood = false
                                flashBin = key
                                feedback = "Coba lagi! 🤔"
                                cb.onWrong()
                                wrongKey++
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(120.dp)
                            .graphicsLayer {
                                scaleX = pulse.value
                                scaleY = pulse.value
                            },
                        shape = RoundedCornerShape(22.dp),
                        color = when {
                            highlighted && flashGood -> Color(0xFFDCFCE7)
                            highlighted -> Color(0xFFFEE2E2)
                            else -> info.subject.containerColor
                        },
                        border = BorderStroke(2.dp, info.subject.accentColor.copy(alpha = 0.5f)),
                        shadowElevation = 3.dp
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(6.dp)) {
                            Text(
                                label, style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Bold, color = info.subject.accentColor
                            )
                        }
                    }
                }
            }
        }
    }
}
