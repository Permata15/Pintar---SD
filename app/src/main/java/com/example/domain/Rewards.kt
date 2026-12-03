package com.example.domain

/** Hadiah stiker yang didapat saat menyelesaikan sebuah jenjang (minimal 2 bintang). */
data class RewardSticker(val emoji: String, val name: String)

/** Piala setiap kelipatan 5 jenjang. */
data class MilestoneTrophy(val level: Int, val emoji: String, val name: String)

object Rewards {

    private fun parse(raw: String): List<RewardSticker> =
        raw.trim().lines().map { it.trim() }.filter { it.isNotEmpty() }.map {
            val p = it.split("|")
            RewardSticker(p[0], p[1])
        }

    private val stickers: Map<Subject, List<RewardSticker>> by lazy {
        mapOf(
            Subject.MATH to parse(
                """
                🐣|Anak Ayam Hitung
                🐰|Kelinci Lompat
                🐢|Kura-kura Sabar
                🦊|Rubah Cerdik
                🐼|Panda Pintar
                🐨|Koala Kalem
                🦁|Singa Berani
                🐯|Harimau Tangkas
                🐸|Kodok Lincah
                🐙|Gurita Hitung
                🦉|Burung Hantu Bijak
                🐬|Lumba-lumba Ceria
                🦒|Jerapah Tinggi
                🐘|Gajah Kuat
                🦓|Zebra Belang
                🦜|Beo Pintar
                🐳|Paus Raksasa
                🦄|Unicorn Ajaib
                🐉|Naga Angka
                🦖|Dino Hebat
                🦅|Elang Juara
                🐝|Lebah Rajin
                🦋|Kupu-kupu Cantik
                🐞|Kepik Merah
                🏆|Raja Matematika
                """
            ),
            Subject.INDONESIAN to parse(
                """
                🌷|Tulip Merah
                🌻|Bunga Matahari
                🌹|Mawar Wangi
                🌼|Bunga Kuning
                🍀|Daun Semanggi
                🌵|Kaktus Kuat
                🍄|Jamur Ajaib
                🌈|Pelangi Ceria
                ⭐|Bintang Baca
                🌙|Bulan Sabit
                ☀️|Matahari Pagi
                ⛅|Awan Teduh
                ❄️|Kepingan Salju
                🔥|Api Semangat
                🌊|Ombak Laut
                🍎|Apel Merah
                🍓|Stroberi Manis
                🍉|Semangka Segar
                🍇|Anggur Ungu
                🥭|Mangga Harum
                📚|Kutu Buku
                ✏️|Pensil Ajaib
                🎨|Kuas Warna
                📝|Penulis Cilik
                👑|Raja Bahasa
                """
            ),
            Subject.ENGLISH to parse(
                """
                🚗|Red Car
                🚌|School Bus
                🚲|Bicycle
                🛵|Scooter
                🚂|Train
                ✈️|Airplane
                🚁|Helicopter
                🚀|Rocket
                🛸|UFO
                🌍|Planet Earth
                🪐|Saturn
                🌟|Shining Star
                🌠|Shooting Star
                🎈|Balloon
                🎁|Gift Box
                🎉|Party Popper
                🎸|Guitar
                🥁|Drum
                🎺|Trumpet
                🎻|Violin
                ⚽|Football
                🏀|Basketball
                🎯|Bullseye
                🏅|Gold Medal
                👑|English King
                """
            ),
            Subject.ARABIC to parse(
                """
                🌙|Hilal
                ⭐|Najm (Bintang)
                🐫|Jamal (Unta)
                🌴|Pohon Kurma
                🕌|Masjid Indah
                📖|Kitab Ilmu
                🏮|Lentera
                🧭|Kompas
                🏜️|Padang Pasir
                🐎|Kuda Arab
                🦅|Elang Gurun
                🍯|Madu Manis
                🫖|Teko Teh
                🧆|Falafel
                🥙|Roti Isi
                ⛲|Air Mancur
                🌺|Bunga Gurun
                🐪|Unta Kecil
                🌅|Matahari Terbit
                🌌|Langit Malam
                🕋|Rumah Allah
                📿|Tasbih
                🪔|Lampu Minyak
                💎|Permata
                👑|Juara Arab
                """
            ),
            Subject.PKN to parse(
                """
                🇮🇩|Merah Putih
                🦅|Garuda Muda
                🌳|Pohon Beringin
                🌾|Padi & Kapas
                ⭐|Bintang Emas
                🤝|Tangan Bersatu
                🏝️|Pulau Indah
                🌋|Gunung Api
                🐅|Harimau Sumatra
                🦏|Badak Jawa
                🦧|Orangutan
                🐉|Komodo
                🦚|Merak Hijau
                🌺|Bunga Rafflesia
                🌸|Melati Putih
                🛕|Candi Megah
                🏠|Rumah Adat
                🎭|Topeng Budaya
                🥁|Kendang
                🎶|Lagu Nusantara
                🍛|Nasi Goreng
                🥥|Kelapa Muda
                🛶|Perahu Pinisi
                🎖️|Pahlawan Cilik
                👑|Juara Pancasila
                """
            ),
            Subject.GERMAN to parse(
                """
                🥨|Brezel Lezat
                🏰|Schloss Ajaib
                🐻|Teddybär
                🚂|Kereta Uap
                🧃|Apfelsaft
                🌲|Hutan Hitam
                🦉|Eule Bijak
                🐿️|Tupai Lincah
                🦔|Landak Mungil
                🦌|Rusa Hutan
                ⚽|Fußball Hebat
                🚗|Auto Cepat
                🎻|Biola Merdu
                ⛄|Manusia Salju
                🍰|Kuchen Manis
                🌭|Wurst Gurih
                🧀|Keju Lezat
                🎡|Bianglala
                🏔️|Pegunungan Alpen
                🦢|Angsa Putih
                🍄|Jamur Hutan
                🐞|Marienkäfer
                🎈|Balon Ceria
                🏅|Medali Emas
                👑|Deutsch-König
                """
            ),
            Subject.ISLAMIC to parse(
                """
                🌙|Bulan Sabit
                ⭐|Bintang Malam
                🕌|Masjid Indah
                📖|Al-Qur'an Mulia
                🤲|Tangan Berdoa
                📿|Tasbih Zikir
                🕋|Ka'bah
                🐫|Unta Sabar
                🌴|Pohon Kurma
                🏮|Lentera Ramadan
                🍲|Hidangan Berbuka
                🌅|Fajar Subuh
                🌇|Senja Magrib
                💧|Air Wudhu
                🧕|Anak Salehah
                🧒|Anak Saleh
                🎁|Hadiah Idul Fitri
                🐑|Domba Kurban
                🌸|Akhlak Mulia
                💚|Hati Bersih
                🕊️|Merpati Damai
                ☀️|Cahaya Iman
                🌈|Rahmat Allah
                🏆|Hafiz Cilik
                👑|Juara Anak Saleh
                """
            ),
            Subject.SCIENCE to parse(
                """
                👁️|Mata Pengamat
                🦷|Gigi Sehat
                🐞|Kepik Kecil
                🌙|Bulan Sabit
                🧊|Es Batu
                🌱|Tunas Hijau
                🌦️|Cuaca Ceria
                🐢|Kura-kura
                🐣|Anak Ayam
                💧|Tetes Air
                ⚡|Kilat Energi
                🧲|Magnet Ajaib
                🌻|Bunga Matahari
                🦁|Raja Rimba
                🔊|Gelombang Bunyi
                🦋|Metamorfosis
                🫁|Paru-paru Sehat
                🍎|Gizi Seimbang
                ❤️|Jantung Kuat
                🌡️|Termometer
                🪐|Planet Cincin
                🌍|Bumi Biru
                💡|Bola Lampu
                🧬|Ilmuwan Cilik
                🚀|Astronaut Juara
                """
            ),
            Subject.ISLAMIC_ART to parse(
                """
                🧢|Peci Rapi
                🕌|Kubah Masjid
                🥁|Rebana Ceria
                🎶|Nada Shalawat
                ✒️|Qalam Kaligrafi
                🌙|Hilal Ramadan
                🍙|Ketupat Lebaran
                📅|Kalender Hijriah
                🖋️|Khat Naskhi
                ✴️|Motif Geometris
                🏛️|Masjid Istiqlal
                🕋|Masjidil Haram
                🪕|Gambus Merdu
                💃|Tari Saman
                🏮|Pawai Obor
                📖|Qari Cilik
                🌟|Wali Songo
                🎭|Wayang Dakwah
                👑|Kesultanan
                🏯|Keraton Tua
                🔭|Ilmuwan Muslim
                🌇|Alhambra
                🎨|Kaligrafer Muda
                🤝|Cinta Budaya
                🏆|Juara Seni Islam
                """
            )
        )
    }

    fun stickerFor(subject: Subject, level: Int): RewardSticker =
        stickers[subject]?.getOrNull(level - 1) ?: RewardSticker("🌟", "Bintang Hebat")

    fun allStickers(subject: Subject): List<RewardSticker> = stickers[subject].orEmpty()

    private val trophyRanks = listOf(
        5 to ("🥉" to "Piala Perunggu"),
        10 to ("🥈" to "Piala Perak"),
        15 to ("🥇" to "Piala Emas"),
        20 to ("💎" to "Piala Berlian"),
        25 to ("👑" to "Mahkota Juara")
    )

    fun trophyFor(subject: Subject, level: Int): MilestoneTrophy? =
        trophyRanks.firstOrNull { it.first == level }?.let { (lvl, t) ->
            MilestoneTrophy(lvl, t.first, "${t.second} ${subject.title}")
        }

    fun allTrophies(subject: Subject): List<MilestoneTrophy> =
        trophyRanks.map { (lvl, t) -> MilestoneTrophy(lvl, t.first, "${t.second} ${subject.title}") }

    /** Koin bonus saat pertama kali menyelesaikan jenjang. */
    fun firstClearBonus(level: Int): Int = 20 + ((level - 1) / 5) * 10 + if (level % 5 == 0) 50 else 0
}
