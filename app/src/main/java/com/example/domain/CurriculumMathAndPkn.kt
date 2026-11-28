package com.example.domain

object CurriculumMathAndPkn {

    val mathQuestions: List<QuizQuestion> = listOf(
        // LEVEL 1: Mengenal Angka & Berhitung Visual 1-10
        QuizQuestion(
            id = "math_1_1",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.VISUAL_COUNT,
            prompt = "Ada berapa banyak apel di bawah ini?",
            visualGroup1Emoji = "🍎",
            visualGroup1Count = 4,
            speechText = "Ada berapa banyak apel di bawah ini? Ayo kita hitung bersama!",
            options = listOf(
                QuizOption("3", emoji = "3️⃣", speechText = "Tiga"),
                QuizOption("4", emoji = "4️⃣", speechText = "Empat"),
                QuizOption("5", emoji = "5️⃣", speechText = "Lima"),
                QuizOption("6", emoji = "6️⃣", speechText = "Enam")
            ),
            correctIndex = 1,
            explanation = "Jika kita hitung satu per satu, ada 4 buah apel yang segar!"
        ),
        QuizQuestion(
            id = "math_1_2",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.VISUAL_COUNT,
            prompt = "Hitung jumlah bintang yang bersinar!",
            visualGroup1Emoji = "⭐",
            visualGroup1Count = 6,
            speechText = "Hitung jumlah bintang yang bersinar!",
            options = listOf(
                QuizOption("5", emoji = "5️⃣", speechText = "Lima"),
                QuizOption("6", emoji = "6️⃣", speechText = "Enam"),
                QuizOption("7", emoji = "7️⃣", speechText = "Tujuh"),
                QuizOption("4", emoji = "4️⃣", speechText = "Empat")
            ),
            correctIndex = 1,
            explanation = "Hebat! Ada 6 bintang bersinar di layar."
        ),
        QuizQuestion(
            id = "math_1_3",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.VISUAL_COUNT,
            prompt = "Berapa jumlah balon warna-warni ini?",
            visualGroup1Emoji = "🎈",
            visualGroup1Count = 3,
            visualOperator = "+",
            visualGroup2Emoji = "🎈",
            visualGroup2Count = 2,
            speechText = "Tiga balon ditambah dua balon, semuanya ada berapa?",
            options = listOf(
                QuizOption("4", emoji = "🎈", speechText = "Empat"),
                QuizOption("5", emoji = "🎈", speechText = "Lima"),
                QuizOption("6", emoji = "🎈", speechText = "Enam"),
                QuizOption("3", emoji = "🎈", speechText = "Tiga")
            ),
            correctIndex = 1,
            explanation = "3 balon ditambah 2 balon sama dengan 5 balon!"
        ),
        QuizQuestion(
            id = "math_1_4",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Angka berapa yang muncul tepat setelah angka 7?",
            speechText = "Angka berapa yang muncul tepat setelah angka tujuh?",
            options = listOf(
                QuizOption("6", speechText = "Enam"),
                QuizOption("8", speechText = "Delapan"),
                QuizOption("9", speechText = "Sembilan"),
                QuizOption("5", speechText = "Lima")
            ),
            correctIndex = 1,
            explanation = "Urutan berhitung adalah 6, 7, lalu 8!"
        ),
        QuizQuestion(
            id = "math_1_5",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mana bilangan yang PALING BESAR?",
            speechText = "Mana bilangan yang paling besar?",
            options = listOf(
                QuizOption("3", speechText = "Tiga"),
                QuizOption("9", speechText = "Sembilan"),
                QuizOption("5", speechText = "Lima"),
                QuizOption("2", speechText = "Dua")
            ),
            correctIndex = 1,
            explanation = "Angka 9 lebih besar daripada 2, 3, dan 5."
        ),
        QuizQuestion(
            id = "math_1_6",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.VISUAL_COUNT,
            prompt = "Hitung semua ikan kecil yang berenang!",
            visualGroup1Emoji = "🐟",
            visualGroup1Count = 8,
            speechText = "Hitung semua ikan kecil yang berenang!",
            options = listOf(
                QuizOption("7", speechText = "Tujuh"),
                QuizOption("8", speechText = "Delapan"),
                QuizOption("9", speechText = "Sembilan"),
                QuizOption("10", speechText = "Sepuluh")
            ),
            correctIndex = 1,
            explanation = "Benar sekali! Ada 8 ekor ikan kecil."
        ),

        // LEVEL 2: Penjumlahan, Pengurangan <= 20 & Bangun Datar
        QuizQuestion(
            id = "math_2_1",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.VISUAL_COUNT,
            prompt = "Berapakah hasil dari 7 + 5?",
            visualGroup1Emoji = "🍓",
            visualGroup1Count = 7,
            visualOperator = "+",
            visualGroup2Emoji = "🍓",
            visualGroup2Count = 5,
            speechText = "Berapakah hasil dari tujuh ditambah lima?",
            options = listOf(
                QuizOption("11", speechText = "Sebelas"),
                QuizOption("12", speechText = "Dua belas"),
                QuizOption("13", speechText = "Tiga belas"),
                QuizOption("10", speechText = "Sepuluh")
            ),
            correctIndex = 1,
            explanation = "7 ditambah 5 sama dengan 12 stroberi!"
        ),
        QuizQuestion(
            id = "math_2_2",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Berapakah hasil dari 15 - 6?",
            speechText = "Lima belas dikurangi enam sama dengan berapa?",
            options = listOf(
                QuizOption("8", speechText = "Delapan"),
                QuizOption("9", speechText = "Sembilan"),
                QuizOption("10", speechText = "Sepuluh"),
                QuizOption("7", speechText = "Tujuh")
            ),
            correctIndex = 1,
            explanation = "Hitung mundur 6 langkah dari 15, hasilnya adalah 9!"
        ),
        QuizQuestion(
            id = "math_2_3",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Bentuk bangun datar apakah roda sepeda itu?",
            speechText = "Bentuk bangun datar apakah roda sepeda itu?",
            options = listOf(
                QuizOption("Segitiga", emoji = "🔺", speechText = "Segitiga"),
                QuizOption("Lingkaran", emoji = "⚪", speechText = "Lingkaran"),
                QuizOption("Persegi", emoji = "🟦", speechText = "Persegi"),
                QuizOption("Bintang", emoji = "⭐", speechText = "Bintang")
            ),
            correctIndex = 1,
            explanation = "Roda sepeda berbentuk bulat seperti lingkaran!"
        ),
        QuizQuestion(
            id = "math_2_4",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Berapa jumlah sisi pada bangun Segitiga?",
            speechText = "Berapa jumlah sisi pada bangun segitiga?",
            options = listOf(
                QuizOption("2 sisi", emoji = "2️⃣", speechText = "Dua sisi"),
                QuizOption("3 sisi", emoji = "🔺", speechText = "Tiga sisi"),
                QuizOption("4 sisi", emoji = "🟦", speechText = "Empat sisi"),
                QuizOption("5 sisi", emoji = "5️⃣", speechText = "Lima sisi")
            ),
            correctIndex = 1,
            explanation = "Sesuai namanya, Segitiga memiliki tepat 3 sisi!"
        ),
        QuizQuestion(
            id = "math_2_5",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "8 + 9 = ... Berapa hasilnya?",
            speechText = "Delapan ditambah sembilan sama dengan berapa?",
            options = listOf(
                QuizOption("16", speechText = "Enam belas"),
                QuizOption("17", speechText = "Tujuh belas"),
                QuizOption("18", speechText = "Delapan belas"),
                QuizOption("15", speechText = "Lima belas")
            ),
            correctIndex = 1,
            explanation = "8 + 9 = 17. Kamu pintar berhitung!"
        ),
        QuizQuestion(
            id = "math_2_6",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: 10 + 4 hasilnya sama dengan 14.",
            speechText = "Benar atau salah, sepuluh ditambah empat hasilnya sama dengan empat belas?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! 1 puluhan ditambah 4 satuan menjadi 14."
        ),

        // LEVEL 3: Soal Cerita, Pola Bilangan & Puluhan-Satuan
        QuizQuestion(
            id = "math_3_1",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ani punya 12 pensil. Ibu memberi 6 pensil lagi. Berapa total pensil Ani?",
            speechText = "Ani punya dua belas pensil. Ibu memberi enam pensil lagi. Berapa total pensil Ani?",
            options = listOf(
                QuizOption("16 pensil", emoji = "✏️", speechText = "Enam belas pensil"),
                QuizOption("18 pensil", emoji = "✏️", speechText = "Delapan belas pensil"),
                QuizOption("19 pensil", emoji = "✏️", speechText = "Sembilan belas pensil"),
                QuizOption("17 pensil", emoji = "✏️", speechText = "Tujuh belas pensil")
            ),
            correctIndex = 1,
            explanation = "12 + 6 = 18 pensil. Soal cerita berhasil dipecahkan!"
        ),
        QuizQuestion(
            id = "math_3_2",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Budi memiliki 19 kelereng, lalu 7 kelereng diberikan kepada adiknya. Sisa kelereng Budi adalah...",
            speechText = "Budi memiliki sembilan belas kelereng, lalu tujuh kelereng diberikan kepada adiknya. Berapa sisa kelereng Budi?",
            options = listOf(
                QuizOption("11", speechText = "Sebelas"),
                QuizOption("12", speechText = "Dua belas"),
                QuizOption("13", speechText = "Tiga belas"),
                QuizOption("10", speechText = "Sepuluh")
            ),
            correctIndex = 1,
            explanation = "19 dikurangi 7 sama dengan 12 kelereng!"
        ),
        QuizQuestion(
            id = "math_3_3",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Lengkapi pola bilangan lompat dua ini: 2, 4, 6, ..., 10",
            speechText = "Lengkapi pola bilangan lompat dua ini: dua, empat, enam, titik-titik, sepuluh.",
            options = listOf(
                QuizOption("7", speechText = "Tujuh"),
                QuizOption("8", speechText = "Delapan"),
                QuizOption("9", speechText = "Sembilan"),
                QuizOption("5", speechText = "Lima")
            ),
            correctIndex = 1,
            explanation = "Setiap langkah bertambah 2, jadi setelah 6 adalah 8!"
        ),
        QuizQuestion(
            id = "math_3_4",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Pada bilangan 25, angka 2 menempati nilai tempat...",
            speechText = "Pada bilangan dua puluh lima, angka dua menempati nilai tempat apa?",
            options = listOf(
                QuizOption("Satuan", speechText = "Satuan"),
                QuizOption("Puluhan", speechText = "Puluhan"),
                QuizOption("Ratusan", speechText = "Ratusan"),
                QuizOption("Ribuan", speechText = "Ribuan")
            ),
            correctIndex = 1,
            explanation = "Pada angka 25, 2 adalah puluhan (20) dan 5 adalah satuan."
        ),
        QuizQuestion(
            id = "math_3_5",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Jarum pendek menunjuk angka 7 dan jarum panjang di angka 12. Sekarang pukul berapa?",
            speechText = "Jarum pendek menunjuk angka tujuh dan jarum panjang di angka dua belas. Sekarang pukul berapa?",
            options = listOf(
                QuizOption("Pukul 12.00", emoji = "🕛", speechText = "Pukul dua belas"),
                QuizOption("Pukul 07.00", emoji = "🕖", speechText = "Pukul tujuh"),
                QuizOption("Pukul 05.00", emoji = "🕔", speechText = "Pukul lima"),
                QuizOption("Pukul 08.00", emoji = "🕗", speechText = "Pukul delapan")
            ),
            correctIndex = 1,
            explanation = "Jarum panjang di 12 dan jarum pendek di 7 menunjukkan pukul 07.00 tepat!"
        ),
        QuizQuestion(
            id = "math_3_6",
            subject = Subject.MATH,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Di taman ada 10 kupu-kupu dan 15 burung. Hewan mana yang lebih banyak?",
            speechText = "Di taman ada sepuluh kupu-kupu dan lima belas burung. Hewan mana yang lebih banyak?",
            options = listOf(
                QuizOption("Kupu-kupu", emoji = "🦋", speechText = "Kupu-kupu"),
                QuizOption("Burung", emoji = "🐦", speechText = "Burung"),
                QuizOption("Sama banyak", emoji = "⚖️", speechText = "Sama banyak")
            ),
            correctIndex = 1,
            explanation = "15 lebih banyak daripada 10, jadi burung lebih banyak!"
        )
    )

    val pknQuestions: List<QuizQuestion> = listOf(
        // LEVEL 1: Simbol Pancasila & Bendera Indonesia
        QuizQuestion(
            id = "pkn_1_1",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Apa warna bendera negara kita Indonesia?",
            speechText = "Apa warna bendera negara kita Indonesia?",
            options = listOf(
                QuizOption("Biru dan Kuning", emoji = "💙💛", speechText = "Biru dan Kuning"),
                QuizOption("Merah dan Putih", emoji = "🇮🇩", speechText = "Merah dan Putih"),
                QuizOption("Hijau dan Putih", emoji = "💚🤍", speechText = "Hijau dan Putih"),
                QuizOption("Merah dan Biru", emoji = "❤️💙", speechText = "Merah dan Biru")
            ),
            correctIndex = 1,
            explanation = "Bendera Indonesia adalah Sang Merah Putih: merah berarti berani, putih berarti suci!"
        ),
        QuizQuestion(
            id = "pkn_1_2",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Apa lambang dari sila PERTAMA Pancasila?",
            speechText = "Apa lambang dari sila pertama Pancasila?",
            options = listOf(
                QuizOption("Rantai Emas", emoji = "⛓️", speechText = "Rantai Emas"),
                QuizOption("Bintang Emas", emoji = "⭐", speechText = "Bintang Emas"),
                QuizOption("Pohon Beringin", emoji = "🌳", speechText = "Pohon Beringin"),
                QuizOption("Padi dan Kapas", emoji = "🌾", speechText = "Padi dan Kapas")
            ),
            correctIndex = 1,
            explanation = "Sila pertama berbunyi Ketuhanan Yang Maha Esa dan dilambangkan dengan Bintang Emas!"
        ),
        QuizQuestion(
            id = "pkn_1_3",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Apa lambang dari sila KEDUA Pancasila (Kemanusiaan yang Adil dan Beradab)?",
            speechText = "Apa lambang dari sila kedua Pancasila?",
            options = listOf(
                QuizOption("Bintang", emoji = "⭐", speechText = "Bintang"),
                QuizOption("Rantai", emoji = "⛓️", speechText = "Rantai"),
                QuizOption("Kepala Banteng", emoji = "🐂", speechText = "Kepala Banteng"),
                QuizOption("Pohon Beringin", emoji = "🌳", speechText = "Pohon Beringin")
            ),
            correctIndex = 1,
            explanation = "Rantai emas melambangkan hubungan manusia yang saling membantu!"
        ),
        QuizQuestion(
            id = "pkn_1_4",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Apa nama burung lambang negara Indonesia?",
            speechText = "Apa nama burung lambang negara Indonesia?",
            options = listOf(
                QuizOption("Burung Merpati", emoji = "🕊️", speechText = "Burung Merpati"),
                QuizOption("Burung Garuda", emoji = "🦅", speechText = "Burung Garuda"),
                QuizOption("Burung Cenderawasih", emoji = "🦜", speechText = "Burung Cenderawasih"),
                QuizOption("Burung Elang", emoji = "🦉", speechText = "Burung Elang")
            ),
            correctIndex = 1,
            explanation = "Garuda Pancasila adalah lambang negara Indonesia yang gagah!"
        ),
        QuizQuestion(
            id = "pkn_1_5",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Pohon Beringin adalah lambang Pancasila sila ke...",
            speechText = "Pohon Beringin adalah lambang Pancasila sila ke berapa?",
            options = listOf(
                QuizOption("Kesatu (1)", speechText = "Kesatu"),
                QuizOption("Ketiga (3)", emoji = "🌳", speechText = "Ketiga"),
                QuizOption("Keempat (4)", speechText = "Keempat"),
                QuizOption("Kelima (5)", speechText = "Kelima")
            ),
            correctIndex = 1,
            explanation = "Pohon Beringin melambangkan sila ke-3: Persatuan Indonesia!"
        ),
        QuizQuestion(
            id = "pkn_1_6",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_1,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: Padi dan Kapas adalah lambang sila kelima Pancasila.",
            speechText = "Benar atau salah, padi dan kapas adalah lambang sila kelima Pancasila?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! Padi dan kapas melambangkan pangan dan sandang untuk keadilan sosial."
        ),

        // LEVEL 2: Aturan di Rumah & di Sekolah
        QuizQuestion(
            id = "pkn_2_1",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sebelum berangkat ke sekolah, sebaiknya kita...",
            speechText = "Sebelum berangkat ke sekolah, sebaiknya kita melakukan apa?",
            options = listOf(
                QuizOption("Pergi diam-diam", emoji = "🏃", speechText = "Pergi diam-diam"),
                QuizOption("Berpamitan kepada orang tua", emoji = "🙏", speechText = "Berpamitan kepada orang tua"),
                QuizOption("Marah jika dibangunkan", emoji = "😠", speechText = "Marah jika dibangunkan"),
                QuizOption("Melupakan tas sekolah", emoji = "🎒", speechText = "Melupakan tas sekolah")
            ),
            correctIndex = 1,
            explanation = "Berpamitan dan mencium tangan orang tua adalah contoh anak berbakti!"
        ),
        QuizQuestion(
            id = "pkn_2_2",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Saat melihat sampah berserakan di kelas, sikap yang benar adalah...",
            speechText = "Saat melihat sampah berserakan di kelas, sikap yang benar adalah?",
            options = listOf(
                QuizOption("Membiarkannya saja", emoji = "🙈", speechText = "Membiarkannya saja"),
                QuizOption("Membuang ke tempat sampah", emoji = "🗑️", speechText = "Membuangnya ke tempat sampah"),
                QuizOption("Menyembunyikannya di laci", emoji = "🫣", speechText = "Menyembunyikannya di laci"),
                QuizOption("Menendangnya ke luar", emoji = "🦶", speechText = "Menendangnya ke luar")
            ),
            correctIndex = 1,
            explanation = "Menjaga kebersihan kelas membuat belajar menjadi nyaman dan sehat!"
        ),
        QuizQuestion(
            id = "pkn_2_3",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ketika mengantre di kantin sekolah, kita harus...",
            speechText = "Ketika mengantre di kantin sekolah, kita harus bagaimana?",
            options = listOf(
                QuizOption("Menyerobot antrean teman", emoji = "😤", speechText = "Menyerobot antrean teman"),
                QuizOption("Berbaris tertib menunggu giliran", emoji = "🧍", speechText = "Berbaris tertib menunggu giliran"),
                QuizOption("Berlari dan mendorong", emoji = "💨", speechText = "Berlari dan mendorong"),
                QuizOption("Berteriak keras", emoji = "📢", speechText = "Berteriak keras")
            ),
            correctIndex = 1,
            explanation = "Budaya antre dengan tertib menunjukkan sikap adil dan menghargai teman!"
        ),
        QuizQuestion(
            id = "pkn_2_4",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Contoh kegiatan merapikan kamar sendiri di rumah adalah...",
            speechText = "Contoh kegiatan merapikan kamar sendiri di rumah adalah?",
            options = listOf(
                QuizOption("Melempar mainan ke lantai", emoji = "🧸", speechText = "Melempar mainan ke lantai"),
                QuizOption("Merapikan selimut dan bantal", emoji = "🛏️", speechText = "Merapikan selimut dan bantal"),
                QuizOption("Mencoret tembok kamar", emoji = "🖍️", speechText = "Mencoret tembok kamar"),
                QuizOption("Menonton TV semalaman", emoji = "📺", speechText = "Menonton TV semalaman")
            ),
            correctIndex = 1,
            explanation = "Merapikan tempat tidur setelah bangun melatih kemandirian sejak kecil!"
        ),
        QuizQuestion(
            id = "pkn_2_5",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.TRUE_FALSE,
            prompt = "Benar atau Salah: Saat guru menjelaskan di kelas, kita harus mendengarkan dengan tenang.",
            speechText = "Benar atau salah, saat guru menjelaskan di kelas, kita harus mendengarkan dengan tenang?",
            options = listOf(
                QuizOption("Benar", emoji = "✅", speechText = "Benar"),
                QuizOption("Salah", emoji = "❌", speechText = "Salah")
            ),
            correctIndex = 0,
            explanation = "Benar! Mendengarkan guru adalah bentuk sopan santun dan rasa hormat."
        ),
        QuizQuestion(
            id = "pkn_2_6",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Saat upacara bendera hari Senin, sikap kita ketika bendera dinaikkan adalah...",
            speechText = "Saat upacara bendera hari Senin, sikap kita ketika bendera dinaikkan adalah?",
            options = listOf(
                QuizOption("Mengobrol dengan teman", emoji = "🗣️", speechText = "Mengobrol dengan teman"),
                QuizOption("Berdiri tegap dan memberi hormat", emoji = "🫡", speechText = "Berdiri tegap dan memberi hormat"),
                QuizOption("Duduk di lapangan", emoji = "🪑", speechText = "Duduk di lapangan"),
                QuizOption("Bermain kejar-kejaran", emoji = "🏃", speechText = "Bermain kejar-kejaran")
            ),
            correctIndex = 1,
            explanation = "Berdiri tegap dan hormat menunjukkan rasa cinta kita pada tanah air Indonesia!"
        ),

        // LEVEL 3: Sikap Terpuji, Keragaman & Gotong Royong
        QuizQuestion(
            id = "pkn_3_1",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Riko lupa membawa pensil saat belajar. Sikap terpuji yang kamu lakukan adalah...",
            speechText = "Riko lupa membawa pensil saat belajar. Sikap terpuji yang kamu lakukan adalah?",
            options = listOf(
                QuizOption("Menertawakan Riko", emoji = "😜", speechText = "Menertawakan Riko"),
                QuizOption("Meminjamkan pensil cadangan", emoji = "🤝", speechText = "Meminjamkan pensil cadangan"),
                QuizOption("Menyembunyikan pensil kita", emoji = "🙈", speechText = "Menyembunyikan pensil kita"),
                QuizOption("Memarahi Riko", emoji = "😠", speechText = "Memarahi Riko")
            ),
            correctIndex = 1,
            explanation = "Saling menolong dan berbagi kepada teman sesuai dengan sila ke-2 Pancasila!"
        ),
        QuizQuestion(
            id = "pkn_3_2",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Teman barumu berasal dari daerah yang berbeda suku dan logat bicara. Sikapmu sebaiknya...",
            speechText = "Teman barumu berasal dari daerah yang berbeda suku dan logat bicara. Sikapmu sebaiknya bagaimana?",
            options = listOf(
                QuizOption("Mengejek logatnya", emoji = "🙅", speechText = "Mengejek logatnya"),
                QuizOption("Berteman akrab dan saling menghargai", emoji = "🤗", speechText = "Berteman akrab dan saling menghargai"),
                QuizOption("Menjauhinya", emoji = "🚶", speechText = "Menjauhinya"),
                QuizOption("Tidak mau bermain bersama", emoji = "🚫", speechText = "Tidak mau bermain bersama")
            ),
            correctIndex = 1,
            explanation = "Bhinneka Tunggal Ika artinya berbeda-beda tetapi tetap satu jua!"
        ),
        QuizQuestion(
            id = "pkn_3_3",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Membersihkan halaman kelas bersama-sama teman disebut...",
            speechText = "Membersihkan halaman kelas bersama-sama teman disebut apa?",
            options = listOf(
                QuizOption("Pertengkaran", emoji = "💢", speechText = "Pertengkaran"),
                QuizOption("Gotong royong", emoji = "🧹", speechText = "Gotong royong"),
                QuizOption("Bermain sendiri", emoji = "🎈", speechText = "Bermain sendiri"),
                QuizOption("Tidur siang", emoji = "😴", speechText = "Tidur siang")
            ),
            correctIndex = 1,
            explanation = "Gotong royong membuat pekerjaan berat menjadi ringan dan cepat selesai!"
        ),
        QuizQuestion(
            id = "pkn_3_4",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ketika bermusyawarah memilih ketua kelas, Kepala Banteng melambangkan sila ke...",
            speechText = "Ketika bermusyawarah memilih ketua kelas, Kepala Banteng melambangkan sila ke berapa?",
            options = listOf(
                QuizOption("Sila Kedua (2)", speechText = "Sila Kedua"),
                QuizOption("Sila Keempat (4)", emoji = "🐂", speechText = "Sila Keempat"),
                QuizOption("Sila Pertama (1)", speechText = "Sila Pertama"),
                QuizOption("Sila Ketiga (3)", speechText = "Sila Ketiga")
            ),
            correctIndex = 1,
            explanation = "Kepala Banteng adalah lambang sila ke-4 tentang musyawarah untuk mufakat!"
        ),
        QuizQuestion(
            id = "pkn_3_5",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Jika tidak sengaja menjatuhkan gelas di rumah, sikap jujur yang harus dilakukan adalah...",
            speechText = "Jika tidak sengaja menjatuhkan gelas di rumah, sikap jujur yang harus dilakukan adalah?",
            options = listOf(
                QuizOption("Menyalahkan adik", emoji = "👉", speechText = "Menyalahkan adik"),
                QuizOption("Mengakui dan meminta maaf", emoji = "💛", speechText = "Mengakui dan meminta maaf"),
                QuizOption("Lari bersembunyi", emoji = "🏃", speechText = "Lari bersembunyi"),
                QuizOption("Diam saja", emoji = "🤐", speechText = "Diam saja")
            ),
            correctIndex = 1,
            explanation = "Berani berkata jujur dan meminta maaf adalah tanda anak pemberani dan bijak!"
        ),
        QuizQuestion(
            id = "pkn_3_6",
            subject = Subject.PKN,
            tier = DifficultyTier.LEVEL_3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sebelum mulai belajar dan sebelum makan, anak beriman selalu...",
            speechText = "Sebelum mulai belajar dan sebelum makan, anak beriman selalu melakukan apa?",
            options = listOf(
                QuizOption("Berteriak gembira", emoji = "📣", speechText = "Berteriak gembira"),
                QuizOption("Berdoa kepada Tuhan", emoji = "🤲", speechText = "Berdoa kepada Tuhan"),
                QuizOption("Langsung tidur", emoji = "🛌", speechText = "Langsung tidur"),
                QuizOption("Menonton video", emoji = "📱", speechText = "Menonton video")
            ),
            correctIndex = 1,
            explanation = "Berdoa adalah wujud syukur dan pengamalan sila pertama Pancasila!"
        )
    )
}
