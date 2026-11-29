package com.example.ui.games

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.GermanBank
import com.example.domain.WordBank
import kotlinx.coroutines.delay

private data class SpellWord(val word: String, val emoji: String, val hint: String, val locale: String)
private data class Tile(val id: Int, val letter: Char, val used: Boolean = false)

private fun pickWords(mode: String): List<SpellWord> = if (mode == "de") {
    GermanBank.words.filter { it.bare.length in 3..6 && it.category in setOf("animal", "food", "thing", "nature", "body", "clothes") && !it.bare.contains("ß") && !it.bare.contains("-") }
        .shuffled().take(6).map { SpellWord(it.bare.lowercase(), it.emoji, "${it.word} = ${it.meaning}", "de-DE") }
} else if (mode == "en") {
    WordBank.englishWords.filter { it.word.length in 3..6 && it.category in setOf("animal", "food", "thing", "nature", "body") }
        .shuffled().take(6).map { SpellWord(it.word, it.emoji, it.meaning, "en-US") }
} else {
    WordBank.indoWords.filter { it.word.length in 3..6 }
        .shuffled().take(6).map { SpellWord(it.word, it.emoji, it.syllables.joinToString(" - "), "id-ID") }
}

private fun tilesFor(word: String): List<Tile> {
    var letters = word.toList().shuffled()
    if (letters.joinToString("") == word && word.length > 1) letters = letters.reversed()
    return letters.mapIndexed { i, c -> Tile(i, c) }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun WordBuilderGame(info: GameInfo, bestScore: Int, cb: GameCallbacks) {
    val words = remember { pickWords(info.mode) }
    var wordIndex by remember { mutableIntStateOf(0) }
    var mistakes by remember { mutableIntStateOf(0) }
    var solved by remember { mutableIntStateOf(0) }
    var over by remember { mutableStateOf(false) }
    val tiles = remember { mutableStateListOf<Tile>() }
    val placed = remember { mutableStateListOf<Char>() }
    var shakeKey by remember { mutableIntStateOf(0) }
    var shakeOffset by remember { mutableIntStateOf(0) }
    var celebrating by remember { mutableStateOf(false) }

    val current = words.getOrNull(wordIndex)

    LaunchedEffect(wordIndex) {
        val w = words.getOrNull(wordIndex) ?: return@LaunchedEffect
        tiles.clear()
        tiles.addAll(tilesFor(w.word))
        placed.clear()
        celebrating = false
        cb.onSpeak(w.word, w.locale)
    }

    LaunchedEffect(shakeKey) {
        if (shakeKey > 0) {
            for (o in listOf(12, -12, 8, -8, 0)) { shakeOffset = o; delay(45) }
        }
    }

    LaunchedEffect(celebrating) {
        if (celebrating) {
            delay(1100)
            if (wordIndex + 1 >= words.size) over = true else wordIndex++
        }
    }

    val score = (solved * 3 - mistakes).coerceAtLeast(solved)
    val stars = when {
        mistakes <= 2 -> 3
        mistakes <= 6 -> 2
        else -> 1
    }

    LaunchedEffect(over) {
        if (over) cb.onFinish(score, stars)
    }

    if (over || current == null) {
        GameOverPanel(
            info = info, score = score, stars = stars, bestScore = bestScore,
            detail = "Kamu menyusun $solved kata dengan $mistakes kesalahan!",
            onReplay = cb.onReplay, onExit = cb.onExit
        )
        return
    }

    GameFrame(
        info = info, score = score,
        status = "Kata ${wordIndex + 1}/${words.size}   •   Salah: $mistakes",
        onExit = cb.onExit
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(text = if (celebrating) "🎉" else current.emoji, fontSize = 88.sp)
            Text(
                text = when (info.mode) { "en" -> "Arti: ${current.hint}"; "de" -> current.hint; else -> "Suku kata: ${current.hint}" },
                style = MaterialTheme.typography.bodyLarge,
                color = info.subject.accentColor
            )

            // Kotak jawaban
            Row(
                modifier = Modifier.offset(x = shakeOffset.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                current.word.forEachIndexed { i, _ ->
                    val ch = placed.getOrNull(i)
                    Surface(
                        modifier = Modifier.size(46.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = if (ch != null) info.subject.containerColor else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, info.subject.accentColor.copy(alpha = if (ch != null) 1f else 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = ch?.uppercase() ?: "",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = info.subject.accentColor
                            )
                        }
                    }
                }
            }

            Text(
                text = if (celebrating) "Hebat! \"${current.word}\" ✅" else "Ketuk huruf sesuai urutan",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )

            // Pilihan huruf
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                tiles.forEach { tile ->
                    Surface(
                        onClick = {
                            if (celebrating || tile.used) return@Surface
                            val expected = current.word.getOrNull(placed.size) ?: return@Surface
                            if (tile.letter == expected) {
                                placed.add(tile.letter)
                                val idx = tiles.indexOfFirst { it.id == tile.id }
                                if (idx >= 0) tiles[idx] = tile.copy(used = true)
                                if (placed.size == current.word.length) {
                                    solved++
                                    cb.onCorrect()
                                    cb.onSpeak(current.word, current.locale)
                                    celebrating = true
                                }
                            } else {
                                mistakes++
                                cb.onWrong()
                                shakeKey++
                            }
                        },
                        enabled = !tile.used,
                        modifier = Modifier.size(58.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = if (tile.used) MaterialTheme.colorScheme.surfaceVariant else info.subject.accentColor,
                        shadowElevation = if (tile.used) 0.dp else 4.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = tile.letter.uppercase(),
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (tile.used) Color.Transparent else Color.White
                            )
                        }
                    }
                }
            }

            OutlinedButton(onClick = { cb.onSpeak(current.word, current.locale) }) {
                Text("🔊 Dengarkan katanya")
            }
        }
    }
}
