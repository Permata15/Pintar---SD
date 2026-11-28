package com.example.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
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
    )
}

enum class DifficultyTier(
    val level: Int,
    val title: String,
    val ageLabel: String,
    val description: String,
    val pointsPerCorrect: Int,
    val badgeEmoji: String
) {
    LEVEL_1(
        level = 1,
        title = "Jenjang 1: Pemula",
        ageLabel = "Awal Kelas 1 (6-7 Thn)",
        description = "Pengenalan dasar dengan bantuan visual & suara",
        pointsPerCorrect = 10,
        badgeEmoji = "🌱"
    ),
    LEVEL_2(
        level = 2,
        title = "Jenjang 2: Mahir",
        ageLabel = "Kelas 1 Menengah",
        description = "Latihan kata, berhitung hingga 20 & kebiasaan baik",
        pointsPerCorrect = 15,
        badgeEmoji = "🚀"
    ),
    LEVEL_3(
        level = 3,
        title = "Jenjang 3: Juara",
        ageLabel = "Tantangan Bintang",
        description = "Soal cerita, kalimat lengkap & penerapan sehari-hari",
        pointsPerCorrect = 20,
        badgeEmoji = "👑"
    );

    companion object {
        fun fromLevel(level: Int): DifficultyTier =
            entries.firstOrNull { it.level == level } ?: LEVEL_1
    }
}
