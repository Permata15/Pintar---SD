package com.example.domain

object CurriculumRepository {

    /** Soal buatan tangan (versi awal) disebar ke jenjang 1-6, 9-14 dan 17-22 sebagai soal spesial. */
    private val handcraftedByLevel: Map<String, List<QuizQuestion>> by lazy {
        val all = CurriculumMathAndPkn.mathQuestions +
            CurriculumLanguages.indonesianQuestions +
            CurriculumLanguages.englishQuestions +
            CurriculumLanguages.arabicQuestions +
            CurriculumMathAndPkn.pknQuestions
        val result = HashMap<String, MutableList<QuizQuestion>>()
        all.groupBy { it.subject to it.tier.level }.forEach { (key, list) ->
            val (subject, oldTier) = key
            list.forEachIndexed { idx, q ->
                val newLevel = (oldTier - 1) * 8 + 1 + idx
                if (newLevel <= DifficultyTier.MAX_LEVEL) {
                    val tier = DifficultyTier.fromLevel(newLevel)
                    result.getOrPut("${subject.name}_$newLevel") { mutableListOf() }.add(q.copy(tier = tier))
                }
            }
        }
        result
    }

    /** Semua 15 soal (tetap) untuk satu jenjang. */
    fun getLevelQuestions(subject: Subject, tier: DifficultyTier): List<QuizQuestion> {
        val special = handcraftedByLevel["${subject.name}_${tier.level}"].orEmpty()
        val generated = QuestionGenerator.generate(subject, tier.level)
        val specialPrompts = special.map { it.prompt }.toSet()
        return (special + generated.filter { it.prompt !in specialPrompts })
            .take(QuestionGenerator.questionsPerLevel(subject))
    }

    fun getQuizSession(subject: Subject, tier: DifficultyTier): List<QuizQuestion> {
        return getLevelQuestions(subject, tier).shuffled().map { question ->
            // Acak pilihan jawaban sambil menjaga indeks jawaban benar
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
        Subject.GERMAN -> listOf(
            FlashCardItem("g1", "Hallo!", "Halo!", "Sapaan untuk teman", "👋", "Hallo!", "de-DE"),
            FlashCardItem("g2", "Guten Morgen", "Selamat pagi", "Sapaan di pagi hari", "🌅", "Guten Morgen", "de-DE"),
            FlashCardItem("g3", "eins • zwei • drei", "Satu • Dua • Tiga", "Angka dalam bahasa Jerman", "🔢", "eins, zwei, drei", "de-DE"),
            FlashCardItem("g4", "der Hund • die Katze", "Anjing • Kucing", "Hewan dengan artikelnya", "🐶", "der Hund, die Katze", "de-DE"),
            FlashCardItem("g5", "rot • blau • gelb", "Merah • Biru • Kuning", "Nama warna", "🎨", "rot, blau, gelb", "de-DE"),
            FlashCardItem("g6", "Danke!", "Terima kasih!", "Ucapan sopan", "💛", "Danke!", "de-DE")
        )
        Subject.SCIENCE -> listOf(
            FlashCardItem("sc1", "Panca Indra", "Mata • Telinga • Hidung • Lidah • Kulit", "Lima indra untuk mengenal dunia", "👁️", "Panca indra: mata, telinga, hidung, lidah, dan kulit", "id-ID"),
            FlashCardItem("sc2", "Wujud Benda", "Padat • Cair • Gas", "Batu padat, air cair, udara gas", "🧊", "Wujud benda ada tiga: padat, cair, dan gas", "id-ID"),
            FlashCardItem("sc3", "Fotosintesis", "Daun membuat makanan", "Butuh cahaya, air, dan karbon dioksida", "🌱", "Fotosintesis adalah proses tumbuhan membuat makanan di daun", "id-ID"),
            FlashCardItem("sc4", "Siklus Air", "Menguap → Mengembun → Hujan", "Air terus berputar di bumi", "💧", "Siklus air: penguapan, pengembunan, lalu hujan", "id-ID"),
            FlashCardItem("sc5", "Tata Surya", "8 planet mengelilingi Matahari", "Merkurius sampai Neptunus", "🪐", "Ada delapan planet yang mengelilingi matahari", "id-ID")
        )
        Subject.ISLAMIC_ART -> listOf(
            FlashCardItem("sb1", "Kaligrafi", "Seni menulis indah huruf Arab", "Ditulis dengan qalam", "✒️", "Kaligrafi adalah seni menulis indah huruf Arab", "id-ID"),
            FlashCardItem("sb2", "Masjid", "Kubah • Menara • Mihrab • Mimbar", "Bagian-bagian masjid", "🕌", "Bagian masjid antara lain kubah, menara, mihrab, dan mimbar", "id-ID"),
            FlashCardItem("sb3", "Hadrah & Qasidah", "Seni musik rebana dan shalawat", "Musik islami Nusantara", "🥁", "Hadrah adalah kesenian rebana sambil bershalawat", "id-ID"),
            FlashCardItem("sb4", "Wali Songo", "Sembilan wali penyebar Islam di Jawa", "Berdakwah lewat seni dan budaya", "🌟", "Wali Songo adalah sembilan wali penyebar Islam di Jawa", "id-ID"),
            FlashCardItem("sb5", "Tari Saman", "Tarian dari Aceh", "Warisan budaya dunia UNESCO", "💃", "Tari Saman berasal dari Aceh", "id-ID")
        )
        Subject.ISLAMIC -> listOf(
            FlashCardItem("is1", "بِسْمِ اللّٰهِ", "Bismillāh", "Dengan nama Allah — sebelum memulai sesuatu", "🤲", "بِسْمِ اللّٰهِ", "ar-SA"),
            FlashCardItem("is2", "اَلْحَمْدُ لِلّٰهِ", "Alḥamdulillāh", "Segala puji bagi Allah", "💚", "اَلْحَمْدُ لِلّٰهِ", "ar-SA"),
            FlashCardItem("is3", "Rukun Islam 5", "Syahadat • Shalat • Zakat • Puasa • Haji", "Lima rukun Islam", "🕋", "Rukun Islam ada lima: syahadat, shalat, zakat, puasa, dan haji", "id-ID"),
            FlashCardItem("is4", "Rukun Iman 6", "Allah • Malaikat • Kitab • Rasul • Hari Akhir • Qada Qadar", "Enam rukun iman", "⭐", "Rukun iman ada enam", "id-ID"),
            FlashCardItem("is5", "Shalat 5 waktu", "Subuh • Zuhur • Asar • Magrib • Isya", "Shalat wajib sehari semalam", "🕌", "Subuh, Zuhur, Asar, Magrib, Isya", "id-ID")
        )
    }
}
