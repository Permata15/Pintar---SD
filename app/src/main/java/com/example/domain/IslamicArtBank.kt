package com.example.domain

object IslamicArtBank {

    /** Benda: nama | emoji | kegunaan | kelompok (busana/ibadah/musik/masjid) */
    val items: List<List<String>> by lazy {
        """
        Peci (kopiah)|🧢|Penutup kepala laki-laki saat shalat|busana
        Mukena|🧕|Pakaian shalat untuk perempuan|busana
        Sarung|🟦|Kain bawahan yang dipakai saat shalat|busana
        Baju koko|👕|Baju muslim laki-laki|busana
        Jilbab (kerudung)|🧕|Penutup kepala perempuan muslim|busana
        Sajadah|🟩|Alas untuk shalat|ibadah
        Tasbih|📿|Alat bantu menghitung zikir|ibadah
        Al-Qur'an|📖|Kitab suci yang dibaca umat Islam|ibadah
        Rebana|🥁|Alat musik pukul berbingkai untuk shalawat|musik
        Beduk|🛢️|Dipukul sebagai tanda masuk waktu shalat|musik
        Gambus|🪕|Alat musik petik khas Melayu-Arab|musik
        Marawis|🪘|Alat musik pukul kecil untuk kesenian marawis|musik
        Kubah|🕌|Atap masjid yang berbentuk setengah bola|masjid
        Menara|🗼|Bangunan tinggi tempat mengumandangkan azan|masjid
        Mihrab|🧭|Tempat imam memimpin shalat|masjid
        Mimbar|🪜|Tempat khatib berkhotbah|masjid
        Tempat wudhu|🚰|Tempat bersuci sebelum shalat|masjid
        """.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() }.map { l -> l.split("|").map { it.trim() } }
    }

    val hijriMonths = listOf(
        "Muharram", "Safar", "Rabiulawal", "Rabiulakhir", "Jumadilawal", "Jumadilakhir",
        "Rajab", "Syakban", "Ramadan", "Syawal", "Zulkaidah", "Zulhijah"
    )

    /** Hari besar Islam: nama | tanggal */
    val holidays = listOf(
        "Tahun Baru Islam" to "1 Muharram",
        "Hari Asyura" to "10 Muharram",
        "Maulid Nabi Muhammad SAW" to "12 Rabiulawal",
        "Isra Mikraj" to "27 Rajab",
        "Nuzulul Qur'an" to "17 Ramadan",
        "Idul Fitri" to "1 Syawal",
        "Idul Adha" to "10 Zulhijah"
    )

    /** Jenis khat: nama | ciri */
    val khat = listOf(
        "Naskhi" to "Mudah dibaca dan dipakai pada mushaf Al-Qur'an",
        "Tsuluts" to "Indah dan berlekuk, sering untuk hiasan dan judul",
        "Kufi" to "Kaku dan bersudut, termasuk khat tertua",
        "Diwani" to "Meliuk-liuk, berasal dari masa Turki Utsmani",
        "Riq'ah" to "Sederhana dan cepat, untuk tulisan sehari-hari",
        "Farisi" to "Miring ke kanan, berasal dari Persia"
    )

    /** Wali Songo: nama | nama asli | ciri dakwah/peninggalan */
    val waliSongo = listOf(
        listOf("Sunan Gresik", "Maulana Malik Ibrahim", "Wali yang pertama datang, berdakwah lewat perdagangan dan pengobatan di Gresik"),
        listOf("Sunan Ampel", "Raden Rahmat", "Mendirikan pesantren Ampel Denta di Surabaya"),
        listOf("Sunan Bonang", "Raden Makdum Ibrahim", "Berdakwah dengan gamelan bonang dan tembang Tombo Ati"),
        listOf("Sunan Drajat", "Raden Qasim", "Terkenal dengan ajaran menolong fakir miskin"),
        listOf("Sunan Kudus", "Ja'far Shadiq", "Membangun Masjid Menara Kudus yang menaranya mirip candi"),
        listOf("Sunan Giri", "Raden Paku", "Menciptakan permainan anak seperti cublak-cublak suweng"),
        listOf("Sunan Kalijaga", "Raden Said", "Berdakwah dengan wayang kulit dan lagu Lir-Ilir"),
        listOf("Sunan Muria", "Raden Umar Said", "Berdakwah di daerah Gunung Muria"),
        listOf("Sunan Gunung Jati", "Syarif Hidayatullah", "Menyebarkan Islam di Cirebon dan Banten")
    )

    /** Kerajaan Islam: nama | daerah | tokoh */
    val kingdoms = listOf(
        listOf("Samudera Pasai", "Aceh", "Sultan Malik as-Saleh"),
        listOf("Aceh Darussalam", "Aceh", "Sultan Iskandar Muda"),
        listOf("Demak", "Jawa Tengah", "Raden Patah"),
        listOf("Banten", "Banten", "Sultan Ageng Tirtayasa"),
        listOf("Mataram Islam", "Yogyakarta dan Jawa Tengah", "Sultan Agung"),
        listOf("Gowa-Tallo", "Sulawesi Selatan", "Sultan Hasanuddin"),
        listOf("Ternate", "Maluku Utara", "Sultan Baabullah"),
        listOf("Cirebon", "Jawa Barat", "Sunan Gunung Jati")
    )

    /** Ilmuwan muslim: nama | bidang/karya */
    val scientists = listOf(
        "Ibnu Sina" to "Kedokteran, menulis buku Al-Qanun fi ath-Thibb",
        "Al-Khawarizmi" to "Matematika, pencetus aljabar dan algoritma",
        "Ibnu Battuta" to "Penjelajah dunia dari Maroko",
        "Ibnu Haitham" to "Ilmu cahaya (optik) dan kamera obscura",
        "Al-Jazari" to "Penemu mesin dan jam gajah",
        "Jabir bin Hayyan" to "Ilmu kimia",
        "Al-Biruni" to "Astronomi dan mengukur keliling bumi",
        "Ibnu Khaldun" to "Ilmu sejarah dan sosiologi",
        "Fatimah al-Fihri" to "Mendirikan Universitas Al-Qarawiyyin di Maroko",
        "Abbas bin Firnas" to "Mencoba terbang dengan sayap buatan"
    )

    val facts: Map<String, List<List<String>>> by lazy {
        factGroups(
            """
            #masjid
            Rumah ibadah umat Islam disebut ...|Masjid|Gereja|Pura|Vihara
            Bagian masjid berbentuk setengah bola di atap disebut ...|Kubah|Mimbar|Mihrab|Serambi
            Tempat imam memimpin shalat di masjid disebut ...|Mihrab|Menara|Beduk|Serambi
            Tempat khatib menyampaikan khotbah Jumat disebut ...|Mimbar|Kubah|Mihrab|Menara
            Bangunan tinggi di masjid tempat mengumandangkan azan disebut ...|Menara|Kubah|Mimbar|Pagar
            Masjid kecil atau musala disebut juga ...|Langgar atau surau|Candi|Keraton|Benteng
            Sebelum masuk masjid, alas kaki sebaiknya ...|Dilepas dan dirapikan|Dipakai sampai dalam|Dilempar|Dibawa ke saf
            Saat berada di masjid, kita sebaiknya ...|Tenang dan menjaga kebersihan|Berlari-larian|Berteriak|Makan di tempat shalat
            #musik
            Kesenian memukul rebana sambil melantunkan shalawat disebut ...|Hadrah|Wayang|Ketoprak|Reog
            Lagu bernuansa islami yang sering dinyanyikan tanpa alat musik disebut ...|Nasyid|Dangdut|Keroncong|Jaipong
            Kesenian lagu islami yang diiringi rebana dan dinyanyikan bersama disebut ...|Qasidah|Opera|Rock|Campursari
            Alat musik pukul yang dipakai dalam hadrah adalah ...|Rebana|Seruling|Gitar listrik|Biola
            Gambus dimainkan dengan cara ...|Dipetik|Ditiup|Dipukul|Digesek
            Rebana dimainkan dengan cara ...|Dipukul|Dipetik|Ditiup|Digesek
            Beduk di masjid dipukul sebagai tanda ...|Masuk waktu shalat|Bel sekolah|Pasar buka|Tidur siang
            Pujian kepada Nabi Muhammad SAW yang dilantunkan disebut ...|Shalawat|Mantra|Tembang dolanan|Pantun
            Kesenian perkusi bernuansa Arab yang populer di Betawi adalah ...|Marawis|Angklung|Sasando|Kolintang
            Orkes yang memakai alat musik gambus disebut orkes ...|Gambus|Gamelan|Simfoni|Keroncong
            #tradisi
            Makanan khas yang identik dengan Lebaran adalah ...|Ketupat|Pizza|Burger|Sushi
            Malam sebelum Idul Fitri diisi dengan mengumandangkan ...|Takbir|Lagu pop|Pantun|Tembang
            Kegiatan saling bermaafan setelah Lebaran disebut ...|Halalbihalal|Ngabuburit|Sekaten|Mudik
            Kegiatan menunggu waktu berbuka puasa disebut ...|Ngabuburit|Halalbihalal|Takbiran|Tabuik
            Pulang ke kampung halaman menjelang Lebaran disebut ...|Mudik|Ngabuburit|Halalbihalal|Takbiran
            Saat Idul Adha, umat Islam yang mampu menyembelih hewan ...|Kurban|Peliharaan|Liar|Laut
            Zakat yang wajib dibayar menjelang Idul Fitri adalah zakat ...|Fitrah|Mal|Profesi|Pertanian
            Makan sahur dilakukan pada waktu ...|Sebelum subuh|Siang hari|Sore hari|Tengah hari
            #bulan
            Bulan pertama dalam kalender Hijriah adalah ...|Muharram|Ramadan|Syawal|Rajab
            Bulan terakhir dalam kalender Hijriah adalah ...|Zulhijah|Muharram|Ramadan|Syakban
            Kalender Islam dihitung berdasarkan peredaran ...|Bulan|Matahari|Bintang|Planet
            Kalender Hijriah dimulai dari peristiwa ... Nabi Muhammad SAW.|Hijrah ke Madinah|Kelahiran|Isra Mikraj|Perang Badar
            Jumlah bulan dalam kalender Hijriah adalah ...|12|10|11|13
            #kaligrafi
            Seni menulis indah huruf Arab disebut ...|Kaligrafi|Batik|Ukir kayu|Lukis wajah
            Pena khusus untuk menulis kaligrafi disebut ...|Qalam|Kuas cat|Spidol papan|Kapur
            Qalam tradisional biasanya dibuat dari ...|Bambu atau kayu handam|Besi|Plastik|Kaca
            Lomba menulis indah ayat Al-Qur'an disebut ...|Musabaqah Khattil Qur'an (MKQ)|Musabaqah Hifzhil Qur'an|Lomba azan|Lomba pidato
            Kaligrafi bisa dibuat di atas ...|Kertas, kanvas, kayu, dan kaca|Air|Udara|Asap
            Hiasan kaligrafi sering terdapat di dinding ...|Masjid|Kolam renang|Kandang|Jalan raya
            Khat yang paling mudah dibaca untuk pemula adalah ...|Naskhi|Diwani|Kufi|Tsuluts
            #ornamen
            Hiasan pada masjid biasanya bermotif ...|Tumbuhan, geometris, dan kaligrafi|Wajah manusia|Gambar hewan|Tokoh kartun
            Motif hiasan berupa sulur daun yang berulang disebut ...|Arabesk|Batik parang|Mozaik wajah|Graffiti
            Motif hiasan dari bentuk segitiga, lingkaran, dan bintang disebut motif ...|Geometris|Abstrak wajah|Hewan|Pemandangan
            Hiasan dari potongan keramik kecil yang disusun disebut ...|Mozaik|Batik|Tenun|Anyaman
            Kerajinan memahat kayu dengan hiasan kaligrafi banyak terdapat di kota ...|Jepara|Bandung|Bogor|Bekasi
            #masjidindo
            Masjid terbesar di Indonesia yang berada di Jakarta adalah ...|Masjid Istiqlal|Masjid Agung Demak|Masjid Kubah Emas|Masjid Al-Jabbar
            Arsitek Masjid Istiqlal adalah Friedrich Silaban yang beragama Kristen. Ini menunjukkan sikap ...|Toleransi|Permusuhan|Kesombongan|Kecurangan
            Masjid Raya Baiturrahman terletak di kota ...|Banda Aceh|Medan|Padang|Palembang
            Masjid Agung Jawa Tengah yang memiliki payung raksasa terletak di kota ...|Semarang|Surabaya|Bandung|Yogyakarta
            Masjid Al-Jabbar yang megah terletak di kota ...|Bandung|Jakarta|Surabaya|Makassar
            Masjid Dian Al-Mahri yang terkenal dengan kubah emasnya berada di ...|Depok|Bogor|Bekasi|Tangerang
            Masjid Amirul Mukminin yang tampak terapung di laut berada di ...|Makassar|Manado|Ambon|Jayapura
            Masjid Raya Sumatera Barat beratap gonjong seperti rumah gadang berada di ...|Padang|Pekanbaru|Jambi|Bengkulu
            Masjid Raya Al-Azhom yang terkenal dengan kubahnya berada di ...|Kota Tangerang|Kota Bogor|Kota Bandung|Kota Medan
            #masjiddunia
            Masjid yang di dalamnya terdapat Ka'bah adalah ...|Masjidil Haram|Masjid Nabawi|Masjid Biru|Masjid Istiqlal
            Masjid Nabawi yang memiliki kubah hijau terletak di kota ...|Madinah|Mekah|Kairo|Istanbul
            Masjid Al-Aqsa terletak di ...|Yerusalem, Palestina|Madinah|Mekah|Baghdad
            Masjid Biru (Sultan Ahmed) yang memiliki enam menara terletak di ...|Istanbul, Turki|Kairo, Mesir|Jakarta|Madinah
            Masjid Syekh Zayed yang berwarna putih megah terletak di ...|Abu Dhabi, Uni Emirat Arab|Istanbul, Turki|Kuala Lumpur|Mekah
            Taj Mahal yang terkenal indah adalah bangunan makam di negara ...|India|Turki|Mesir|Indonesia
            Istana Alhambra peninggalan Islam yang indah terletak di negara ...|Spanyol|Inggris|Jepang|Brasil
            Masjid Hassan II yang sebagian berdiri di atas laut terletak di ...|Maroko|Malaysia|Brunei|Pakistan
            Masjid Faisal yang berbentuk seperti tenda terletak di ...|Pakistan|Arab Saudi|Turki|Indonesia
            #tari
            Tari Saman berasal dari daerah ...|Aceh|Bali|Papua|Jawa Timur
            Tari Saman ditetapkan UNESCO sebagai warisan budaya dunia pada tahun ...|2011|1945|1998|2020
            Tari Zapin adalah tarian khas budaya ...|Melayu|Papua|Bali|Dayak
            Tari Zapin biasanya diiringi alat musik ...|Gambus dan marwas|Angklung|Sasando|Kolintang
            Tari Seudati dan Ratoh Jaroe berasal dari ...|Aceh|Bali|Maluku|Kalimantan
            Rapa'i adalah alat musik rebana besar dari ...|Aceh|Betawi|Bali|Papua
            Ciri tari Saman adalah ...|Gerakan tangan cepat dan kompak sambil duduk|Menari dengan topeng|Menari di atas kuda|Menari sambil berlari
            #tradisidaerah
            Tradisi Sekaten untuk memperingati Maulid Nabi diadakan di ...|Yogyakarta dan Surakarta|Aceh|Papua|Bali
            Tradisi Grebeg Maulud di Yogyakarta ditandai dengan arak-arakan ...|Gunungan|Kapal laut|Barongsai|Ondel-ondel
            Tradisi Tabuik pada bulan Muharram diadakan di ...|Pariaman, Sumatra Barat|Semarang|Cirebon|Makassar
            Tradisi Dugderan untuk menyambut Ramadan diadakan di ...|Semarang|Padang|Banda Aceh|Ternate
            Warak Ngendog adalah hewan khayalan yang muncul dalam tradisi ...|Dugderan|Sekaten|Tabuik|Meugang
            Tradisi Meugang (makan daging bersama sebelum Ramadan) berasal dari ...|Aceh|Bali|Papua|Jawa Barat
            Tradisi mandi bersih menjelang Ramadan di Jawa disebut ...|Padusan|Sekaten|Tabuik|Ngabuburit
            Pawai obor biasanya diadakan untuk menyambut ...|Tahun Baru Islam|Hari Kartini|Hari Kemerdekaan|Tahun Baru Imlek
            Lebaran Ketupat biasanya dirayakan seminggu setelah ...|Idul Fitri|Idul Adha|Maulid Nabi|Isra Mikraj
            #quran
            Membaca Al-Qur'an dengan lagu dan irama yang indah disebut ...|Tilawah|Tartil|Tajwid|Tafsir
            Membaca Al-Qur'an dengan perlahan dan benar disebut ...|Tartil|Tilawah|Tafsir|Tahlil
            Ilmu tentang cara membaca Al-Qur'an dengan benar disebut ...|Tajwid|Tafsir|Tarikh|Fikih
            Laki-laki yang pandai membaca Al-Qur'an dengan indah disebut ...|Qari|Hafiz|Imam|Muazin
            Perempuan yang pandai membaca Al-Qur'an dengan indah disebut ...|Qariah|Hafizah|Muazin|Imam
            Orang yang hafal Al-Qur'an disebut ...|Hafiz|Qari|Khatib|Muazin
            Lomba membaca Al-Qur'an tingkat nasional disebut ...|MTQ (Musabaqah Tilawatil Qur'an)|Porseni|Olimpiade Sains|Pramuka
            Lomba menghafal Al-Qur'an disebut ...|Musabaqah Hifzhil Qur'an|Musabaqah Khattil Qur'an|Lomba azan|Lomba qasidah
            #dakwah
            Wali Songo artinya ...|Sembilan wali|Lima wali|Sepuluh raja|Tujuh guru
            Wali Songo menyebarkan Islam terutama di pulau ...|Jawa|Sumatra|Kalimantan|Papua
            Sunan Kalijaga berdakwah menggunakan media ...|Wayang kulit|Film|Radio|Surat kabar
            Lagu Lir-Ilir yang berisi nasihat dikenal sebagai karya ...|Sunan Kalijaga|Sunan Gresik|Sunan Ampel|Sunan Drajat
            Sunan Bonang memakai alat musik ... untuk berdakwah.|Bonang (gamelan)|Gitar|Piano|Biola
            Menara Masjid Kudus mirip bangunan ...|Candi|Kastil Eropa|Pagoda|Piramida
            Cara Wali Songo berdakwah adalah ...|Damai dan memakai budaya setempat|Dengan paksaan|Dengan perang|Diam saja
            Baju takwa (baju koko) dikaitkan dengan ciptaan ...|Sunan Kalijaga|Sunan Muria|Sunan Giri|Sunan Ampel
            #kerajaan
            Kerajaan Islam pertama di Indonesia adalah ...|Samudera Pasai|Majapahit|Sriwijaya|Kutai
            Kerajaan Islam pertama di Pulau Jawa adalah ...|Demak|Mataram Hindu|Singasari|Tarumanegara
            Raja pertama Kerajaan Demak adalah ...|Raden Patah|Sultan Agung|Sultan Hasanuddin|Gajah Mada
            Sultan Hasanuddin dijuluki ...|Ayam Jantan dari Timur|Macan Asia|Singa Laut|Garuda Muda
            Sultan Ageng Tirtayasa adalah sultan terkenal dari Kesultanan ...|Banten|Aceh|Ternate|Gowa
            Masjid Agung Banten memiliki menara yang mirip ...|Mercusuar|Candi|Pagoda|Piramida
            Istana Maimun peninggalan Kesultanan Deli terletak di kota ...|Medan|Banda Aceh|Palembang|Pontianak
            Keraton Kasepuhan adalah peninggalan kerajaan Islam di ...|Cirebon|Banten|Demak|Ternate
            Masjid Agung Demak terkenal dengan tiang yang dibuat dari serpihan kayu yang disebut ...|Soko tatal|Soko guru emas|Tiang besi|Tiang batu
            Islam masuk ke Indonesia terutama dibawa oleh ...|Para pedagang|Para tentara|Para penjajah|Para pelaut Eropa
            #sikap
            Sikap yang baik saat mendengar azan adalah ...|Berhenti bermain dan mendengarkan|Menyalakan musik keras|Berteriak|Terus bermain gim
            Saat menampilkan kesenian islami, kita sebaiknya memakai pakaian ...|Sopan dan menutup aurat|Sembarangan|Kotor|Robek
            Cara menghargai hasil kaligrafi teman adalah ...|Memuji dan tidak merusaknya|Mencoretnya|Mengejeknya|Membuangnya
            Melestarikan seni budaya Islam dapat dilakukan dengan ...|Mempelajari dan menampilkannya|Melupakannya|Mengejeknya|Merusaknya
            Saat teman berbeda agama merayakan hari raya, kita sebaiknya ...|Menghormatinya|Mengganggunya|Mengejeknya|Menjauhinya
            Merawat Al-Qur'an dilakukan dengan ...|Menyimpannya di tempat yang bersih dan tinggi|Menaruhnya di lantai|Mencoretinya|Menjadikannya alas
            """
        )
    }

    fun factsOf(vararg topics: String): List<List<String>> = topics.flatMap { facts[it].orEmpty() }
}
