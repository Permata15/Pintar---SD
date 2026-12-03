package com.example.ui.games

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.GermanBank
import com.example.domain.WordBank
import kotlin.random.Random

private data class CatchRound(val prompt: String, val speech: String, val locale: String, val correct: String, val wrong: List<String>)

private data class Falling(val id: Int, val text: String, val correct: Boolean, val x: Float, val y: Float, val speed: Float, val done: Boolean = false)

private val livingThings = listOf("🐱 Kucing", "🌳 Pohon", "🐟 Ikan", "🌻 Bunga", "🐦 Burung", "🐛 Ulat", "🍄 Jamur", "🐸 Katak", "🌵 Kaktus", "🐝 Lebah")
private val nonLiving = listOf("🪨 Batu", "🪑 Kursi", "🚗 Mobil", "📘 Buku", "⚽ Bola", "✏️ Pensil", "🧸 Boneka", "⏰ Jam", "🎈 Balon", "🥄 Sendok")

private fun newCatchRound(mode: String, score: Int): CatchRound = when (mode) {
    "sci" -> {
        val c = livingThings.random()
        CatchRound("Tangkap MAKHLUK HIDUP! 🌱", "Tangkap makhluk hidup", "id-ID", c, nonLiving.shuffled().take(3))
    }
    "en" -> {
        val w = WordBank.englishWords.filter { it.category in setOf("animal", "food", "thing") }.random()
        val wrong = WordBank.englishWords.filter { it.word != w.word && it.word.length <= 9 }.shuffled().take(3).map { it.word }
        CatchRound("Tangkap kata untuk ${w.emoji}", w.word, "en-US", w.word, wrong)
    }
    "de" -> {
        val n = Random.nextInt(1, if (score > 5) 21 else 11)
        val wrong = (1..20).filter { it != n }.shuffled().take(3).map { GermanBank.numbers[it] }
        CatchRound("Tangkap angka $n dalam bahasa Jerman!", GermanBank.numbers[n], "de-DE", GermanBank.numbers[n], wrong)
    }
    else -> {
        val hard = score >= 6
        if (Random.nextBoolean()) {
            val max = if (hard) 20 else 10
            val a = Random.nextInt(1, max)
            val b = Random.nextInt(1, (max - a).coerceAtLeast(1) + 1)
            val ans = a + b
            CatchRound("$a + $b = ?", "$a ditambah $b", "id-ID", "$ans", ((ans - 4)..(ans + 4)).filter { it >= 0 && it != ans }.shuffled().take(3).map { "$it" })
        } else {
            val a = Random.nextInt(if (hard) 8 else 3, if (hard) 21 else 11)
            val b = Random.nextInt(1, minOf(a, 10))
            val ans = a - b
            CatchRound("$a − $b = ?", "$a dikurangi $b", "id-ID", "$ans", ((ans - 4)..(ans + 4)).filter { it >= 0 && it != ans }.shuffled().take(3).map { "$it" })
        }
    }
}

@Composable
fun CatchGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val totalRounds = 12
    var score by remember { mutableIntStateOf(0) }
    var lives by remember { mutableIntStateOf(3) }
    var roundNo by remember { mutableIntStateOf(0) }
    var over by remember { mutableStateOf(false) }
    var round by remember { mutableStateOf(newCatchRound(info.mode, 0)) }
    var basketX by remember { mutableFloatStateOf(0.5f) }
    val items = remember { mutableStateListOf<Falling>() }
    var flash by remember { mutableStateOf("") }

    fun next(correct: Boolean) {
        if (correct) score++
        roundNo++
        if (roundNo >= totalRounds || lives <= 0) over = true else round = newCatchRound(info.mode, score)
    }

    LaunchedEffect(round, over) {
        if (over) return@LaunchedEffect
        items.clear()
        cb.onSpeak(round.speech, round.locale)
        val options = (round.wrong + round.correct).shuffled()
        val lanes = listOf(0.12f, 0.37f, 0.63f, 0.88f).shuffled()
        options.forEachIndexed { i, t ->
            items.add(
                Falling(
                    id = roundNo * 10 + i, text = t, correct = t == round.correct, x = lanes[i % lanes.size],
                    y = -0.15f - i * 0.22f - Random.nextFloat() * 0.1f,
                    speed = 0.16f + roundNo * 0.01f
                )
            )
        }
        var last = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val dt = ((now - last) / 1e9f).coerceAtMost(0.05f)
            last = now
            for (i in items.indices) {
                val f = items[i]
                if (f.done) continue
                val ny = f.y + f.speed * dt
                if (ny >= 0.82f && f.y < 0.82f && kotlin.math.abs(f.x - basketX) < 0.14f) {
                    items[i] = f.copy(y = ny, done = true)
                    if (f.correct) {
                        flash = "✅ Hebat!"
                        cb.onCorrect()
                        next(true)
                    } else {
                        lives--
                        flash = "❌ Bukan itu"
                        cb.onWrong()
                        if (lives <= 0) over = true
                    }
                    if (f.correct || over) return@LaunchedEffect
                } else {
                    items[i] = f.copy(y = ny, done = ny > 1.1f)
                }
            }
            if (items.all { it.done }) {
                // Jawaban benar terlewat: ulangi soal yang sama dengan sedikit penalti
                flash = "Ups, jawabannya ${round.correct}"
                cb.onWrong()
                next(false)
                return@LaunchedEffect
            }
        }
    }

    LaunchedEffect(flash) {
        if (flash.isNotEmpty()) { kotlinx.coroutines.delay(1000); flash = "" }
    }

    val stars = when {
        score >= 10 -> 3
        score >= 7 -> 2
        score >= 3 -> 1
        else -> 0
    }
    LaunchedEffect(over) { if (over) cb.onFinish(score, stars) }

    if (over) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Kamu menangkap $score jawaban benar!", onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(info = info, score = score, status = "Soal ${roundNo + 1}/$totalRounds   ${livesText(lives)}", onExit = cb.onExit) {
        Column(modifier = Modifier.fillMaxSize()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 3.dp
            ) {
                Text(
                    text = round.prompt,
                    fontSize = if (round.prompt.length > 14) 20.sp else 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = info.subject.accentColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(12.dp).fillMaxWidth()
                )
            }
            Text(
                text = if (flash.isNotEmpty()) flash else "Geser keranjang 🧺 untuk menangkap jawaban!",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleSmall
            )
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Brush.verticalGradient(listOf(Color(0xFFE0F2FE), Color(0xFFDCFCE7))))
                    .pointerInput(Unit) {
                        detectDragGestures { change, drag ->
                            change.consume()
                            basketX = (basketX + drag.x / size.width).coerceIn(0.08f, 0.92f)
                        }
                    }
                    .pointerInput(Unit) {
                        detectTapGestures { pos -> basketX = (pos.x / size.width).coerceIn(0.08f, 0.92f) }
                    }
            ) {
                val w = maxWidth
                val h = maxHeight
                items.forEach { f ->
                    key(f.id) {
                        if (!f.done && f.y > -0.2f) {
                            Box(
                                modifier = Modifier
                                    .offset(x = w * f.x - 38.dp, y = h * f.y)
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(if (f.text.length > 6) Color(0xFF8B5CF6) else Color(0xFFF97316)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    f.text, color = Color.White, fontWeight = FontWeight.Bold,
                                    fontSize = if (f.text.length > 7) 12.sp else if (f.text.length > 3) 16.sp else 26.sp,
                                    textAlign = TextAlign.Center, modifier = Modifier.padding(4.dp)
                                )
                            }
                        }
                    }
                }
                Text(
                    text = "🧺",
                    fontSize = 64.sp,
                    modifier = Modifier.offset(x = w * basketX - 36.dp, y = h * 0.82f)
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(10.dp)
                        .background(Color(0xFF86EFAC))
                )
            }
        }
    }
}
