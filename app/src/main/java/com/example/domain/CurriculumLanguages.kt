package com.example.domain

object CurriculumLanguages {

    val indonesianQuestions: List<QuizQuestion> = listOf(
        // LEVEL 1: Huruf Vokal, Suku Kata & Nama Benda
        QuizQuestion(
            id = "indo_1_1",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Huruf vokal apa yang ada di awal kata 'Apel'?",
            speechText = "Huruf vokal apa yang ada di awal kata Apel?",
            options = listOf(
                QuizOption("Huruf I", emoji = "ℹ️", speechText = "Huruf I"),
                QuizOption("Huruf A", emoji = "🍎", speechText = "Huruf A"),
                QuizOption("Huruf U", emoji = "🍇", speechText = "Huruf U"),
                QuizOption("Huruf O", emoji = "🍊", speechText = "Huruf O")
            ),
            correctIndex = 1,
            explanation = "Kata A-pel diawali oleh huruf vokal A!"
        ),
        QuizQuestion(
            id = "indo_1_2",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Gabungan suku kata 'bu' + 'ku' menjadi kata apa?",
            speechText = "Gabungan suku kata bu dan ku menjadi kata apa?",
            options = listOf(
                QuizOption("Batu", emoji = "🪨", speechText = "Batu"),
                QuizOption("Buku", emoji = "📘", speechText = "Buku"),
                QuizOption("Baju", emoji = "👕", speechText = "Baju"),
                QuizOption("Kuku", emoji = "💅", speechText = "Kuku")
            ),
            correctIndex = 1,
            explanation = "bu + ku dibaca BUKU! Kamu rajin membaca!"
        ),
        QuizQuestion(
            id = "indo_1_3",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Suku kata pertama dari gambar 🍌 (Pisang) adalah...",
            speechText = "Suku kata pertama dari kata pisang adalah?",
            options = listOf(
                QuizOption("Pa", speechText = "Pa"),
                QuizOption("Pi", emoji = "🍌", speechText = "Pi"),
                QuizOption("Pu", speechText = "Pu"),
                QuizOption("Po", speechText = "Po")
            ),
            correctIndex = 1,
            explanation = "Pi-sang terdiri dari dua suku kata: 'pi' dan 'sang'."
        ),
        QuizQuestion(
            id = "indo_1_4",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Benda manakah yang diawali huruf 'B'?",
            speechText = "Benda manakah yang diawali huruf B?",
            options = listOf(
                QuizOption("Kucing", emoji = "🐱", speechText = "Kucing"),
                QuizOption("Bola", emoji = "⚽", speechText = "Bola"),
                QuizOption("Topi", emoji = "🧢", speechText = "Topi"),
                QuizOption("Meja", emoji = "🪑", speechText = "Meja")
            ),
            correctIndex = 1,
            explanation = "B-o-l-a diawali oleh huruf B!"
        ),
        QuizQuestion(
            id = "indo_1_5",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Ada berapa huruf vokal dalam kata 'I-B-U'?",
            speechText = "Ada berapa huruf vokal dalam kata ibu?",
            options = listOf(
                QuizOption("1 huruf", speechText = "Satu huruf"),
                QuizOption("2 huruf (I dan U)", emoji = "👩", speechText = "Dua huruf, I dan U"),
                QuizOption("3 huruf", speechText = "Tiga huruf"),
                QuizOption("0 huruf", speechText = "Nol huruf")
            ),
            correctIndex = 1,
            explanation = "Huruf vokal adalah a, i, u, e, o. Dalam kata 'ibu' ada huruf I dan U!"
        ),
        QuizQuestion(
            id = "indo_1_6",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Manakah nama hewan yang huruf depannya 'K'?",
            speechText = "Manakah nama hewan yang huruf depannya K?",
            options = listOf(
                QuizOption("Sapi", emoji = "🐄", speechText = "Sapi"),
                QuizOption("Kuda", emoji = "🐴", speechText = "Kuda"),
                QuizOption("Bebek", emoji = "🦆", speechText = "Bebek"),
                QuizOption("Ayam", emoji = "🐔", speechText = "Ayam")
            ),
            correctIndex = 1,
            explanation = "Kuda diawali oleh huruf K!"
        ),

        // LEVEL 2: Lawan Kata, Melengkapi Kata & Huruf Kapital
        QuizQuestion(
            id = "indo_2_1",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa lawan kata dari 'BESAR'?",
            speechText = "Apa lawan kata dari besar?",
            options = listOf(
                QuizOption("Tinggi", emoji = "🦒", speechText = "Tinggi"),
                QuizOption("Kecil", emoji = "🐜", speechText = "Kecil"),
                QuizOption("Luas", emoji = "🏟️", speechText = "Luas"),
                QuizOption("Panjang", emoji = "📏", speechText = "Panjang")
            ),
            correctIndex = 1,
            explanation = "Gajah bertubuh besar, sedangkan semut bertubuh kecil!"
        ),
        QuizQuestion(
            id = "indo_2_2",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Lengkapi kata berikut: 'M A _ A H A R I' ☀️",
            speechText = "Lengkapi huruf yang hilang pada kata matahari!",
            options = listOf(
                QuizOption("Huruf B", speechText = "B"),
                QuizOption("Huruf T", emoji = "☀️", speechText = "T"),
                QuizOption("Huruf K", speechText = "K"),
                QuizOption("Huruf S", speechText = "S")
            ),
            correctIndex = 1,
            explanation = "Huruf T melengkapi kata menjadi M-A-T-A-H-A-R-I!"
        ),
        QuizQuestion(
            id = "indo_2_3",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa lawan kata dari 'PANAS'?",
            speechText = "Apa lawan kata dari panas?",
            options = listOf(
                QuizOption("Hangat", emoji = "☕", speechText = "Hangat"),
                QuizOption("Dingin", emoji = "🧊", speechText = "Dingin"),
                QuizOption("Terang", emoji = "💡", speechText = "Terang"),
                QuizOption("Cepat", emoji = "⚡", speechText = "Cepat")
            ),
            correctIndex = 1,
            explanation = "Api terasa panas, sedangkan es batu terasa dingin!"
        ),
        QuizQuestion(
            id = "indo_2_4",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Penulisan nama orang yang benar menggunakan huruf kapital di awal adalah...",
            speechText = "Penulisan nama orang yang benar menggunakan huruf kapital di awal adalah?",
            options = listOf(
                QuizOption("siti", speechText = "siti huruf kecil"),
                QuizOption("Siti", emoji = "👧", speechText = "Siti dengan huruf S kapital"),
                QuizOption("sITI", speechText = "siti tidak rapi"),
                QuizOption("sitI", speechText = "siti")
            ),
            correctIndex = 1,
            explanation = "Nama orang selalu diawali dengan huruf besar atau kapital, seperti Siti!"
        ),
        QuizQuestion(
            id = "indo_2_5",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Alat yang kita gunakan untuk menulis di buku adalah...",
            speechText = "Alat yang kita gunakan untuk menulis di buku adalah?",
            options = listOf(
                QuizOption("Sendok", emoji = "🥄", speechText = "Sendok"),
                QuizOption("Pensil", emoji = "✏️", speechText = "Pensil"),
                QuizOption("Sepatu", emoji = "👟", speechText = "Sepatu"),
                QuizOption("Bantal", emoji = "🛏️", speechText = "Bantal")
            ),
            correctIndex = 1,
            explanation = "Pensil digunakan untuk menulis dan menggambar di atas kertas!"
        ),
        QuizQuestion(
            id = "indo_2_6",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: Kata 'sekolah' terdiri dari 3 suku kata (se-ko-lah).",
            speechText = "Benar atau salah, kata sekolah terdiri dari tiga suku kata: se, ko, lah?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! Se-ko-lah memiliki 3 suku kata."
        ),

        // LEVEL 3: Kalimat Efektif, Kata Ajaib & Pemahaman Bacaan
        QuizQuestion(
            id = "indo_3_1",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Saat menerima hadiah dari teman, kata santun yang harus diucapkan adalah...",
            speechText = "Saat menerima hadiah dari teman, kata santun yang harus diucapkan adalah?",
            options = listOf(
                QuizOption("Permisi", speechText = "Permisi"),
                QuizOption("Terima kasih", emoji = "🎁", speechText = "Terima kasih"),
                QuizOption("Maaf", speechText = "Maaf"),
                QuizOption("Tolong", speechText = "Tolong")
            ),
            correctIndex = 1,
            explanation = "Mengucapkan 'Terima kasih' menunjukkan kita menghargai kebaikan orang lain!"
        ),
        QuizQuestion(
            id = "indo_3_2",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Susun kata acak ini menjadi kalimat yang benar: 'membaca - Dina - buku'",
            speechText = "Susun kata acak ini menjadi kalimat yang benar: membaca, Dina, buku.",
            options = listOf(
                QuizOption("Buku membaca Dina", speechText = "Buku membaca Dina"),
                QuizOption("Dina membaca buku", emoji = "📖", speechText = "Dina membaca buku"),
                QuizOption("Membaca buku Dina", speechText = "Membaca buku Dina"),
                QuizOption("Dina buku membaca", speechText = "Dina buku membaca")
            ),
            correctIndex = 1,
            explanation = "Susunan kalimat yang tepat adalah Subjek + Predikat + Objek: 'Dina membaca buku'."
        ),
        QuizQuestion(
            id = "indo_3_3",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Tanda baca apa yang dipakai di akhir kalimat tanya seperti 'Siapa namamu'?",
            speechText = "Tanda baca apa yang dipakai di akhir kalimat tanya seperti Siapa namamu?",
            options = listOf(
                QuizOption("Tanda titik (.)", speechText = "Tanda titik"),
                QuizOption("Tanda tanya (?)", emoji = "❓", speechText = "Tanda tanya"),
                QuizOption("Tanda seru (!)", speechText = "Tanda seru"),
                QuizOption("Tanda koma (,)", speechText = "Tanda koma")
            ),
            correctIndex = 1,
            explanation = "Setiap kalimat tanya diakhiri dengan tanda tanya (?)!"
        ),
        QuizQuestion(
            id = "indo_3_4",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Baca kalimat ini: 'Ibu memasak sayur bayam di dapur.' Di mana ibu memasak?",
            speechText = "Ibu memasak sayur bayam di dapur. Di mana ibu memasak?",
            options = listOf(
                QuizOption("Di taman", emoji = "🌳", speechText = "Di taman"),
                QuizOption("Di dapur", emoji = "🍳", speechText = "Di dapur"),
                QuizOption("Di sekolah", emoji = "🏫", speechText = "Di sekolah"),
                QuizOption("Di kamar", emoji = "🛏️", speechText = "Di kamar")
            ),
            correctIndex = 1,
            explanation = "Dari bacaan tadi, jelas tertulis bahwa ibu memasak di dapur!"
        ),
        QuizQuestion(
            id = "indo_3_5",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Jika kamu ingin meminta bantuan kakak mengambilkan tas, kata yang sopan adalah...",
            speechText = "Jika kamu ingin meminta bantuan kakak mengambilkan tas, kata yang sopan adalah?",
            options = listOf(
                QuizOption("Cepat ambilkan!", speechText = "Cepat ambilkan!"),
                QuizOption("Tolong ambilkan tas itu, Kak", emoji = "🙏", speechText = "Tolong ambilkan tas itu, Kak"),
                QuizOption("Berikan sekarang!", speechText = "Berikan sekarang!"),
                QuizOption("Jangan pegang!", speechText = "Jangan pegang!")
            ),
            correctIndex = 1,
            explanation = "Kata 'Tolong' adalah kata ajaib saat kita meminta bantuan dengan sopan!"
        ),
        QuizQuestion(
            id = "indo_3_6",
            subject = Subject.INDONESIAN,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Kegiatan membaca buku di perpustakaan membuat kita menjadi...",
            speechText = "Kegiatan membaca buku di perpustakaan membuat kita menjadi apa?",
            options = listOf(
                QuizOption("Malas belajar", speechText = "Malas belajar"),
                QuizOption("Pintar dan banyak ilmu", emoji = "🧠", speechText = "Pintar dan banyak ilmu"),
                QuizOption("Cepat lupa", speechText = "Cepat lupa"),
                QuizOption("Mengantuk terus", speechText = "Mengantuk terus")
            ),
            correctIndex = 1,
            explanation = "Membaca adalah jendela dunia yang menambah ilmu pengetahuan!"
        )
    )

    val englishQuestions: List<QuizQuestion> = listOf(
        // LEVEL 1: Colors, Numbers 1-10 & Animals
        QuizQuestion(
            id = "eng_1_1",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Apa bahasa Inggrisnya warna 'Merah'?",
            speechText = "Apa bahasa Inggrisnya warna Merah?",
            options = listOf(
                QuizOption("Blue", emoji = "🔵", speechText = "Blue", speechLocaleTag = "en-US"),
                QuizOption("Red", emoji = "🔴", speechText = "Red", speechLocaleTag = "en-US"),
                QuizOption("Yellow", emoji = "🟡", speechText = "Yellow", speechLocaleTag = "en-US"),
                QuizOption("Green", emoji = "🟢", speechText = "Green", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Red artinya Merah! Contoh: Red apple (apel merah)."
        ),
        QuizQuestion(
            id = "eng_1_2",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Kata bahasa Inggris untuk hewan 🐱 (Kucing) adalah...",
            speechText = "Kata bahasa Inggris untuk hewan kucing adalah?",
            options = listOf(
                QuizOption("Dog", emoji = "🐶", speechText = "Dog", speechLocaleTag = "en-US"),
                QuizOption("Cat", emoji = "🐱", speechText = "Cat", speechLocaleTag = "en-US"),
                QuizOption("Bird", emoji = "🐦", speechText = "Bird", speechLocaleTag = "en-US"),
                QuizOption("Fish", emoji = "🐟", speechText = "Fish", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Cat dibaca 'ket', artinya Kucing!"
        ),
        QuizQuestion(
            id = "eng_1_3",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Angka 'Five' dalam bahasa Indonesia adalah...",
            speechText = "Five",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Tiga (3)", speechText = "Tiga"),
                QuizOption("Lima (5)", emoji = "5️⃣", speechText = "Lima"),
                QuizOption("Tujuh (7)", speechText = "Tujuh"),
                QuizOption("Dua (2)", speechText = "Dua")
            ),
            correctIndex = 1,
            explanation = "One (1), Two (2), Three (3), Four (4), Five (5)!"
        ),
        QuizQuestion(
            id = "eng_1_4",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Warna daun yang segar dalam bahasa Inggris adalah...",
            speechText = "Warna daun yang segar dalam bahasa Inggris adalah?",
            options = listOf(
                QuizOption("Purple", emoji = "🟣", speechText = "Purple", speechLocaleTag = "en-US"),
                QuizOption("Green", emoji = "🍃", speechText = "Green", speechLocaleTag = "en-US"),
                QuizOption("Orange", emoji = "🟠", speechText = "Orange", speechLocaleTag = "en-US"),
                QuizOption("Black", emoji = "⚫", speechText = "Black", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Green artinya Hijau, seperti warna daun!"
        ),
        QuizQuestion(
            id = "eng_1_5",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Hewan apakah yang disebut 'Fish'?",
            speechText = "Fish",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Kelinci", emoji = "🐰", speechText = "Kelinci"),
                QuizOption("Ikan", emoji = "🐟", speechText = "Ikan"),
                QuizOption("Burung", emoji = "🐦", speechText = "Burung"),
                QuizOption("Sapi", emoji = "🐄", speechText = "Sapi")
            ),
            correctIndex = 1,
            explanation = "Fish artinya Ikan yang berenang di air!"
        ),
        QuizQuestion(
            id = "eng_1_6",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Bahasa Inggris dari angka '10' adalah...",
            speechText = "Bahasa Inggris dari angka sepuluh adalah?",
            options = listOf(
                QuizOption("Eight", speechText = "Eight", speechLocaleTag = "en-US"),
                QuizOption("Ten", emoji = "🔟", speechText = "Ten", speechLocaleTag = "en-US"),
                QuizOption("Six", speechText = "Six", speechLocaleTag = "en-US"),
                QuizOption("Four", speechText = "Four", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Ten artinya Sepuluh!"
        ),

        // LEVEL 2: Fruits, Family & Body Parts
        QuizQuestion(
            id = "eng_2_1",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Buah apakah yang disebut 'Banana'?",
            speechText = "Banana",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Jeruk", emoji = "🍊", speechText = "Jeruk"),
                QuizOption("Pisang", emoji = "🍌", speechText = "Pisang"),
                QuizOption("Semangka", emoji = "🍉", speechText = "Semangka"),
                QuizOption("Anggur", emoji = "🍇", speechText = "Anggur")
            ),
            correctIndex = 1,
            explanation = "Yellow banana artinya pisang berwarna kuning!"
        ),
        QuizQuestion(
            id = "eng_2_2",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa bahasa Inggris dari 'Ibu'?",
            speechText = "Apa bahasa Inggris dari Ibu?",
            options = listOf(
                QuizOption("Father", emoji = "👨", speechText = "Father", speechLocaleTag = "en-US"),
                QuizOption("Mother", emoji = "👩", speechText = "Mother", speechLocaleTag = "en-US"),
                QuizOption("Brother", emoji = "👦", speechText = "Brother", speechLocaleTag = "en-US"),
                QuizOption("Grandpa", emoji = "👴", speechText = "Grandpa", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Mother artinya Ibu, sedangkan Father artinya Ayah!"
        ),
        QuizQuestion(
            id = "eng_2_3",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Bagian tubuh 'Eyes' digunakan untuk...",
            speechText = "Eyes",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Berjalan (Kaki)", emoji = "🦶", speechText = "Kaki"),
                QuizOption("Melihat (Mata)", emoji = "👀", speechText = "Mata"),
                QuizOption("Mendengar (Telinga)", emoji = "👂", speechText = "Telinga"),
                QuizOption("Mencium bau (Hidung)", emoji = "👃", speechText = "Hidung")
            ),
            correctIndex = 1,
            explanation = "Eyes artinya Mata! We have two eyes."
        ),
        QuizQuestion(
            id = "eng_2_4",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa arti dari kata 'Milk'?",
            speechText = "Milk",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Roti", emoji = "🍞", speechText = "Roti"),
                QuizOption("Susu", emoji = "🥛", speechText = "Susu"),
                QuizOption("Air putih", emoji = "💧", speechText = "Air putih"),
                QuizOption("Nasi", emoji = "🍚", speechText = "Nasi")
            ),
            correctIndex = 1,
            explanation = "Milk artinya Susu yang sehat untuk tulang!"
        ),
        QuizQuestion(
            id = "eng_2_5",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Bahasa Inggris untuk 'Tangan' adalah...",
            speechText = "Bahasa Inggris untuk Tangan adalah?",
            options = listOf(
                QuizOption("Nose", emoji = "👃", speechText = "Nose", speechLocaleTag = "en-US"),
                QuizOption("Hand", emoji = "✋", speechText = "Hand", speechLocaleTag = "en-US"),
                QuizOption("Head", emoji = "🗣️", speechText = "Head", speechLocaleTag = "en-US"),
                QuizOption("Mouth", emoji = "👄", speechText = "Mouth", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Hand artinya Tangan! Wash your hands before eating."
        ),
        QuizQuestion(
            id = "eng_2_6",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: 'Brother' artinya Saudara laki-laki.",
            speechText = "Benar atau salah, Brother artinya saudara laki-laki?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! Brother adalah saudara laki-laki, sedangkan Sister adalah saudara perempuan."
        ),

        // LEVEL 3: Greetings, Classroom Objects & Simple Sentences
        QuizQuestion(
            id = "eng_3_1",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Saat bertemu guru di pagi hari, kita mengucapkan...",
            speechText = "Saat bertemu guru di pagi hari, kita mengucapkan apa dalam bahasa Inggris?",
            options = listOf(
                QuizOption("Good night", emoji = "🌙", speechText = "Good night", speechLocaleTag = "en-US"),
                QuizOption("Good morning", emoji = "🌅", speechText = "Good morning", speechLocaleTag = "en-US"),
                QuizOption("Goodbye", emoji = "👋", speechText = "Goodbye", speechLocaleTag = "en-US"),
                QuizOption("Good evening", emoji = "🌆", speechText = "Good evening", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "Good morning artinya Selamat pagi!"
        ),
        QuizQuestion(
            id = "eng_3_2",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa bahasa Inggrisnya 'Tas Sekolah'?",
            speechText = "Apa bahasa Inggrisnya Tas Sekolah?",
            options = listOf(
                QuizOption("Chair", emoji = "🪑", speechText = "Chair", speechLocaleTag = "en-US"),
                QuizOption("School bag", emoji = "🎒", speechText = "School bag", speechLocaleTag = "en-US"),
                QuizOption("Ruler", emoji = "📏", speechText = "Ruler", speechLocaleTag = "en-US"),
                QuizOption("Eraser", emoji = "🧽", speechText = "Eraser", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "School bag artinya tas sekolah!"
        ),
        QuizQuestion(
            id = "eng_3_3",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa arti kalimat 'I have two books'?",
            speechText = "I have two books",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Saya punya satu pensil", speechText = "Saya punya satu pensil"),
                QuizOption("Saya punya dua buku", emoji = "📚", speechText = "Saya punya dua buku"),
                QuizOption("Saya suka tiga apel", speechText = "Saya suka tiga apel"),
                QuizOption("Saya membaca koran", speechText = "Saya membaca koran")
            ),
            correctIndex = 1,
            explanation = "I (Saya) have (punya) two (dua) books (buku)!"
        ),
        QuizQuestion(
            id = "eng_3_4",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Benda di kelas bernama 'Pencil' digunakan untuk...",
            speechText = "Pencil",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("Menghapus papan", speechText = "Menghapus papan"),
                QuizOption("Menulis di buku", emoji = "✏️", speechText = "Menulis di buku"),
                QuizOption("Mengukur garis", speechText = "Mengukur garis"),
                QuizOption("Duduk belajar", speechText = "Duduk belajar")
            ),
            correctIndex = 1,
            explanation = "Pencil artinya Pensil untuk menulis!"
        ),
        QuizQuestion(
            id = "eng_3_5",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Jika teman berkata 'Thank you', jawaban sopan kita adalah...",
            speechText = "Thank you",
            speechLocaleTag = "en-US",
            options = listOf(
                QuizOption("I am sorry", speechText = "I am sorry", speechLocaleTag = "en-US"),
                QuizOption("You are welcome", emoji = "😊", speechText = "You are welcome", speechLocaleTag = "en-US"),
                QuizOption("See you", speechText = "See you", speechLocaleTag = "en-US"),
                QuizOption("Sit down", speechText = "Sit down", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "You are welcome artinya Sama-sama!"
        ),
        QuizQuestion(
            id = "eng_3_6",
            subject = Subject.ENGLISH,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Kalimat bahasa Inggris untuk 'Saya suka apel' adalah...",
            speechText = "Kalimat bahasa Inggris untuk Saya suka apel adalah?",
            options = listOf(
                QuizOption("I sleep now", speechText = "I sleep now", speechLocaleTag = "en-US"),
                QuizOption("I like apples", emoji = "🍎", speechText = "I like apples", speechLocaleTag = "en-US"),
                QuizOption("I go home", speechText = "I go home", speechLocaleTag = "en-US"),
                QuizOption("I drink milk", speechText = "I drink milk", speechLocaleTag = "en-US")
            ),
            correctIndex = 1,
            explanation = "I like apples artinya Saya suka apel!"
        )
    )

    val arabicQuestions: List<QuizQuestion> = listOf(
        // LEVEL 1: Angka Arab 1-5 & Huruf Hijaiyah Dasar
        QuizQuestion(
            id = "arab_1_1",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Apa arti kata bahasa Arab berikut?",
            arabicDisplay = "وَاحِدٌ",
            transliteration = "Wāḥidun",
            speechText = "وَاحِدٌ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Dua (2)", speechText = "Dua"),
                QuizOption("Satu (1)", emoji = "1️⃣", speechText = "Satu"),
                QuizOption("Tiga (3)", speechText = "Tiga"),
                QuizOption("Empat (4)", speechText = "Empat")
            ),
            correctIndex = 1,
            explanation = "Wāḥidun (وَاحِدٌ) artinya angka Satu (1)!"
        ),
        QuizQuestion(
            id = "arab_1_2",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Manakah tulisan Arab yang dibaca 'Isnāni' (Dua)?",
            speechText = "Manakah tulisan Arab yang dibaca Isnani, yang artinya dua?",
            options = listOf(
                QuizOption("وَاحِدٌ", secondaryText = "Wāḥidun", speechText = "Wahidun"),
                QuizOption("اِثْنَانِ", secondaryText = "Isnāni", emoji = "2️⃣", speechText = "Isnani"),
                QuizOption("ثَلَاثَةٌ", secondaryText = "Salāsatun", speechText = "Salasatun"),
                QuizOption("خَمْسَةٌ", secondaryText = "Khamsatun", speechText = "Khamsatun")
            ),
            correctIndex = 1,
            explanation = "Isnāni (اِثْنَانِ) adalah angka Dua (2) dalam bahasa Arab!"
        ),
        QuizQuestion(
            id = "arab_1_3",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Huruf hijaiyah apakah yang berada di layar ini?",
            arabicDisplay = "ب",
            transliteration = "Huruf ke-2 Hijaiyah",
            speechText = "Huruf hijaiyah apakah yang memiliki satu titik di bawah?",
            options = listOf(
                QuizOption("Alif (ا)", speechText = "Alif"),
                QuizOption("Ba (ب)", emoji = "🌙", speechText = "Ba"),
                QuizOption("Ta (ت)", speechText = "Ta"),
                QuizOption("Jim (ج)", speechText = "Jim")
            ),
            correctIndex = 1,
            explanation = "Huruf Ba (ب) memiliki satu titik di bagian bawah!"
        ),
        QuizQuestion(
            id = "arab_1_4",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Apa arti dari angka Arab berikut?",
            arabicDisplay = "ثَلَاثَةٌ",
            transliteration = "Salāsatun",
            speechText = "ثَلَاثَةٌ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Satu (1)", speechText = "Satu"),
                QuizOption("Tiga (3)", emoji = "3️⃣", speechText = "Tiga"),
                QuizOption("Lima (5)", speechText = "Lima"),
                QuizOption("Empat (4)", speechText = "Empat")
            ),
            correctIndex = 1,
            explanation = "Salāsatun (ثَلَاثَةٌ) artinya Tiga (3)!"
        ),
        QuizQuestion(
            id = "arab_1_5",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Huruf hijaiyah pertama adalah...",
            speechText = "Huruf hijaiyah yang pertama adalah?",
            options = listOf(
                QuizOption("Ba (ب)", speechText = "Ba"),
                QuizOption("Alif (ا)", emoji = "1️⃣", speechText = "Alif"),
                QuizOption("Mim (م)", speechText = "Mim"),
                QuizOption("Nun (ن)", speechText = "Nun")
            ),
            correctIndex = 1,
            explanation = "Alif (ا) adalah huruf pertama dalam urutan huruf hijaiyah!"
        ),
        QuizQuestion(
            id = "arab_1_6",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_1,
            prompt = "Apa arti dari kata Arab berikut?",
            arabicDisplay = "خَمْسَةٌ",
            transliteration = "Khamsatun",
            speechText = "خَمْسَةٌ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Empat (4)", speechText = "Empat"),
                QuizOption("Lima (5)", emoji = "5️⃣", speechText = "Lima"),
                QuizOption("Dua (2)", speechText = "Dua"),
                QuizOption("Enam (6)", speechText = "Enam")
            ),
            correctIndex = 1,
            explanation = "Khamsatun (خَمْسَةٌ) artinya Lima (5)!"
        ),

        // LEVEL 2: Keluarga & Sapaan Sehari-hari
        QuizQuestion(
            id = "arab_2_1",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa arti dari kata bahasa Arab berikut?",
            arabicDisplay = "أُمِّي",
            transliteration = "Ummī",
            speechText = "أُمِّي",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Ayahku", emoji = "👨", speechText = "Ayahku"),
                QuizOption("Ibuku", emoji = "👩", speechText = "Ibuku"),
                QuizOption("Kakakku", emoji = "👧", speechText = "Kakakku"),
                QuizOption("Guruku", emoji = "👩‍🏫", speechText = "Guruku")
            ),
            correctIndex = 1,
            explanation = "Ummī (أُمِّي) artinya Ibuku tersayang!"
        ),
        QuizQuestion(
            id = "arab_2_2",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa arti dari kata bahasa Arab berikut?",
            arabicDisplay = "أَبِي",
            transliteration = "Abī",
            speechText = "أَبِي",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Ibuku", emoji = "👩", speechText = "Ibuku"),
                QuizOption("Ayahku", emoji = "👨", speechText = "Ayahku"),
                QuizOption("Adikku", emoji = "👶", speechText = "Adikku"),
                QuizOption("Temanku", emoji = "🧑", speechText = "Temanku")
            ),
            correctIndex = 1,
            explanation = "Abī (أَبِي) artinya Ayahku!"
        ),
        QuizQuestion(
            id = "arab_2_3",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Ucapan 'Terima kasih' dalam bahasa Arab adalah...",
            speechText = "Ucapan terima kasih dalam bahasa Arab adalah?",
            options = listOf(
                QuizOption("عَفْوًا", secondaryText = "‘Afwan", speechText = "Afwan"),
                QuizOption("شُكْرًا", secondaryText = "Syukran", emoji = "🙏", speechText = "Syukran"),
                QuizOption("مَعَ السَّلَامَةِ", secondaryText = "Ma'as-salāmah", speechText = "Ma'as salamah"),
                QuizOption("أَهْلًا", secondaryText = "Ahlan", speechText = "Ahlan")
            ),
            correctIndex = 1,
            explanation = "Syukran (شُكْرًا) artinya Terima kasih!"
        ),
        QuizQuestion(
            id = "arab_2_4",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Apa arti dari sapaan pagi ini?",
            arabicDisplay = "صَبَاحُ الْخَيْرِ",
            transliteration = "Ṣabāḥul khair",
            speechText = "صَبَاحُ الْخَيْرِ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Selamat tidur", emoji = "🌙", speechText = "Selamat tidur"),
                QuizOption("Selamat pagi", emoji = "🌅", speechText = "Selamat pagi"),
                QuizOption("Sampai jumpa", emoji = "👋", speechText = "Sampai jumpa"),
                QuizOption("Apa kabar", emoji = "😊", speechText = "Apa kabar")
            ),
            correctIndex = 1,
            explanation = "Ṣabāḥul khair (صَبَاحُ الْخَيْرِ) adalah sapaan Selamat pagi!"
        ),
        QuizQuestion(
            id = "arab_2_5",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            prompt = "Kata bahasa Arab untuk 'Teman' adalah...",
            speechText = "Kata bahasa Arab untuk Teman adalah?",
            options = listOf(
                QuizOption("أُسْتَاذٌ", secondaryText = "Ustādzun (Guru)", speechText = "Ustadzun"),
                QuizOption("صَدِيقٌ", secondaryText = "Ṣadīqun", emoji = "🤝", speechText = "Sodiqun"),
                QuizOption("بَيْتٌ", secondaryText = "Baitun (Rumah)", speechText = "Baitun"),
                QuizOption("بَابٌ", secondaryText = "Bābun (Pintu)", speechText = "Babun")
            ),
            correctIndex = 1,
            explanation = "Ṣadīqun (صَدِيقٌ) artinya Teman atau Sahabat!"
        ),
        QuizQuestion(
            id = "arab_2_6",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: Kata 'Ustādzatun' (أُسْتَاذَةٌ) artinya Ibu Guru.",
            speechText = "Benar atau salah, kata Ustadzatun artinya Ibu Guru?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! Ustādzun adalah Bapak Guru, sedangkan Ustādzatun adalah Ibu Guru."
        ),

        // LEVEL 3: Benda di Sekolah & Warna
        QuizQuestion(
            id = "arab_3_1",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa arti dari kata benda sekolah berikut?",
            arabicDisplay = "كِتَابٌ",
            transliteration = "Kitābun",
            speechText = "كِتَابٌ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Meja", emoji = "🪑", speechText = "Meja"),
                QuizOption("Buku", emoji = "📘", speechText = "Buku"),
                QuizOption("Penghapus", emoji = "🧽", speechText = "Penghapus"),
                QuizOption("Tas", emoji = "🎒", speechText = "Tas")
            ),
            correctIndex = 1,
            explanation = "Kitābun (كِتَابٌ) artinya Buku bacaan!"
        ),
        QuizQuestion(
            id = "arab_3_2",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa arti dari kata berikut?",
            arabicDisplay = "قَلَمٌ",
            transliteration = "Qalamun",
            speechText = "قَلَمٌ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Buku tulis", emoji = "📓", speechText = "Buku tulis"),
                QuizOption("Pena / Pulpen", emoji = "🖊️", speechText = "Pena"),
                QuizOption("Penggaris", emoji = "📏", speechText = "Penggaris"),
                QuizOption("Kursi", emoji = "🪑", speechText = "Kursi")
            ),
            correctIndex = 1,
            explanation = "Qalamun (قَلَمٌ) artinya Pena atau Pulpen!"
        ),
        QuizQuestion(
            id = "arab_3_3",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Bahasa Arab untuk 'Sekolah' adalah...",
            speechText = "Bahasa Arab untuk Sekolah adalah?",
            options = listOf(
                QuizOption("مَسْجِدٌ", secondaryText = "Masjidun", speechText = "Masjidun"),
                QuizOption("مَدْرَسَةٌ", secondaryText = "Madrasatun", emoji = "🏫", speechText = "Madrasatun"),
                QuizOption("بَيْتٌ", secondaryText = "Baitun", speechText = "Baitun"),
                QuizOption("سَبُّورَةٌ", secondaryText = "Sabbūratun", speechText = "Sabburatun")
            ),
            correctIndex = 1,
            explanation = "Madrasatun (مَدْرَسَةٌ) artinya Sekolah tempat kita belajar!"
        ),
        QuizQuestion(
            id = "arab_3_4",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa arti warna berikut dalam bahasa Indonesia?",
            arabicDisplay = "أَحْمَرُ",
            transliteration = "Aḥmaru",
            speechText = "أَحْمَرُ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Putih", emoji = "⚪", speechText = "Putih"),
                QuizOption("Merah", emoji = "🔴", speechText = "Merah"),
                QuizOption("Biru", emoji = "🔵", speechText = "Biru"),
                QuizOption("Hijau", emoji = "🟢", speechText = "Hijau")
            ),
            correctIndex = 1,
            explanation = "Aḥmaru (أَحْمَرُ) artinya warna Merah!"
        ),
        QuizQuestion(
            id = "arab_3_5",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Apa arti dari kata warna berikut?",
            arabicDisplay = "أَبْيَضُ",
            transliteration = "Abyaḍu",
            speechText = "أَبْيَضُ",
            speechLocaleTag = "ar-SA",
            options = listOf(
                QuizOption("Hitam", emoji = "⚫", speechText = "Hitam"),
                QuizOption("Putih", emoji = "⚪", speechText = "Putih"),
                QuizOption("Kuning", emoji = "🟡", speechText = "Kuning"),
                QuizOption("Hijau", emoji = "🟢", speechText = "Hijau")
            ),
            correctIndex = 1,
            explanation = "Abyaḍu (أَبْيَضُ) artinya warna Putih seperti awan!"
        ),
        QuizQuestion(
            id = "arab_3_6",
            subject = Subject.ARABIC,
            tier = DifficultyTier.LEVEL_3,
            prompt = "Kata bahasa Arab untuk 'Papan Tulis' di kelas adalah...",
            speechText = "Kata bahasa Arab untuk Papan Tulis di kelas adalah?",
            options = listOf(
                QuizOption("مَكْتَبٌ", secondaryText = "Maktabun (Meja)", speechText = "Maktabun"),
                QuizOption("سَبُّورَةٌ", secondaryText = "Sabbūratun", emoji = "🟩", speechText = "Sabburatun"),
                QuizOption("كُرْسِيٌّ", secondaryText = "Kursiyyun (Kursi)", speechText = "Kursiyyun"),
                QuizOption("مِسْطَرَةٌ", secondaryText = "Misṭaratun (Penggaris)", speechText = "Mistorotun")
            ),
            correctIndex = 1,
            explanation = "Sabbūratun (سَبُّورَةٌ) artinya Papan Tulis!"
        )
    )
}
