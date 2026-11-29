package com.example.ui.video

import com.example.audio.VoiceCoachManager.Segment
import com.example.domain.GermanBank
import com.example.domain.Subject
import com.example.domain.WordBank

/** Satu adegan video: gambar besar, tulisan, dan narasi suara. */
data class VideoScene(
    val visual: String,
    val caption: String,
    val subCaption: String? = null,
    val count: Int = 0,
    val narration: List<Segment>
)

data class VideoLesson(
    val id: String,
    val title: String,
    val subject: Subject,
    val emoji: String,
    val description: String,
    val scenes: List<VideoScene>
)

private fun id(t: String) = Segment(t, "id-ID")
private fun en(t: String) = Segment(t, "en-US")
private fun de(t: String) = Segment(t, "de-DE")

object VideoLibrary {

    private val angka = listOf("nol", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh")
    private val countEmoji = listOf("🍎", "⭐", "🐟", "🎈", "🌸", "🚗", "🐤", "🍓", "⚽", "🧁")

    val all: List<VideoLesson> by lazy {
        listOf(
            // ---------------- MATEMATIKA ----------------
            VideoLesson(
                "v_math_angka", "Mengenal Angka 1-10", Subject.MATH, "🔢", "Berhitung benda sambil bernyanyi angka",
                listOf(VideoScene("🔢", "Ayo Berhitung!", "Angka 1 sampai 10", narration = listOf(id("Halo teman-teman! Hari ini kita belajar angka satu sampai sepuluh. Ayo hitung bersama!")))) +
                    (1..10).map { n ->
                        VideoScene(
                            countEmoji[n - 1], "$n", angka[n].replaceFirstChar { it.uppercase() }, count = n,
                            narration = listOf(id("Ini angka ${angka[n]}."), id((1..n).joinToString(", ") { angka[it] } + "!"))
                        )
                    } +
                    VideoScene("🎉", "Hebat!", "Kamu sudah bisa berhitung 1-10", narration = listOf(id("Hebat sekali! Sekarang kamu sudah bisa berhitung dari satu sampai sepuluh!")))
            ),
            VideoLesson(
                "v_math_tambah", "Penjumlahan Seru", Subject.MATH, "➕", "Menggabungkan benda dengan tanda tambah",
                listOf(
                    VideoScene("➕", "Penjumlahan", "Tanda tambah artinya digabung", narration = listOf(id("Penjumlahan artinya menggabungkan benda. Tandanya adalah tambah."))),
                    VideoScene("🍎 + 🍎", "1 + 1 = 2", "Satu tambah satu sama dengan dua", narration = listOf(id("Satu apel ditambah satu apel. Sekarang ada dua apel! Satu tambah satu sama dengan dua."))),
                    VideoScene("🐤🐤 + 🐤", "2 + 1 = 3", "Dua tambah satu sama dengan tiga", narration = listOf(id("Ada dua anak ayam, datang satu lagi. Jadi tiga! Dua tambah satu sama dengan tiga."))),
                    VideoScene("🎈🎈 + 🎈🎈", "2 + 2 = 4", "Dua tambah dua sama dengan empat", narration = listOf(id("Dua balon ditambah dua balon menjadi empat balon."))),
                    VideoScene("⭐⭐⭐ + ⭐⭐", "3 + 2 = 5", "Tiga tambah dua sama dengan lima", narration = listOf(id("Tiga bintang ditambah dua bintang. Hitung semuanya: satu, dua, tiga, empat, lima! Jadi lima."))),
                    VideoScene("🍓🍓🍓🍓 + 🍓🍓🍓", "4 + 3 = 7", "Empat tambah tiga sama dengan tujuh", narration = listOf(id("Empat stroberi ditambah tiga stroberi sama dengan tujuh stroberi."))),
                    VideoScene("🐟🐟🐟🐟🐟 + 🐟🐟🐟🐟🐟", "5 + 5 = 10", "Lima tambah lima sama dengan sepuluh", narration = listOf(id("Lima ikan ditambah lima ikan sama dengan sepuluh ikan. Seperti jari tangan kiri dan kanan!"))),
                    VideoScene("💡", "Tips!", "Hitung semua bendanya satu per satu", narration = listOf(id("Tipsnya: kalau bingung, hitung semua bendanya satu per satu ya!"))),
                    VideoScene("🏆", "Kamu Pintar!", "Ayo coba soal penjumlahan", narration = listOf(id("Kamu pintar! Sekarang ayo coba soal penjumlahan di menu belajar.")))
                )
            ),
            VideoLesson(
                "v_math_kurang", "Pengurangan Seru", Subject.MATH, "➖", "Mengambil benda dengan tanda kurang",
                listOf(
                    VideoScene("➖", "Pengurangan", "Tanda kurang artinya diambil", narration = listOf(id("Pengurangan artinya mengambil sebagian benda. Tandanya adalah kurang."))),
                    VideoScene("🍪🍪🍪 − 🍪", "3 − 1 = 2", "Tiga kurang satu sama dengan dua", narration = listOf(id("Ada tiga kue. Adik makan satu kue. Sisanya dua kue! Tiga kurang satu sama dengan dua."))),
                    VideoScene("🎈🎈🎈🎈🎈 − 🎈🎈", "5 − 2 = 3", "Lima kurang dua sama dengan tiga", narration = listOf(id("Ada lima balon. Dua balon terbang ke langit. Sisanya tiga balon."))),
                    VideoScene("🐟🐟🐟🐟 − 🐟🐟🐟🐟", "4 − 4 = 0", "Empat kurang empat sama dengan nol", narration = listOf(id("Ada empat ikan, semuanya berenang pergi. Sisanya nol, tidak ada lagi."))),
                    VideoScene("🍎🍎🍎🍎🍎🍎 − 🍎🍎🍎", "6 − 3 = 3", "Enam kurang tiga sama dengan tiga", narration = listOf(id("Enam apel, diberikan kepada teman tiga apel. Sisanya tiga apel."))),
                    VideoScene("⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐ − ⭐⭐⭐⭐", "10 − 4 = 6", "Sepuluh kurang empat sama dengan enam", narration = listOf(id("Sepuluh bintang, empat bintang hilang. Sisanya enam bintang."))),
                    VideoScene("💡", "Tips!", "Coret benda yang diambil, lalu hitung sisanya", narration = listOf(id("Tipsnya: coret benda yang diambil, lalu hitung yang tersisa."))),
                    VideoScene("🏆", "Hebat!", "Ayo latihan pengurangan", narration = listOf(id("Hebat! Ayo latihan pengurangan di menu belajar.")))
                )
            ),
            VideoLesson(
                "v_math_bentuk", "Mengenal Bentuk", Subject.MATH, "🔺", "Lingkaran, segitiga, persegi & persegi panjang",
                listOf(
                    VideoScene("🔵🔺🟥", "Bangun Datar", "Ayo kenali bentuk-bentuk", narration = listOf(id("Di sekitar kita ada banyak bentuk. Ayo kita kenali!"))),
                    VideoScene("🔵", "Lingkaran", "Bulat, tidak punya sudut", narration = listOf(id("Ini lingkaran. Bentuknya bulat dan tidak punya sudut."))),
                    VideoScene("🛞 🕐 🪙", "Benda Berbentuk Lingkaran", "Roda, jam, uang koin", narration = listOf(id("Roda, jam dinding, dan uang koin berbentuk lingkaran."))),
                    VideoScene("🔺", "Segitiga", "Punya 3 sisi dan 3 sudut", narration = listOf(id("Ini segitiga. Segitiga punya tiga sisi dan tiga sudut."))),
                    VideoScene("⛺ 🏠", "Benda Berbentuk Segitiga", "Tenda dan atap rumah", narration = listOf(id("Tenda dan atap rumah bentuknya seperti segitiga."))),
                    VideoScene("🟥", "Persegi", "Punya 4 sisi yang sama panjang", narration = listOf(id("Ini persegi. Persegi punya empat sisi yang sama panjang."))),
                    VideoScene("▬", "Persegi Panjang", "2 sisi panjang, 2 sisi pendek", narration = listOf(id("Ini persegi panjang. Dua sisinya panjang dan dua sisinya pendek, seperti pintu dan buku."))),
                    VideoScene("🏆", "Pintar!", "Cari bentuk di sekitarmu", narration = listOf(id("Pintar! Coba cari benda berbentuk lingkaran, segitiga, dan persegi di rumahmu!")))
                )
            ),
            // ---------------- BAHASA INGGRIS ----------------
            vocabLesson(
                "v_en_colors", "Colors (Warna)", Subject.ENGLISH, "🎨", "Belajar nama warna dalam bahasa Inggris",
                intro = listOf(en("Hello friends!"), id("Hari ini kita belajar nama warna dalam bahasa Inggris.")),
                items = WordBank.englishWords.filter { it.category == "color" }.map { Triple(it.emoji, it.word, it.meaning) },
                lang = "en"
            ),
            VideoLesson(
                "v_en_numbers", "Numbers 1-10", Subject.ENGLISH, "🔢", "Berhitung one, two, three...",
                listOf(VideoScene("🔢", "Numbers", "Angka dalam bahasa Inggris", narration = listOf(en("Let's count!"), id("Ayo berhitung dalam bahasa Inggris!")))) +
                    (1..10).map { n ->
                        VideoScene(
                            countEmoji[n - 1], WordBank.englishNumbers[n].replaceFirstChar { it.uppercase() }, "$n = ${angka[n]}", count = n,
                            narration = listOf(en(WordBank.englishNumbers[n] + "!"), id("artinya ${angka[n]}."), en((1..n).joinToString(", ") { WordBank.englishNumbers[it] }))
                        )
                    } +
                    VideoScene("🎉", "Great job!", "Kerja bagus!", narration = listOf(en("Great job!"), id("Kerja bagus! Kamu bisa berhitung dalam bahasa Inggris!")))
            ),
            vocabLesson(
                "v_en_animals", "Animals (Hewan)", Subject.ENGLISH, "🐾", "Nama-nama hewan dalam bahasa Inggris",
                intro = listOf(en("Hello!"), id("Ayo kenali nama hewan dalam bahasa Inggris.")),
                items = WordBank.englishWords.filter { it.category == "animal" }.take(12).map { Triple(it.emoji, it.word, it.meaning) },
                lang = "en"
            ),
            VideoLesson(
                "v_en_greetings", "Greetings (Sapaan)", Subject.ENGLISH, "👋", "Hello, good morning, thank you...",
                listOf(
                    VideoScene("👋", "Greetings", "Sapaan dalam bahasa Inggris", narration = listOf(id("Ayo belajar sapaan dalam bahasa Inggris!"))),
                    VideoScene("👋", "Hello!", "Halo!", narration = listOf(en("Hello!"), id("artinya halo."))),
                    VideoScene("🌅", "Good morning!", "Selamat pagi!", narration = listOf(en("Good morning!"), id("diucapkan pada pagi hari."))),
                    VideoScene("🌙", "Good night!", "Selamat malam / selamat tidur", narration = listOf(en("Good night!"), id("diucapkan sebelum tidur."))),
                    VideoScene("🙂", "How are you?", "Apa kabar?", narration = listOf(en("How are you?"), id("artinya apa kabar?"))),
                    VideoScene("😊", "I am fine, thank you!", "Aku baik, terima kasih!", narration = listOf(en("I am fine, thank you!"), id("artinya aku baik, terima kasih."))),
                    VideoScene("🙏", "Thank you!", "Terima kasih!", narration = listOf(en("Thank you!"), id("artinya terima kasih."))),
                    VideoScene("😔", "Sorry!", "Maaf!", narration = listOf(en("Sorry!"), id("diucapkan saat berbuat salah."))),
                    VideoScene("👋", "Goodbye!", "Sampai jumpa!", narration = listOf(en("Goodbye!"), id("artinya sampai jumpa. Goodbye, friends!")))
                )
            ),
            // ---------------- BAHASA JERMAN ----------------
            vocabLesson(
                "v_de_farben", "Die Farben (Warna)", Subject.GERMAN, "🎨", "Nama warna dalam bahasa Jerman",
                intro = listOf(de("Hallo Kinder!"), id("Hari ini kita belajar nama warna dalam bahasa Jerman.")),
                items = GermanBank.words.filter { it.category == "color" }.map { Triple(it.emoji, it.word, it.meaning) },
                lang = "de"
            ),
            VideoLesson(
                "v_de_zahlen", "Die Zahlen 1-10", Subject.GERMAN, "🔢", "eins, zwei, drei...",
                listOf(VideoScene("🔢", "Die Zahlen", "Angka dalam bahasa Jerman", narration = listOf(de("Wir zählen!"), id("Ayo berhitung dalam bahasa Jerman!")))) +
                    (1..10).map { n ->
                        VideoScene(
                            countEmoji[n - 1], GermanBank.numbers[n], "$n = ${angka[n]}", count = n,
                            narration = listOf(de(GermanBank.numbers[n] + "!"), id("artinya ${angka[n]}."), de((1..n).joinToString(", ") { GermanBank.numbers[it] }))
                        )
                    } +
                    VideoScene("🎉", "Super!", "Hebat sekali!", narration = listOf(de("Super! Sehr gut!"), id("Hebat! Kamu bisa berhitung dalam bahasa Jerman!")))
            ),
            vocabLesson(
                "v_de_tiere", "Die Tiere (Hewan)", Subject.GERMAN, "🐾", "der Hund, die Katze, der Vogel...",
                intro = listOf(de("Hallo!"), id("Ayo kenali nama hewan dalam bahasa Jerman. Perhatikan artikelnya: der, die, atau das.")),
                items = GermanBank.words.filter { it.category == "animal" }.take(12).map { Triple(it.emoji, it.word, it.meaning) },
                lang = "de"
            ),
            VideoLesson(
                "v_de_hallo", "Hallo! Sapaan Jerman", Subject.GERMAN, "👋", "Hallo, Guten Morgen, Danke...",
                listOf(
                    VideoScene("👋", "Begrüßung", "Sapaan dalam bahasa Jerman", narration = listOf(id("Ayo belajar sapaan dalam bahasa Jerman!"))),
                    VideoScene("👋", "Hallo!", "Halo!", narration = listOf(de("Hallo!"), id("artinya halo."))),
                    VideoScene("🌅", "Guten Morgen!", "Selamat pagi!", narration = listOf(de("Guten Morgen!"), id("diucapkan pada pagi hari."))),
                    VideoScene("☀️", "Guten Tag!", "Selamat siang!", narration = listOf(de("Guten Tag!"), id("diucapkan pada siang hari."))),
                    VideoScene("🌙", "Gute Nacht!", "Selamat tidur!", narration = listOf(de("Gute Nacht!"), id("diucapkan sebelum tidur."))),
                    VideoScene("🙂", "Wie geht's?", "Apa kabar?", narration = listOf(de("Wie geht's?"), id("artinya apa kabar?"))),
                    VideoScene("😊", "Mir geht's gut!", "Aku baik-baik saja!", narration = listOf(de("Mir geht's gut!"), id("artinya aku baik-baik saja."))),
                    VideoScene("🙏", "Danke!", "Terima kasih!", narration = listOf(de("Danke!"), id("artinya terima kasih."))),
                    VideoScene("🧒", "Ich heiße ...", "Namaku ...", narration = listOf(de("Ich heiße Rina."), id("artinya namaku Rina. Coba sebutkan namamu!"))),
                    VideoScene("👋", "Tschüss!", "Dadah!", narration = listOf(de("Tschüss!"), id("artinya dadah, sampai jumpa!")))
                )
            )
        )
    }

    private fun vocabLesson(
        id: String, title: String, subject: Subject, emoji: String, description: String,
        intro: List<Segment>, items: List<Triple<String, String, String>>, lang: String
    ): VideoLesson {
        val tag = if (lang == "de") "de-DE" else "en-US"
        val scenes = mutableListOf(VideoScene(emoji, title, description, narration = intro))
        items.forEach { (e, word, meaning) ->
            scenes.add(
                VideoScene(
                    e, word, meaning,
                    narration = listOf(Segment("$word!", tag), Segment("artinya $meaning.", "id-ID"), Segment(word, tag))
                )
            )
        }
        scenes.add(
            VideoScene(
                "🏆", if (lang == "de") "Sehr gut!" else "Well done!", "Hebat! Ayo main game-nya juga!",
                narration = listOf(Segment(if (lang == "de") "Sehr gut!" else "Well done!", tag), Segment("Hebat! Ayo latihan dengan bermain game.", "id-ID"))
            )
        )
        return VideoLesson(id, title, subject, emoji, description, scenes)
    }

    fun byId(id: String): VideoLesson = all.firstOrNull { it.id == id } ?: all.first()
}
