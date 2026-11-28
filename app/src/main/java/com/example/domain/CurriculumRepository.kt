package com.example.domain

object CurriculumRepository {

    private val allQuestions: List<QuizQuestion> =
        CurriculumMathAndPkn.mathQuestions +
            CurriculumLanguages.indonesianQuestions +
            CurriculumLanguages.englishQuestions +
            CurriculumLanguages.arabicQuestions +
            CurriculumMathAndPkn.pknQuestions

    fun getQuizSession(subject: Subject, tier: DifficultyTier): List<QuizQuestion> {
        val matching = allQuestions.filter { it.subject == subject && it.tier == tier }
        return matching.shuffled().take(6).map { question ->
            // Shuffle options while preserving correctIndex accurately
            val indexed = question.options.mapIndexed { idx, opt -> idx to opt }.shuffled()
            val newCorrectIndex = indexed.indexOfFirst { it.first == question.correctIndex }
            question.copy(
                options = indexed.map { it.second },
                correctIndex = newCorrectIndex
            )
        }
    }

    fun getFlashCards(subject: Subject): List<FlashCardItem> = when (subject) {
        Subject.MATH -> listOf(
            FlashCardItem("m1", "1 - 5", "Satu, Dua, Tiga, Empat, Lima", "Angka dasar pertama", "🖐️", "Satu, dua, tiga, empat, lima", "id-ID"),
            FlashCardItem("m2", "6 - 10", "Enam, Tujuh, Delapan, Sembilan, Sepuluh", "Angka lanjutan", "🔟", "Enam, tujuh, delapan, sembilan, sepuluh", "id-ID"),
            FlashCardItem("m3", "5 + 3 = 8", "Tambah (+)", "Menggabungkan dua kelompok benda", "➕", "Lima ditambah tiga sama dengan delapan", "id-ID"),
            FlashCardItem("m4", "9 - 4 = 5", "Kurang (-)", "Mengambil sebagian benda", "➖", "Sembilan dikurangi empat sama dengan lima", "id-ID")
        )
        Subject.INDONESIAN -> listOf(
            FlashCardItem("i1", "A I U E O", "Huruf Vokal", "Bunyi hidup dalam setiap kata", "🔤", "A, I, U, E, O", "id-ID"),
            FlashCardItem("i2", "bu - ku", "Buku", "Gabungan dua suku kata", "📘", "Bu, ku. Buku", "id-ID"),
            FlashCardItem("i3", "ma - ta", "Mata", "Panca indra untuk melihat", "👀", "Ma, ta. Mata", "id-ID"),
            FlashCardItem("i4", "Terima Kasih", "Kata Ajaib", "Ucapkan saat menerima kebaikan", "🙏", "Terima kasih", "id-ID")
        )
        Subject.ENGLISH -> listOf(
            FlashCardItem("e1", "Red • Blue", "Merah • Biru", "Nama warna dasar", "🎨", "Red, Blue", "en-US"),
            FlashCardItem("e2", "Cat • Bird", "Kucing • Burung", "Nama hewan lucu", "🐱", "Cat, Bird", "en-US"),
            FlashCardItem("e3", "Good Morning", "Selamat Pagi", "Sapaan di pagi hari", "🌅", "Good morning", "en-US"),
            FlashCardItem("e4", "Thank You", "Terima Kasih", "Ucapan sopan kepada teman", "💛", "Thank you", "en-US")
        )
        Subject.ARABIC -> listOf(
            FlashCardItem("a1", "وَاحِدٌ", "Wāḥidun", "Satu (1)", "1️⃣", "وَاحِدٌ", "ar-SA"),
            FlashCardItem("a2", "اِثْنَانِ", "Isnāni", "Dua (2)", "2️⃣", "اِثْنَانِ", "ar-SA"),
            FlashCardItem("a3", "أُمِّي", "Ummī", "Ibuku", "👩", "أُمِّي", "ar-SA"),
            FlashCardItem("a4", "كِتَابٌ", "Kitābun", "Buku", "📘", "كِتَابٌ", "ar-SA")
        )
        Subject.PKN -> listOf(
            FlashCardItem("p1", "⭐ Bintang", "Sila Ke-1", "Ketuhanan Yang Maha Esa", "🙏", "Sila pertama, Ketuhanan Yang Maha Esa, lambangnya Bintang", "id-ID"),
            FlashCardItem("p2", "⛓️ Rantai", "Sila Ke-2", "Kemanusiaan yang Adil & Beradab", "🤝", "Sila kedua, lambangnya Rantai", "id-ID"),
            FlashCardItem("p3", "🌳 Beringin", "Sila Ke-3", "Persatuan Indonesia", "🇮🇩", "Sila ketiga, Persatuan Indonesia, lambangnya Pohon Beringin", "id-ID"),
            FlashCardItem("p4", "🐂 Banteng", "Sila Ke-4", "Kerakyatan & Musyawarah", "🗣️", "Sila keempat, lambangnya Kepala Banteng", "id-ID")
        )
    }
}
