package com.example.ui.games

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.domain.GermanBank
import com.example.domain.IslamBank
import com.example.domain.IslamicArtBank
import com.example.domain.WordBank
import kotlinx.coroutines.delay

private data class MemoryCard(
    val index: Int,
    val pairId: Int,
    val face: String,
    val sub: String?,
    val isPicture: Boolean,
    val speech: String,
    val locale: String
)

private fun buildDeck(mode: String): List<MemoryCard> {
    val pairs = 6
    val cards = mutableListOf<MemoryCard>()
    if (mode == "sci") {
        listOf(
            "👁️" to "Melihat", "👂" to "Mendengar", "👃" to "Mencium bau", "👅" to "Mengecap rasa",
            "✋" to "Meraba", "❤️" to "Memompa darah", "🫁" to "Bernapas", "🧠" to "Berpikir", "🦷" to "Mengunyah"
        ).shuffled().take(pairs).forEachIndexed { p, (e, fn) ->
            cards.add(MemoryCard(0, p, e, null, true, fn, "id-ID"))
            cards.add(MemoryCard(0, p, fn, null, false, fn, "id-ID"))
        }
    } else if (mode == "sbi") {
        IslamicArtBank.waliSongo.shuffled().take(pairs).forEachIndexed { p, w ->
            cards.add(MemoryCard(0, p, w[0], null, false, w[0], "id-ID"))
            cards.add(MemoryCard(0, p, w[1], null, false, w[1], "id-ID"))
        }
    } else if (mode == "de") {
        GermanBank.words.filter { it.category in setOf("animal", "food", "thing", "nature", "clothes") }
            .shuffled().distinctBy { it.emoji }.take(pairs).forEachIndexed { p, w ->
                cards.add(MemoryCard(0, p, w.emoji, null, true, w.meaning, "id-ID"))
                cards.add(MemoryCard(0, p, w.word, w.meaning, false, w.word, "de-DE"))
            }
    } else if (mode == "pai") {
        IslamBank.asmaulHusna.shuffled().take(pairs).forEachIndexed { p, (name, meaning) ->
            cards.add(MemoryCard(0, p, name, null, false, name, "id-ID"))
            cards.add(MemoryCard(0, p, meaning, null, false, meaning, "id-ID"))
        }
    } else if (mode == "ar") {
        WordBank.arabicWords.filter { it.category != "number" }.shuffled().distinctBy { it.emoji }.take(pairs).forEachIndexed { p, w ->
            cards.add(MemoryCard(0, p, w.emoji, w.meaning, true, w.meaning, "id-ID"))
            cards.add(MemoryCard(0, p, w.arabic, w.latin, false, w.arabic, "ar-SA"))
        }
    } else {
        WordBank.englishWords.filter { it.category in setOf("animal", "food", "thing", "nature") }
            .shuffled().distinctBy { it.emoji }.take(pairs).forEachIndexed { p, w ->
                cards.add(MemoryCard(0, p, w.emoji, null, true, w.meaning, "id-ID"))
                cards.add(MemoryCard(0, p, w.word, w.meaning, false, w.word, "en-US"))
            }
    }
    return cards.shuffled().mapIndexed { i, c -> c.copy(index = i) }
}

@Composable
fun MemoryMatchGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val deck = remember { buildDeck(info.mode) }
    val flipped = remember { mutableStateListOf<Int>() }
    val matched = remember { mutableStateListOf<Int>() }
    var moves by remember { mutableIntStateOf(0) }
    var locked by remember { mutableStateOf(false) }
    var mismatchKey by remember { mutableIntStateOf(0) }
    var seconds by remember { mutableIntStateOf(0) }
    val pairCount = deck.size / 2
    val over = matched.size == deck.size

    LaunchedEffect(Unit) {
        cb.onSpeak("Cari pasangan gambar dan katanya!", "id-ID")
        while (true) {
            delay(1000)
            if (matched.size == deck.size) break
            seconds++
        }
    }

    LaunchedEffect(mismatchKey) {
        if (mismatchKey > 0) {
            delay(900)
            flipped.clear()
            locked = false
        }
    }

    val score = (pairCount * 4 - (moves - pairCount)).coerceAtLeast(pairCount)
    val stars = when {
        moves <= 10 -> 3
        moves <= 16 -> 2
        else -> 1
    }

    LaunchedEffect(over) {
        if (over) {
            delay(500)
            cb.onFinish(score, stars)
        }
    }

    if (over) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Semua $pairCount pasangan ditemukan dalam $moves langkah ($seconds detik)!",
            onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(
        info = info, score = matched.size / 2,
        status = "Langkah: $moves   •   ⏱️ $seconds dtk",
        onExit = cb.onExit
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Buka 2 kartu: cocokkan gambar dengan katanya!", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
            Column(
                modifier = Modifier.widthIn(max = 460.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                deck.chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { card ->
                            val faceUp = card.index in flipped || card.index in matched
                            FlipCard(
                                card = card,
                                faceUp = faceUp,
                                isMatched = card.index in matched,
                                accent = info.subject.accentColor,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    if (locked || faceUp) return@FlipCard
                                    flipped.add(card.index)
                                    cb.onSpeak(card.speech, card.locale)
                                    if (flipped.size == 2) {
                                        moves++
                                        val a = deck[flipped[0]]
                                        val b = deck[flipped[1]]
                                        if (a.pairId == b.pairId) {
                                            matched.add(a.index)
                                            matched.add(b.index)
                                            flipped.clear()
                                            cb.onCorrect()
                                        } else {
                                            locked = true
                                            cb.onWrong()
                                            mismatchKey++
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlipCard(
    card: MemoryCard,
    faceUp: Boolean,
    isMatched: Boolean,
    accent: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val rotation by animateFloatAsState(if (faceUp) 180f else 0f, tween(300), label = "flip")
    val showFace = rotation > 90f
    Surface(
        modifier = modifier
            .aspectRatio(0.8f)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = if (!showFace) accent else if (isMatched) Color(0xFFDCFCE7) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, if (isMatched) Color(0xFF16A34A) else accent.copy(alpha = 0.5f)),
        shadowElevation = 3.dp
    ) {
        Box(
            modifier = Modifier.graphicsLayer { rotationY = if (showFace) 180f else 0f },
            contentAlignment = Alignment.Center
        ) {
            if (!showFace) {
                Text("❓", fontSize = 34.sp)
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(4.dp)) {
                    Text(
                        text = card.face,
                        fontSize = if (card.isPicture) 44.sp else if (card.face.length > 14) 13.sp else if (card.face.length > 7) 16.sp else 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (!card.isPicture && card.sub != null) {
                        Text(card.sub, style = MaterialTheme.typography.labelSmall, color = accent, textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}
