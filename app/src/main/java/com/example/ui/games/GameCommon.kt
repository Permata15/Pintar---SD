package com.example.ui.games

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.Subject
import com.example.ui.components.StarRatingRow

enum class GameKind { WHACK, BALLOON, MEMORY, WORD_BUILDER, CATCH, MONSTER, SORT }

data class GameInfo(
    val id: String,
    val kind: GameKind,
    val mode: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val subject: Subject,
    val skill: String
)

object GameCatalog {
    val all: List<GameInfo> = listOf(
        GameInfo("whack_add", GameKind.WHACK, "add", "Pukul Tikus Tambah", "Pukul tikus yang membawa hasil penjumlahan yang benar!", "🔨", Subject.MATH, "Penjumlahan"),
        GameInfo("whack_sub", GameKind.WHACK, "sub", "Pukul Tikus Kurang", "Pukul tikus dengan hasil pengurangan yang tepat!", "🐭", Subject.MATH, "Pengurangan"),
        GameInfo("balloon_id", GameKind.BALLOON, "id", "Letuskan Balon Kata", "Letuskan balon yang bertuliskan nama gambar", "🎈", Subject.INDONESIAN, "Membaca kata"),
        GameInfo("balloon_letter", GameKind.BALLOON, "letter", "Balon Huruf Awal", "Letuskan balon huruf awal nama gambar", "🅰️", Subject.INDONESIAN, "Huruf awal"),
        GameInfo("balloon_en", GameKind.BALLOON, "en", "Pop the Balloon!", "Letuskan balon kata bahasa Inggris yang benar", "🎈", Subject.ENGLISH, "English words"),
        GameInfo("balloon_pkn", GameKind.BALLOON, "pkn", "Balon Sikap Baik", "Letuskan balon yang berisi sikap terpuji", "😇", Subject.PKN, "Sikap terpuji"),
        GameInfo("memory_en", GameKind.MEMORY, "en", "Kartu Pasangan Inggris", "Cocokkan gambar dengan kata bahasa Inggris", "🃏", Subject.ENGLISH, "Kosakata Inggris"),
        GameInfo("memory_ar", GameKind.MEMORY, "ar", "Kartu Pasangan Arab", "Cocokkan gambar dengan kosakata bahasa Arab", "🌙", Subject.ARABIC, "Kosakata Arab"),
        GameInfo("word_id", GameKind.WORD_BUILDER, "id", "Susun Huruf", "Susun huruf menjadi nama benda di gambar", "🔤", Subject.INDONESIAN, "Mengeja kata"),
        GameInfo("word_en", GameKind.WORD_BUILDER, "en", "Spell It!", "Susun huruf menjadi kata bahasa Inggris", "🔠", Subject.ENGLISH, "English spelling"),
        GameInfo("catch_math", GameKind.CATCH, "math", "Tangkap Jawaban", "Geser keranjang, tangkap hasil hitungan yang benar!", "🧺", Subject.MATH, "Tambah & kurang"),
        GameInfo("catch_en", GameKind.CATCH, "en", "Catch the Word!", "Tangkap kata bahasa Inggris untuk gambar", "🧺", Subject.ENGLISH, "English words"),
        GameInfo("catch_de", GameKind.CATCH, "de", "Fang die Zahl!", "Tangkap angka dalam bahasa Jerman", "🧺", Subject.GERMAN, "Zahlen 1-20"),
        GameInfo("monster_id", GameKind.MONSTER, "id", "Monster Lapar", "Beri makan monster sesuai jumlah yang dia minta", "👾", Subject.MATH, "Membilang 1-10"),
        GameInfo("monster_en", GameKind.MONSTER, "en", "Hungry Monster", "Dengarkan angka bahasa Inggris lalu beri makan monster", "👾", Subject.ENGLISH, "Numbers 1-10"),
        GameInfo("monster_de", GameKind.MONSTER, "de", "Hungriges Monster", "Dengarkan angka bahasa Jerman lalu beri makan monster", "👾", Subject.GERMAN, "Zahlen 1-10"),
        GameInfo("balloon_de", GameKind.BALLOON, "de", "Luftballon Deutsch", "Letuskan balon kata bahasa Jerman untuk gambar", "🎈", Subject.GERMAN, "Wörter"),
        GameInfo("memory_de", GameKind.MEMORY, "de", "Kartu Pasangan Jerman", "Cocokkan gambar dengan kata bahasa Jerman", "🃏", Subject.GERMAN, "Wortschatz"),
        GameInfo("word_de", GameKind.WORD_BUILDER, "de", "Buchstaben-Spiel", "Susun huruf menjadi kata bahasa Jerman", "🔤", Subject.GERMAN, "Mengeja"),
        GameInfo("balloon_pai", GameKind.BALLOON, "pai", "Balon Kalimat Thayyibah", "Letuskan balon ucapan yang tepat untuk tiap keadaan", "🤲", Subject.ISLAMIC, "Kalimat thayyibah"),
        GameInfo("memory_pai", GameKind.MEMORY, "pai", "Pasangan Asmaul Husna", "Cocokkan nama Asmaul Husna dengan artinya", "🌙", Subject.ISLAMIC, "Asmaul Husna"),
        GameInfo("sort_matter", GameKind.SORT, "sci_matter", "Sortir Wujud Benda", "Masukkan benda ke kotak padat, cair, atau gas", "🧊", Subject.SCIENCE, "Wujud benda"),
        GameInfo("sort_food", GameKind.SORT, "sci_food", "Sortir Makanan Hewan", "Herbivora, karnivora, atau omnivora?", "🦁", Subject.SCIENCE, "Jenis makanan hewan"),
        GameInfo("sort_breathe", GameKind.SORT, "sci_breathe", "Sortir Alat Napas", "Paru-paru, insang, atau trakea?", "🫁", Subject.SCIENCE, "Alat pernapasan"),
        GameInfo("catch_sci", GameKind.CATCH, "sci", "Tangkap Makhluk Hidup", "Geser keranjang, tangkap yang termasuk makhluk hidup", "🌱", Subject.SCIENCE, "Ciri makhluk hidup"),
        GameInfo("memory_sci", GameKind.MEMORY, "sci", "Pasangan Organ Tubuh", "Cocokkan organ tubuh dengan fungsinya", "🧠", Subject.SCIENCE, "Organ tubuh"),
        GameInfo("sort_sbi", GameKind.SORT, "sbi", "Sortir Seni & Masjid", "Busana, alat musik, atau bagian masjid?", "🕌", Subject.ISLAMIC_ART, "Benda seni islami"),
        GameInfo("balloon_sbi", GameKind.BALLOON, "sbi", "Balon Bulan Hijriah", "Letuskan balon nama bulan Hijriah yang tepat", "🌙", Subject.ISLAMIC_ART, "Kalender Hijriah"),
        GameInfo("memory_sbi", GameKind.MEMORY, "sbi", "Pasangan Wali Songo", "Cocokkan nama Wali Songo dengan nama aslinya", "🌟", Subject.ISLAMIC_ART, "Wali Songo")
    )

    fun byId(id: String): GameInfo = all.firstOrNull { it.id == id } ?: all.first()
}

/** Penghubung game ke suara, efek bunyi & penyimpanan skor. */
class GameCallbacks(
    val onCorrect: () -> Unit,
    val onWrong: () -> Unit,
    val onTap: () -> Unit,
    val onSpeak: (text: String, locale: String) -> Unit,
    val onFinish: (score: Int, stars: Int) -> Unit,
    val onReplay: () -> Unit,
    val onExit: () -> Unit
)

@Composable
fun GameFrame(
    info: GameInfo,
    score: Int,
    status: String,
    onExit: () -> Unit,
    content: @Composable BoxScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(info.subject.containerColor.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onExit, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Rounded.Close, contentDescription = "Keluar game")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${info.emoji} ${info.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = info.subject.accentColor,
                    maxLines = 1
                )
                Text(text = status, style = MaterialTheme.typography.labelMedium)
            }
            Surface(shape = RoundedCornerShape(50), color = info.subject.accentColor) {
                Text(
                    text = "⭐ $score",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            content = content
        )
    }
}

@Composable
fun GameOverPanel(
    info: GameInfo,
    score: Int,
    stars: Int,
    bestScore: Int,
    detail: String,
    onReplay: () -> Unit,
    onExit: () -> Unit
) {
    val pop = remember { Animatable(0.4f) }
    LaunchedEffect(Unit) {
        pop.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = if (stars >= 2) "🏆" else "💪", fontSize = (80 * pop.value).sp)
            StarRatingRow(stars = stars, starSize = 40.dp)
            Text(
                text = when (stars) {
                    3 -> "Hebat Sekali!"
                    2 -> "Bagus! Kamu Pintar!"
                    1 -> "Lumayan! Ayo coba lagi!"
                    else -> "Jangan menyerah, coba lagi ya!"
                },
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
            Text(text = detail, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
            Surface(shape = RoundedCornerShape(20.dp), color = info.subject.containerColor) {
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Skor: $score", style = MaterialTheme.typography.headlineSmall, color = info.subject.accentColor, fontWeight = FontWeight.Bold)
                    Text("Skor terbaik: ${maxOf(bestScore, score)}", style = MaterialTheme.typography.labelLarge)
                    Text("+${score * 2 + stars * 5} Poin Bintang", style = MaterialTheme.typography.labelLarge, color = info.subject.accentColor)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onExit, modifier = Modifier.height(52.dp)) {
                    Text("Kembali", style = MaterialTheme.typography.titleMedium)
                }
                Button(
                    onClick = onReplay,
                    modifier = Modifier.height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = info.subject.accentColor)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Main Lagi", style = MaterialTheme.typography.titleMedium, color = Color.White)
                }
            }
        }
    }
}

fun livesText(lives: Int, max: Int = 3): String = "❤️".repeat(lives.coerceAtLeast(0)) + "🤍".repeat((max - lives).coerceAtLeast(0))
