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
            // ---------------- SAINS ----------------
            VideoLesson(
                "v_sci_indra", "Panca Indra Kita", Subject.SCIENCE, "👁️", "Lima indra untuk mengenal dunia (Kelas 1)",
                listOf(
                    VideoScene("🧒", "Panca Indra", "Lima alat untuk mengenal dunia", narration = listOf(id("Halo ilmuwan cilik! Tubuh kita punya lima indra yang disebut panca indra. Ayo kita kenali!"))),
                    VideoScene("👁️", "Mata", "Indra penglihat", narration = listOf(id("Mata adalah indra penglihat. Dengan mata kita bisa melihat warna pelangi dan membaca buku."))),
                    VideoScene("👂", "Telinga", "Indra pendengar", narration = listOf(id("Telinga adalah indra pendengar. Kita bisa mendengar suara burung dan lagu kesukaan."))),
                    VideoScene("👃", "Hidung", "Indra pembau", narration = listOf(id("Hidung adalah indra pembau. Hmm, harumnya bunga dan kue yang baru matang!"))),
                    VideoScene("👅", "Lidah", "Indra pengecap", narration = listOf(id("Lidah adalah indra pengecap. Lidah merasakan manis, asin, asam, dan pahit."))),
                    VideoScene("✋", "Kulit", "Indra peraba", narration = listOf(id("Kulit adalah indra peraba. Kulit merasakan lembut, kasar, panas, dan dingin."))),
                    VideoScene("🧼", "Rawat Indramu", "Jaga kebersihan dan kesehatan", narration = listOf(id("Rawat panca indramu ya! Baca di tempat terang, jangan mengorek telinga dengan benda tajam, dan rajin menggosok gigi."))),
                    VideoScene("🏆", "Hebat!", "Ayo coba soalnya", narration = listOf(id("Hebat! Sekarang kamu sudah kenal panca indra. Ayo coba soal Sains!")))
                )
            ),
            VideoLesson(
                "v_sci_wujud", "Wujud Benda & Perubahannya", Subject.SCIENCE, "🧊", "Padat, cair, gas & perubahan wujud (Kelas 2-3)",
                listOf(
                    VideoScene("🧊💧💨", "Wujud Benda", "Padat • Cair • Gas", narration = listOf(id("Semua benda di sekitar kita punya wujud. Ada padat, cair, dan gas."))),
                    VideoScene("🪨", "Benda Padat", "Bentuknya tetap", narration = listOf(id("Benda padat bentuknya tetap, contohnya batu, kayu, dan buku."))),
                    VideoScene("🥛", "Benda Cair", "Bentuknya mengikuti wadah", narration = listOf(id("Benda cair bentuknya mengikuti wadahnya, contohnya air, susu, dan minyak."))),
                    VideoScene("🎈", "Benda Gas", "Memenuhi seluruh ruangan", narration = listOf(id("Benda gas memenuhi seluruh ruangan. Udara di dalam balon adalah gas."))),
                    VideoScene("🧊 ➡️ 💧", "Mencair", "Padat menjadi cair", narration = listOf(id("Es batu yang dibiarkan di luar akan mencair. Padat menjadi cair disebut mencair."))),
                    VideoScene("💧 ➡️ 🧊", "Membeku", "Cair menjadi padat", narration = listOf(id("Air yang dimasukkan ke freezer menjadi es. Cair menjadi padat disebut membeku."))),
                    VideoScene("♨️", "Menguap", "Cair menjadi gas", narration = listOf(id("Air yang dimasak lama-lama habis karena menguap. Cair menjadi gas disebut menguap."))),
                    VideoScene("🌿💧", "Mengembun", "Gas menjadi cair", narration = listOf(id("Titik air di daun pada pagi hari terjadi karena mengembun. Gas menjadi cair disebut mengembun."))),
                    VideoScene("⚪", "Menyublim", "Padat menjadi gas", narration = listOf(id("Kapur barus di lemari lama-lama habis karena menyublim. Padat langsung menjadi gas."))),
                    VideoScene("🏆", "Pintar!", "Coba amati di rumah", narration = listOf(id("Pintar! Coba amati perubahan wujud benda di dapur rumahmu bersama ayah atau ibu.")))
                )
            ),
            VideoLesson(
                "v_sci_tumbuhan", "Tumbuhan & Fotosintesis", Subject.SCIENCE, "🌱", "Bagian tumbuhan dan cara membuat makanan (Kelas 2-4)",
                listOf(
                    VideoScene("🌳", "Tumbuhan", "Makhluk hidup yang hebat", narration = listOf(id("Tumbuhan adalah makhluk hidup. Tumbuhan bisa membuat makanannya sendiri!"))),
                    VideoScene("🥕", "Akar", "Menyerap air dari tanah", narration = listOf(id("Akar menyerap air dan zat hara dari dalam tanah, juga membuat tumbuhan berdiri kokoh."))),
                    VideoScene("🎋", "Batang", "Jalan air dan makanan", narration = listOf(id("Batang mengangkut air dan makanan ke seluruh bagian tumbuhan."))),
                    VideoScene("🍃", "Daun", "Dapur tumbuhan", narration = listOf(id("Daun adalah dapur tumbuhan. Di daun ada zat hijau bernama klorofil."))),
                    VideoScene("☀️ + 💧 + 💨", "Fotosintesis", "Cahaya + air + karbon dioksida", narration = listOf(id("Dengan cahaya matahari, air, dan karbon dioksida, daun membuat makanan. Proses ini disebut fotosintesis."))),
                    VideoScene("🍬 + 🫧", "Hasil Fotosintesis", "Zat gula dan oksigen", narration = listOf(id("Fotosintesis menghasilkan zat gula untuk makanan tumbuhan dan oksigen yang kita hirup!"))),
                    VideoScene("🌸", "Bunga", "Alat perkembangbiakan", narration = listOf(id("Bunga adalah alat perkembangbiakan. Lebah dan kupu-kupu membantu penyerbukan."))),
                    VideoScene("🍎", "Buah & Biji", "Biji adalah calon tumbuhan baru", narration = listOf(id("Buah melindungi biji, dan biji adalah calon tumbuhan baru."))),
                    VideoScene("🏆", "Ayo Tanam Pohon!", "Tumbuhan memberi kita oksigen", narration = listOf(id("Ayo rawat tumbuhan dan tanam pohon, karena tumbuhan memberi kita oksigen!")))
                )
            ),
            VideoLesson(
                "v_sci_hewan", "Hewan & Rantai Makanan", Subject.SCIENCE, "🦁", "Herbivora, karnivora, omnivora (Kelas 3-4)",
                listOf(
                    VideoScene("🐾", "Makanan Hewan", "Setiap hewan punya makanan berbeda", narration = listOf(id("Hewan juga butuh makan. Berdasarkan makanannya, hewan dibagi menjadi tiga kelompok."))),
                    VideoScene("🐄 🐰 🦒", "Herbivora", "Pemakan tumbuhan", narration = listOf(id("Herbivora adalah hewan pemakan tumbuhan, seperti sapi, kelinci, dan jerapah."))),
                    VideoScene("🦁 🐯 🦅", "Karnivora", "Pemakan daging", narration = listOf(id("Karnivora adalah hewan pemakan daging, seperti singa, harimau, dan elang."))),
                    VideoScene("🐔 🐒 🐻", "Omnivora", "Pemakan segalanya", narration = listOf(id("Omnivora memakan tumbuhan dan daging, seperti ayam, monyet, dan beruang."))),
                    VideoScene("🌾 ➡️ 🦗 ➡️ 🐸 ➡️ 🐍", "Rantai Makanan", "Siapa makan siapa", narration = listOf(id("Rumput dimakan belalang, belalang dimakan katak, katak dimakan ular. Ini disebut rantai makanan."))),
                    VideoScene("🌾", "Produsen", "Tumbuhan hijau", narration = listOf(id("Tumbuhan hijau disebut produsen karena bisa membuat makanan sendiri."))),
                    VideoScene("🍄", "Pengurai", "Jamur dan bakteri", narration = listOf(id("Jamur dan bakteri adalah pengurai. Mereka menguraikan makhluk yang sudah mati menjadi tanah yang subur."))),
                    VideoScene("🏆", "Hebat!", "Jaga keseimbangan alam", narration = listOf(id("Hebat! Kalau satu bagian rantai makanan hilang, alam bisa tidak seimbang. Ayo sayangi hewan!")))
                )
            ),
            VideoLesson(
                "v_sci_air", "Siklus Air & Cuaca", Subject.SCIENCE, "🌧️", "Dari laut ke awan lalu hujan (Kelas 4)",
                listOf(
                    VideoScene("🌊", "Siklus Air", "Air terus berputar", narration = listOf(id("Tahukah kamu? Air di bumi terus berputar dalam sebuah siklus."))),
                    VideoScene("☀️ 🌊", "Penguapan", "Air laut menjadi uap", narration = listOf(id("Panas matahari membuat air laut menguap menjadi uap air. Ini disebut penguapan atau evaporasi."))),
                    VideoScene("☁️", "Pengembunan", "Uap air membentuk awan", narration = listOf(id("Di langit yang dingin, uap air mengembun dan membentuk awan. Ini disebut kondensasi."))),
                    VideoScene("🌧️", "Hujan", "Air jatuh ke bumi", narration = listOf(id("Saat awan sudah berat, titik-titik air jatuh menjadi hujan."))),
                    VideoScene("🏞️", "Kembali ke Laut", "Lewat sungai dan tanah", narration = listOf(id("Air hujan mengalir lewat sungai dan meresap ke tanah, lalu kembali ke laut. Siklus dimulai lagi!"))),
                    VideoScene("🌈", "Pelangi", "Cahaya diuraikan titik air", narration = listOf(id("Setelah hujan, kadang muncul pelangi karena cahaya matahari diuraikan oleh titik-titik air."))),
                    VideoScene("🌡️", "Alat Cuaca", "Termometer & anemometer", narration = listOf(id("Termometer mengukur suhu, dan anemometer mengukur kecepatan angin."))),
                    VideoScene("🏆", "Hemat Air!", "Jaga sumber air kita", narration = listOf(id("Ayo hemat air dan tanam pohon agar air bersih selalu tersedia!")))
                )
            ),
            VideoLesson(
                "v_sci_tatasurya", "Tata Surya Kita", Subject.SCIENCE, "🪐", "Matahari dan 8 planet (Kelas 6)",
                listOf(
                    VideoScene("☀️", "Tata Surya", "Matahari sebagai pusat", narration = listOf(id("Ayo berpetualang ke luar angkasa! Pusat tata surya kita adalah matahari, sebuah bintang yang sangat besar."))),
                    VideoScene("🪨", "Merkurius", "Planet terkecil & terdekat", narration = listOf(id("Merkurius adalah planet terkecil dan paling dekat dengan matahari."))),
                    VideoScene("🔥", "Venus", "Planet terpanas", narration = listOf(id("Venus adalah planet terpanas karena selimut udaranya sangat tebal."))),
                    VideoScene("🌍", "Bumi", "Rumah kita", narration = listOf(id("Bumi adalah planet ketiga, satu-satunya planet yang dihuni makhluk hidup. Bulan adalah satelit bumi."))),
                    VideoScene("🔴", "Mars", "Planet merah", narration = listOf(id("Mars dijuluki planet merah karena tanahnya berwarna kemerahan."))),
                    VideoScene("🟠", "Jupiter", "Planet terbesar", narration = listOf(id("Jupiter adalah planet terbesar dalam tata surya."))),
                    VideoScene("🪐", "Saturnus", "Planet bercincin", narration = listOf(id("Saturnus terkenal dengan cincinnya yang sangat indah."))),
                    VideoScene("🔵", "Uranus & Neptunus", "Planet es yang jauh", narration = listOf(id("Uranus dan Neptunus adalah planet yang sangat jauh dan dingin. Neptunus adalah planet terjauh."))),
                    VideoScene("🌍🔄", "Rotasi & Revolusi", "Siang-malam dan pergantian tahun", narration = listOf(id("Bumi berputar pada porosnya disebut rotasi, menyebabkan siang dan malam. Bumi mengelilingi matahari disebut revolusi, lamanya satu tahun."))),
                    VideoScene("🚀", "Astronaut Cilik!", "Hafalkan urutan planet", narration = listOf(id("Hebat, astronaut cilik! Urutan planet: Merkurius, Venus, Bumi, Mars, Jupiter, Saturnus, Uranus, Neptunus!")))
                )
            ),
            // ---------------- SENI BUDAYA ISLAM ----------------
            VideoLesson(
                "v_sbi_kaligrafi", "Mengenal Kaligrafi", Subject.ISLAMIC_ART, "✒️", "Seni menulis indah huruf Arab",
                listOf(
                    VideoScene("✒️", "Kaligrafi", "Seni menulis indah", narration = listOf(id("Assalamualaikum! Kaligrafi adalah seni menulis indah huruf Arab."))),
                    VideoScene("🖊️", "Qalam", "Pena kaligrafi", narration = listOf(id("Kaligrafi ditulis dengan pena khusus bernama qalam, biasanya dari bambu."))),
                    VideoScene("بِسْمِ اللّٰهِ", "Bismillah", "Kalimat yang sering ditulis indah", narration = listOf(Segment("بِسْمِ اللّٰهِ", "ar-SA", "Bismillah"), id("Kalimat bismillah sering ditulis dalam bentuk kaligrafi."))),
                    VideoScene("📖", "Khat Naskhi", "Mudah dibaca", narration = listOf(id("Khat Naskhi mudah dibaca dan dipakai dalam mushaf Al-Qur'an."))),
                    VideoScene("🔷", "Khat Kufi", "Kaku dan bersudut", narration = listOf(id("Khat Kufi bentuknya kaku dan bersudut. Ini salah satu khat tertua."))),
                    VideoScene("🌀", "Khat Diwani", "Meliuk-liuk indah", narration = listOf(id("Khat Diwani bentuknya meliuk-liuk, berasal dari masa Turki Utsmani."))),
                    VideoScene("🕌", "Hiasan Masjid", "Kaligrafi menghiasi dinding", narration = listOf(id("Kaligrafi sering menghiasi dinding dan kubah masjid. Indah sekali!"))),
                    VideoScene("🏆", "Ayo Berkarya!", "Coba menulis huruf hijaiyah", narration = listOf(id("Ayo belajar menulis huruf hijaiyah dengan rapi. Siapa tahu kamu jadi kaligrafer hebat!")))
                )
            ),
            VideoLesson(
                "v_sbi_masjid", "Bagian-Bagian Masjid", Subject.ISLAMIC_ART, "🕌", "Kubah, menara, mihrab, mimbar",
                listOf(
                    VideoScene("🕌", "Masjid", "Rumah ibadah umat Islam", narration = listOf(id("Masjid adalah rumah ibadah umat Islam. Ayo kenali bagian-bagiannya!"))),
                    VideoScene("🔵", "Kubah", "Atap setengah bola", narration = listOf(id("Kubah adalah atap masjid yang berbentuk setengah bola."))),
                    VideoScene("🗼", "Menara", "Tempat mengumandangkan azan", narration = listOf(id("Menara adalah bangunan tinggi. Dulu muazin mengumandangkan azan dari menara."))),
                    VideoScene("🧭", "Mihrab", "Tempat imam", narration = listOf(id("Mihrab adalah tempat imam memimpin shalat, menghadap ke arah kiblat."))),
                    VideoScene("🪜", "Mimbar", "Tempat khatib berkhotbah", narration = listOf(id("Mimbar adalah tempat khatib menyampaikan khotbah, misalnya saat shalat Jumat."))),
                    VideoScene("🥁", "Beduk", "Tanda waktu shalat", narration = listOf(id("Di banyak masjid di Indonesia ada beduk yang dipukul sebagai tanda masuk waktu shalat."))),
                    VideoScene("🚰", "Tempat Wudhu", "Bersuci sebelum shalat", narration = listOf(id("Sebelum shalat, kita berwudhu di tempat wudhu."))),
                    VideoScene("🤫", "Adab di Masjid", "Tenang dan bersih", narration = listOf(id("Di masjid kita harus tenang, tidak berlari, dan menjaga kebersihan."))),
                    VideoScene("🏆", "Pintar!", "Ayo ke masjid", narration = listOf(id("Pintar! Ayo rajin ke masjid bersama ayah dan ibu!")))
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
