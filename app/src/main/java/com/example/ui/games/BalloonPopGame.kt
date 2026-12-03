package com.example.ui.games

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.GermanBank
import com.example.domain.IslamBank
import com.example.domain.IslamicArtBank
import com.example.domain.WordBank
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class BalloonRound(
    val prompt: String,
    val bigEmoji: String,
    val speech: String,
    val locale: String,
    val correct: String,
    val options: List<String>
)

private data class Balloon(
    val id: Int,
    val text: String,
    val correct: Boolean,
    val x: Float,
    val y: Float,
    val speed: Float,
    val color: Color,
    val popped: Boolean = false
)

private val balloonColors = listOf(
    Color(0xFFEF4444), Color(0xFF3B82F6), Color(0xFF22C55E), Color(0xFFF59E0B),
    Color(0xFFA855F7), Color(0xFFEC4899), Color(0xFF14B8A6)
)

private val goodShort = listOf("Jujur", "Antre", "Menolong", "Berbagi", "Berdoa", "Rajin belajar", "Minta maaf", "Hemat air", "Sopan", "Rapi", "Menyapa guru", "Tepat waktu")
private val badShort = listOf("Mencontek", "Berbohong", "Mengejek", "Berkelahi", "Menyerobot", "Mencuri", "Merusak", "Boros", "Malas", "Mencoret meja", "Buang sampah sembarangan")

private fun newRound(mode: String, used: Set<String>): BalloonRound {
    when (mode) {
        "en" -> {
            val pool = WordBank.englishWords.filter { it.category != "verb" && it.word !in used }
            val w = (pool.ifEmpty { WordBank.englishWords }).random()
            val wrong = WordBank.englishWords.filter { it.word != w.word }.shuffled().take(3).map { it.word }
            return BalloonRound("Pop the balloon:", w.emoji, w.word, "en-US", w.word, (wrong + w.word).shuffled())
        }
        "letter" -> {
            val w = WordBank.indoWords.filter { it.word !in used }.ifEmpty { WordBank.indoWords }.random()
            val c = w.word.first().uppercase()
            val wrong = "ABCDEGHIJKLMNOPRSTU".map { it.toString() }.filter { it != c }.shuffled().take(3)
            return BalloonRound("Huruf awal dari \"${w.word}\" adalah ...", w.emoji, "Huruf awal dari ${w.word}", "id-ID", c, (wrong + c).shuffled()).copy(correct = c)
        }
        "de" -> {
            val pool = GermanBank.words.filter { it.category !in setOf("verb", "color") && it.word !in used }
            val w = pool.ifEmpty { GermanBank.words }.random()
            val wrong = GermanBank.words.filter { it.category != "verb" && it.word != w.word }.shuffled().take(3).map { it.bare }
            return BalloonRound("Platze den Ballon! (Letuskan balon)", w.emoji, w.word, "de-DE", w.bare, (wrong + w.bare).shuffled())
        }
        "sbi" -> {
            val m = IslamicArtBank.hijriMonths
            val i = (0..10).filter { m[it + 1] !in used }.ifEmpty { (0..10).toList() }.random()
            val c = m[i + 1]
            val wrong = m.filter { it != c && it != m[i] }.shuffled().take(3)
            return BalloonRound("Bulan Hijriah sesudah ${m[i]} adalah ...", "🌙", "Bulan Hijriah sesudah ${m[i]}", "id-ID", c, (wrong + c).shuffled())
        }
        "pai" -> {
            val r = IslamBank.thayyibahSituations.filter { it[0] !in used }.ifEmpty { IslamBank.thayyibahSituations }.random()
            return BalloonRound(r[0], "🤲", r[0], "id-ID", r[1], (r.drop(2) + r[1]).shuffled()).copy(correct = r[1])
        }
        "pkn" -> {
            val g = goodShort.filter { it !in used }.ifEmpty { goodShort }.random()
            val wrong = badShort.shuffled().take(3)
            return BalloonRound("Letuskan balon SIKAP BAIK!", "😇", "Letuskan balon sikap yang baik", "id-ID", g, (wrong + g).shuffled())
        }
        else -> {
            val w = WordBank.indoWords.filter { it.word !in used }.ifEmpty { WordBank.indoWords }.random()
            val wrong = WordBank.indoWords.filter { it.word != w.word }.shuffled().take(3).map { it.word }
            return BalloonRound("Letuskan balon nama gambar ini:", w.emoji, w.word, "id-ID", w.word, (wrong + w.word).shuffled())
        }
    }
}

@Composable
fun BalloonPopGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val totalRounds = 10
    var roundIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var lives by remember { mutableIntStateOf(3) }
    var over by remember { mutableStateOf(false) }
    val used = remember { mutableSetOf<String>() }
    var round by remember { mutableStateOf(newRound(info.mode, emptySet())) }
    val balloons = remember { mutableStateListOf<Balloon>() }
    var feedback by remember { mutableStateOf("") }

    fun nextRound() {
        used.add(round.correct)
        used.add(round.prompt)
        roundIndex++
        if (roundIndex >= totalRounds || lives <= 0) {
            over = true
        } else {
            round = newRound(info.mode, used)
        }
    }

    LaunchedEffect(round, over) {
        if (over) return@LaunchedEffect
        balloons.clear()
        val n = round.options.size
        val speedBase = 0.085f + roundIndex * 0.007f
        round.options.forEachIndexed { i, text ->
            balloons.add(
                Balloon(
                    id = roundIndex * 10 + i,
                    text = text,
                    correct = text == round.correct,
                    x = (i + 0.5f) / n,
                    y = 1.05f + Random.nextFloat() * 0.35f,
                    speed = speedBase + Random.nextFloat() * 0.03f,
                    color = balloonColors[(roundIndex + i) % balloonColors.size]
                )
            )
        }
        cb.onSpeak(round.speech, round.locale)
        var last = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val dt = ((now - last) / 1_000_000_000f).coerceAtMost(0.05f)
            last = now
            for (i in balloons.indices) {
                val b = balloons[i]
                if (!b.popped) balloons[i] = b.copy(y = b.y - b.speed * dt)
            }
            val target = balloons.firstOrNull { it.correct }
            if (target != null && !target.popped && target.y < -0.3f) {
                lives--
                feedback = "Balonnya terbang! Jawabannya: ${round.correct}"
                cb.onWrong()
                delay(900)
                nextRound()
                return@LaunchedEffect
            }
        }
    }

    LaunchedEffect(feedback) {
        if (feedback.isNotEmpty()) { delay(1400); feedback = "" }
    }

    val stars = when {
        score >= 9 -> 3
        score >= 6 -> 2
        score >= 3 -> 1
        else -> 0
    }

    LaunchedEffect(over) {
        if (over) cb.onFinish(score, stars)
    }

    if (over) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Kamu meletuskan $score dari $totalRounds balon yang benar!",
            onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(
        info = info, score = score,
        status = "Ronde ${roundIndex + 1}/$totalRounds   ${livesText(lives)}",
        onExit = cb.onExit
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .clickable { cb.onSpeak(round.speech, round.locale) },
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = round.bigEmoji, fontSize = 52.sp)
                    Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                        Text(round.prompt, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = when (info.mode) { "pkn" -> "Pilih yang terpuji 👍"; "pai" -> "Pilih ucapan yang tepat 🤲"; "sbi" -> "Pilih bulan yang tepat 🌙"; else -> "Ketuk untuk dengar 🔊" },
                            style = MaterialTheme.typography.headlineSmall,
                            color = info.subject.accentColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            if (feedback.isNotEmpty()) {
                Text(
                    text = feedback,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium,
                    color = info.subject.accentColor
                )
            }
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                val w = maxWidth
                val h = maxHeight
                val balloonW = (w / (round.options.size + 0.4f)).coerceAtMost(110.dp)
                balloons.forEach { b ->
                    key(b.id) {
                        if (!b.popped) {
                            Column(
                                modifier = Modifier
                                    .offset(x = w * b.x - balloonW / 2, y = h * b.y)
                                    .width(balloonW)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null
                                    ) {
                                        val idx = balloons.indexOfFirst { it.id == b.id }
                                        if (idx < 0 || balloons[idx].popped) return@clickable
                                        balloons[idx] = balloons[idx].copy(popped = true)
                                        if (b.correct) {
                                            score++
                                            feedback = "💥 Hebat! Benar!"
                                            cb.onCorrect()
                                            nextRound()
                                        } else {
                                            lives--
                                            feedback = "Ups, bukan itu 😅"
                                            cb.onWrong()
                                            if (lives <= 0) over = true
                                        }
                                    },
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(width = balloonW, height = balloonW * 1.2f)
                                        .clip(RoundedCornerShape(percent = 50))
                                        .background(b.color),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = b.text,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = if (b.text.length > 8) 13.sp else if (b.text.length > 4) 17.sp else 24.sp,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(6.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(30.dp)
                                        .background(Color(0xFF94A3B8))
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
