package com.example.ui.games

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.GermanBank
import com.example.domain.WordBank
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class FoodItem(val emoji: String, val id: String, val en: String, val enPlural: String, val de: String, val dePlural: String)

private val foods = listOf(
    FoodItem("🍎", "apel", "apple", "apples", "Apfel", "Äpfel"),
    FoodItem("🍌", "pisang", "banana", "bananas", "Banane", "Bananen"),
    FoodItem("🍓", "stroberi", "strawberry", "strawberries", "Erdbeere", "Erdbeeren"),
    FoodItem("🍪", "kue", "cookie", "cookies", "Keks", "Kekse"),
    FoodItem("🥕", "wortel", "carrot", "carrots", "Karotte", "Karotten")
)

private fun idNumber(n: Int): String = listOf("nol", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh")[n]

private fun requestText(mode: String, n: Int, f: FoodItem): String = when (mode) {
    "en" -> "I want ${WordBank.englishNumbers[n]} ${if (n == 1) f.en else f.enPlural}!"
    "de" -> {
        val word = if (n == 1) f.de else f.dePlural
        val num = if (n == 1) (if (f.de == "Apfel" || f.de == "Keks") "einen" else "eine") else GermanBank.numbers[n]
        "Ich möchte $num $word!"
    }
    else -> "Aku mau ${idNumber(n)} ${f.id}!"
}

private fun localeOf(mode: String) = when (mode) { "en" -> "en-US"; "de" -> "de-DE"; else -> "id-ID" }

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HungryMonsterGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val totalRounds = 8
    var roundNo by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var mistakes by remember { mutableIntStateOf(0) }
    var over by remember { mutableStateOf(false) }
    var target by remember { mutableIntStateOf(Random.nextInt(1, 6)) }
    var food by remember { mutableStateOf(foods.random()) }
    var onPlate by remember { mutableIntStateOf(0) }
    var mood by remember { mutableStateOf("👾") }
    var message by remember { mutableStateOf("") }
    val bounce = remember { Animatable(1f) }

    val request = requestText(info.mode, target, food)

    LaunchedEffect(roundNo, over) {
        if (!over) cb.onSpeak(request, localeOf(info.mode))
    }

    LaunchedEffect(mood) {
        if (mood != "👾") {
            bounce.snapTo(0.7f)
            bounce.animateTo(1f, spring(dampingRatio = Spring.DampingRatioHighBouncy, stiffness = Spring.StiffnessMedium))
        }
    }

    var wrongKey by remember { mutableIntStateOf(0) }
    LaunchedEffect(wrongKey) {
        if (wrongKey > 0) {
            delay(1200)
            onPlate = 0
            mood = "👾"
        }
    }

    var advanceKey by remember { mutableIntStateOf(0) }
    LaunchedEffect(advanceKey) {
        if (advanceKey > 0) {
            delay(1300)
            roundNo++
            if (roundNo >= totalRounds) {
                over = true
            } else {
                val maxN = if (roundNo >= 4) 10 else 5
                target = Random.nextInt(1, maxN + 1)
                food = foods.random()
                onPlate = 0
                mood = "👾"
                message = ""
            }
        }
    }

    val stars = when {
        mistakes == 0 && score == totalRounds -> 3
        score >= 6 -> 2
        score >= 3 -> 1
        else -> 0
    }
    LaunchedEffect(over) { if (over) cb.onFinish(score, stars) }

    if (over) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Monster kenyang $score kali! 😋", onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(info = info, score = score, status = "Ronde ${roundNo + 1}/$totalRounds", onExit = cb.onExit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = mood, fontSize = (96 * bounce.value).sp)
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 3.dp,
                modifier = Modifier.clickable { cb.onSpeak(request, localeOf(info.mode)) }
            ) {
                Text(
                    text = "💬 \"$request\" 🔊",
                    style = MaterialTheme.typography.titleLarge,
                    color = info.subject.accentColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                )
            }
            if (message.isNotEmpty()) {
                Text(message, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
            }

            // Piring
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(3.dp, info.subject.accentColor.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 90.dp)
                    .clickable { if (onPlate > 0) onPlate-- }
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(10.dp)) {
                    if (onPlate == 0) {
                        Text("🍽️ Piring kosong — ketuk makanan di bawah", style = MaterialTheme.typography.bodyMedium)
                    } else {
                        FlowRow(horizontalArrangement = Arrangement.Center) {
                            repeat(onPlate) { Text(food.emoji, fontSize = 30.sp) }
                        }
                    }
                }
            }
            Text("Di piring: $onPlate  (ketuk piring untuk mengurangi)", style = MaterialTheme.typography.labelMedium)

            // Keranjang makanan
            Surface(shape = RoundedCornerShape(20.dp), color = info.subject.containerColor) {
                FlowRow(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    repeat(10) {
                        Text(
                            text = food.emoji,
                            fontSize = 40.sp,
                            modifier = Modifier.clickable {
                                if (onPlate < 10 && mood == "👾") {
                                    onPlate++
                                    cb.onTap()
                                }
                            }
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = { onPlate = 0 }, modifier = Modifier.height(52.dp)) { Text("Ulangi") }
                Button(
                    onClick = {
                        if (mood != "👾") return@Button
                        if (onPlate == target) {
                            score++
                            mood = "😋"
                            message = "Nyam nyam! Terima kasih! Benar $target!"
                            cb.onCorrect()
                            advanceKey++
                        } else {
                            mistakes++
                            mood = "😕"
                            message = if (onPlate < target) "Kurang! Aku mau $target." else "Kebanyakan! Aku mau $target."
                            cb.onWrong()
                            cb.onSpeak(request, localeOf(info.mode))
                            // beri kesempatan mencoba lagi pada ronde yang sama
                            wrongKey++
                        }
                    },
                    modifier = Modifier.height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = info.subject.accentColor)
                ) {
                    Text("Beri makan! 😋", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
