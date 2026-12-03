package com.example.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Brightness3
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Diversity3
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.ArabicAccent
import com.example.ui.theme.ArabicContainer
import com.example.ui.theme.EnglishAccent
import com.example.ui.theme.EnglishContainer
import com.example.ui.theme.GermanAccent
import com.example.ui.theme.GermanContainer
import com.example.ui.theme.IslamicAccent
import com.example.ui.theme.IslamicContainer
import com.example.ui.theme.IslamicArtAccent
import com.example.ui.theme.IslamicArtContainer
import com.example.ui.theme.ScienceAccent
import com.example.ui.theme.ScienceContainer
import com.example.ui.theme.IndonesianAccent
import com.example.ui.theme.IndonesianContainer
import com.example.ui.theme.MathAccent
import com.example.ui.theme.MathContainer
import com.example.ui.theme.PknAccent
import com.example.ui.theme.PknContainer

enum class Subject(
    val title: String,
    val subtitle: String,
    val mascotTip: String,
    val emoji: String,
    val accentColor: Color,
    val containerColor: Color,
    val icon: ImageVector
) {
    MATH(
        title = "Matematika",
        subtitle = "Berhitung, tambah, kurang & bentuk",
        mascotTip = "Hitung gambar apel dan bintang pelan-pelan ya!",
        emoji = "🧮",
        accentColor = MathAccent,
        containerColor = MathContainer,
        icon = Icons.Rounded.Calculate
    ),
    INDONESIAN(
        title = "Bahasa Indonesia",
        subtitle = "Huruf, suku kata & kalimat ceria",
        mascotTip = "Ketuk tombol suara untuk mendengar bunyi katanya!",
        emoji = "📖",
        accentColor = IndonesianAccent,
        containerColor = IndonesianContainer,
        icon = Icons.Rounded.MenuBook
    ),
    ENGLISH(
        title = "Bahasa Inggris",
        subtitle = "Colors, numbers, animals & greetings",
        mascotTip = "Ayo tirukan pengucapan bahasa Inggrisnya!",
        emoji = "🌍",
        accentColor = EnglishAccent,
        containerColor = EnglishContainer,
        icon = Icons.Rounded.Translate
    ),
    ARABIC(
        title = "Bahasa Arab",
        subtitle = "Huruf hijaiyah, angka & kosakata",
        mascotTip = "Perhatikan tulisan Arab dan dengarkan suaranya!",
        emoji = "🌙",
        accentColor = ArabicAccent,
        containerColor = ArabicContainer,
        icon = Icons.Rounded.AutoStories
    ),
    PKN(
        title = "PKN Pancasila",
        subtitle = "Simbol sila, aturan & sikap terpuji",
        mascotTip = "Anak hebat selalu jujur, tertib, dan suka berbagi!",
        emoji = "🇮🇩",
        accentColor = PknAccent,
        containerColor = PknContainer,
        icon = Icons.Rounded.Diversity3
    ),
    GERMAN(
        title = "Bahasa Jerman Kids",
        subtitle = "Farben, Zahlen, Tiere & Hallo!",
        mascotTip = "Hallo! Dengarkan dan tirukan bahasa Jermannya ya!",
        emoji = "🇩🇪",
        accentColor = GermanAccent,
        containerColor = GermanContainer,
        icon = Icons.Rounded.Language
    ),
    ISLAMIC(
        title = "Pendidikan Agama Islam",
        subtitle = "Rukun Islam, doa harian & kisah nabi",
        mascotTip = "Bismillah dulu sebelum mulai belajar ya!",
        emoji = "🕌",
        accentColor = IslamicAccent,
        containerColor = IslamicContainer,
        icon = Icons.Rounded.Brightness3
    ),
    SCIENCE(
        title = "Sains (IPA)",
        subtitle = "Kelas 1-6 • tubuh, hewan, tumbuhan, energi & tata surya",
        mascotTip = "Ayo jadi ilmuwan cilik! Amati dan cari tahu ya!",
        emoji = "🔬",
        accentColor = ScienceAccent,
        containerColor = ScienceContainer,
        icon = Icons.Rounded.Science
    ),
    ISLAMIC_ART(
        title = "Seni Budaya Islam",
        subtitle = "Kelas 1-6 • kaligrafi, masjid, musik & tradisi islami",
        mascotTip = "Seni Islam itu indah! Yuk kenali kaligrafi dan tradisinya!",
        emoji = "🎨",
        accentColor = IslamicArtAccent,
        containerColor = IslamicArtContainer,
        icon = Icons.Rounded.Palette
    )
}

/**
 * Jenjang belajar 1..25. Setiap jenjang berisi 15 soal.
 * Dibuat sebagai class (bukan enum) agar jumlah jenjang mudah diatur.
 */
class DifficultyTier private constructor(val level: Int) {

    private val bandIndex: Int get() = (level - 1) / 5   // 0..4

    val bandName: String
        get() = listOf("Pemula", "Penjelajah", "Mahir", "Jagoan", "Juara").getOrElse(bandIndex) { "Juara" }

    val title: String get() = "Jenjang $level: $bandName"

    val ageLabel: String
        get() = listOf(
            "Awal Kelas 1", "Kelas 1 Semester 1", "Kelas 1 Tengah",
            "Kelas 1 Semester 2", "Tantangan Bintang"
        ).getOrElse(bandIndex) { "Tantangan Bintang" }

    val description: String
        get() = "Raih 2 bintang untuk membuka jenjang berikutnya"

    val pointsPerCorrect: Int get() = 10 + bandIndex * 2

    val badgeEmoji: String
        get() = listOf("🌱", "🌿", "🚀", "⚡", "👑").getOrElse(bandIndex) { "👑" }

    val isMilestone: Boolean get() = level % 5 == 0

    override fun equals(other: Any?): Boolean = other is DifficultyTier && other.level == level
    override fun hashCode(): Int = level
    override fun toString(): String = "Jenjang $level"

    companion object {
        const val MAX_LEVEL = 25
        const val QUESTIONS_PER_LEVEL = 15

        val entries: List<DifficultyTier> = (1..MAX_LEVEL).map { DifficultyTier(it) }

        val LEVEL_1: DifficultyTier = entries[0]
        val LEVEL_2: DifficultyTier = entries[1]
        val LEVEL_3: DifficultyTier = entries[2]
        val LAST: DifficultyTier = entries[MAX_LEVEL - 1]

        fun fromLevel(level: Int): DifficultyTier = entries[level.coerceIn(1, MAX_LEVEL) - 1]
    }
}
