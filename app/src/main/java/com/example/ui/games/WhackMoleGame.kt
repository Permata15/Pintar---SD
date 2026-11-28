package com.example.ui.games

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class MathTask(val text: String, val speech: String, val answer: Int)

private fun newTask(mode: String, score: Int): MathTask {
    val hard = score >= 6
    return if (mode == "sub") {
        val a = Random.nextInt(if (hard) 8 else 3, if (hard) 21 else 11)
        val b = Random.nextInt(1, minOf(a, 10))
        MathTask("$a − $b = ?", "$a dikurangi $b", a - b)
    } else {
        val max = if (hard) 20 else 10
        val a = Random.nextInt(1, max)
        val b = Random.nextInt(1, (max - a).coerceAtLeast(1) + 1)
        MathTask("$a + $b = ?", "$a ditambah $b", a + b)
    }
}

private fun wrongAnswers(answer: Int, n: Int): List<Int> =
    ((answer - 4)..(answer + 4)).filter { it >= 0 && it != answer }.shuffled().take(n)

@Composable
fun WhackMoleGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val totalTime = 60
    var timeLeft by remember { mutableIntStateOf(totalTime) }
    var score by remember { mutableIntStateOf(0) }
    var lives by remember { mutableIntStateOf(3) }
    var over by remember { mutableStateOf(false) }
    var task by remember { mutableStateOf(newTask(info.mode, 0)) }
    val holes = remember { mutableStateListOf<Int?>().apply { repeat(9) { add(null) } } }
    var boomHole by remember { mutableIntStateOf(-1) }
    var wrongHole by remember { mutableIntStateOf(-1) }

    LaunchedEffect(Unit) {
        cb.onSpeak("Pukul tikus yang membawa jawaban benar!", "id-ID")
        while (timeLeft > 0 && !over) {
            delay(1000)
            timeLeft--
        }
        over = true
    }

    LaunchedEffect(task, over) {
        if (over) return@LaunchedEffect
        cb.onSpeak(task.speech + " sama dengan berapa?", "id-ID")
        while (!over) {
            for (i in 0 until 9) holes[i] = null
            delay(350)
            val showCount = if (score >= 8) 4 else 3
            val spots = (0 until 9).shuffled().take(showCount)
            val values = (listOf(task.answer) + wrongAnswers(task.answer, showCount - 1)).shuffled()
            spots.forEachIndexed { k, h -> holes[h] = values[k] }
            delay((2600 - score * 70).coerceAtLeast(1300).toLong())
        }
    }

    LaunchedEffect(boomHole) {
        if (boomHole >= 0) { delay(350); boomHole = -1 }
    }
    LaunchedEffect(wrongHole) {
        if (wrongHole >= 0) { delay(450); wrongHole = -1 }
    }

    val stars = when {
        score >= 12 -> 3
        score >= 7 -> 2
        score >= 3 -> 1
        else -> 0
    }

    LaunchedEffect(over) {
        if (over) cb.onFinish(score, stars)
    }

    if (over) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Kamu memukul $score tikus dengan jawaban benar!",
            onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(info = info, score = score, status = "⏱️ $timeLeft dtk   ${livesText(lives)}", onExit = cb.onExit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Text(
                    text = task.text,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = info.subject.accentColor,
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 12.dp)
                )
            }
            Text("Pukul tikus yang membawa jawabannya! 🔨", style = MaterialTheme.typography.bodyMedium)

            Column(
                modifier = Modifier.widthIn(max = 420.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (row in 0 until 3) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        for (col in 0 until 3) {
                            val idx = row * 3 + col
                            MoleHole(
                                value = holes[idx],
                                boom = boomHole == idx,
                                wrong = wrongHole == idx,
                                modifier = Modifier.weight(1f),
                                onTap = {
                                    val v = holes[idx] ?: return@MoleHole
                                    if (v == task.answer) {
                                        score++
                                        boomHole = idx
                                        holes[idx] = null
                                        cb.onCorrect()
                                        task = newTask(info.mode, score)
                                    } else {
                                        lives--
                                        wrongHole = idx
                                        holes[idx] = null
                                        cb.onWrong()
                                        if (lives <= 0) over = true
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
private fun MoleHole(value: Int?, boom: Boolean, wrong: Boolean, modifier: Modifier, onTap: () -> Unit) {
    val lastValue = remember { mutableIntStateOf(0) }
    if (value != null && lastValue.intValue != value) lastValue.intValue = value
    val lift by animateFloatAsState(targetValue = if (value != null) 0f else 1f, animationSpec = tween(220), label = "mole")
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF8BC34A))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onTap
            ),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Lubang
        Box(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(28.dp)
                .padding(bottom = 4.dp)
                .clip(CircleShape)
                .background(Color(0xFF5D4037))
        )
        if (lift < 0.99f) {
            Column(
                modifier = Modifier
                    .offset(y = (lift * 90).dp)
                    .padding(bottom = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(shape = RoundedCornerShape(10.dp), color = Color.White) {
                    Text(
                        text = "${lastValue.intValue}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                    )
                }
                Text(text = "🐭", fontSize = 40.sp)
            }
        }
        if (boom) Text("💥", fontSize = 48.sp, modifier = Modifier.align(Alignment.Center))
        if (wrong) Text("❌", fontSize = 40.sp, modifier = Modifier.align(Alignment.Center))
    }
}
