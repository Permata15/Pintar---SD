package com.example.domain

/** Cerita bacaan bergambar untuk anak. Gambar berupa deretan emoji. */
data class ReadingStory(
    val id: String,
    val title: String,
    val scene: String,
    val tag: String,
    val paragraphs: List<String>,
    val moral: String
)

object ReadingStories {
    val all: List<ReadingStory> = listOf(
        ReadingStory(
            id = "kucing",
            title = "Kucing Oren dan Ikan Merah",
            scene = "🐱🐟🌊",
            tag = "Kelas 1",
            paragraphs = listOf(
                "Di rumah kecil dekat sungai, tinggal seekor kucing oren bernama Momo. Momo suka sekali bermain di dekat kolam.",
                "Suatu pagi, Momo melihat ikan merah kecil berenang sendirian. Ikan itu bernama Rika. Rika terlihat sedih.",
                "\"Kenapa kamu sedih?\" tanya Momo. \"Aku tersesat dari kawananku,\" jawab Rika. Momo pun berjanji membantu mencari teman-teman Rika.",
                "Mereka berjalan menyusuri sungai bersama. Akhirnya mereka menemukan kawanan ikan di balik batu besar. Rika sangat senang."
            ),
            moral = "Membantu teman yang kesusahan membuat hati kita senang juga."
        ),
        ReadingStory(
            id = "jagung",
            title = "Pak Tani dan Jagung Manis",
            scene = "👨‍🌾🌽☀️",
            tag = "Kelas 2",
            paragraphs = listOf(
                "Pak Tani memiliki kebun jagung yang luas. Setiap pagi ia menyiram tanaman dan mencabut rumput liar.",
                "Pada musim panen, jagung-jagung itu tumbuh besar dan kuning keemasan. Pak Tani memetik jagung satu per satu dengan hati-hati.",
                "Ia membagi sebagian jagung kepada tetangga yang sedang sakit. Tetangganya tersenyum dan berkata, \"Terima kasih, Pak Tani!\"",
                "Sejak itu, kebun Pak Tani selalu ramai. Orang-orang datang membawa sayur dan buah untuk ditukar."
            ),
            moral = "Bekerja dengan rajin dan berbagi dengan sesama membuat kita dicintai banyak orang."
        ),
        ReadingStory(
            id = "kancil",
            title = "Si Kancil dan Buaya",
            scene = "🦌🌳🐊",
            tag = "Kelas 3",
            paragraphs = listOf(
                "Suatu hari, Kancil yang cerdik ingin menyeberangi sungai untuk mengambil makanan di seberang. Sungai itu penuh buaya.",
                "Kancil punya akal. Ia berkata kepada buaya, \"Hai Buaya, rajamu ingin menghitung jumlah buaya di sungai ini. Bariskanlah dirimu dari tepi sampai seberang!\"",
                "Buaya-buaya pun berbaris dengan rapi. Kancil melompat dari punggung satu buaya ke buaya lain sambil menghitung, \"Satu, dua, tiga...\"",
                "Sampai di seberang, Kancil tertawa dan berkata, \"Terima kasih, Buaya! Kalian sudah membantuku menyeberang.\" Buaya pun sadar sudah ditipu."
            ),
            moral = "Kecerdikan itu baik, tetapi jangan dipakai untuk menipu atau menyakiti orang lain."
        ),
        ReadingStory(
            id = "ani",
            title = "Ani Menabung",
            scene = "👧🐷🪙",
            tag = "Kelas 3",
            paragraphs = listOf(
                "Ani punya celengan berbentuk babi berwarna merah muda. Setiap hari Minggu, Ani memasukkan uang jajannya ke dalam celengan.",
                "Suatu hari, Ani ingin membeli mainan baru. Ia sempat tergoda untuk memecahkan celengannya. Namun ia ingat tujuan menabung.",
                "Ani memilih menunggu sampai celengannya cukup. Sebulan kemudian, uangnya cukup untuk membeli buku cerita yang ia impikan.",
                "Ani sadar bahwa sabar dan rajin menabung membuat keinginannya tercapai."
            ),
            moral = "Menabung sedikit demi sedikit lama-lama menjadi bukit."
        ),
        ReadingStory(
            id = "hujan",
            title = "Perjalanan Air: Dari Laut ke Langit",
            scene = "☀️💧☁️🌧️🌈",
            tag = "Sains",
            paragraphs = listOf(
                "Matahari memanaskan air di laut, sungai, dan danau. Air yang panas berubah menjadi uap dan naik ke udara. Proses ini disebut penguapan.",
                "Di langit yang tinggi, uap air menjadi sejuk lalu berkumpul membentuk awan. Proses ini disebut pengembunan.",
                "Jika awan sudah sangat berat, air turun kembali ke bumi sebagai hujan. Air hujan mengalir ke sungai dan kembali ke laut.",
                "Air terus berputar seperti itu, dari bumi ke langit lalu kembali lagi ke bumi. Ini disebut siklus air."
            ),
            moral = "Air tidak pernah habis. Ia hanya berpindah dan berputar terus."
        ),
        ReadingStory(
            id = "masjid",
            title = "Masjid Kami",
            scene = "🕌🧕🕋",
            tag = "Adab Islami",
            paragraphs = listOf(
                "Setiap sore, Rafi pergi ke masjid dekat rumahnya bersama ayah. Sebelum masuk, Rafi berwudhu dengan membasuh tangan, wajah, dan kaki.",
                "Di dalam masjid, Rafi memakai pakaian yang bersih dan menutup aurat. Ia duduk dengan tenang dan tidak berlari-larian.",
                "Rafi mengucap \"Bismillah\" saat masuk masjid dan berdoa setelah selesai shalat. Ia juga membantu merapikan sandal jamaah.",
                "\"Masjid itu rumah Allah, jadi kita harus menjaganya,\" kata ayah. Rafi mengangguk dan tersenyum."
            ),
            moral = "Menjaga kebersihan dan ketenangan di masjid adalah bagian dari adab kita."
        )
    )
}
