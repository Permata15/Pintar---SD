package com.example.domain

/** Data hewan untuk soal sains. Tanda "-" berarti tidak dipakai untuk soal. */
data class AnimalFact(
    val name: String,
    val emoji: String,
    val diet: String,       // herbivora / karnivora / omnivora
    val habitat: String,    // darat / air / udara / darat dan air
    val breed: String,      // bertelur / melahirkan
    val cover: String,      // bulu / rambut / sisik / cangkang / kulit lembap / -
    val move: String,       // berjalan / terbang / berenang / melata / melompat / memanjat
    val breathe: String,    // paru-paru / insang / trakea / kulit dan paru-paru
    val food: String
)

private fun sciRows(raw: String): List<List<String>> =
    raw.trim().lines().map { it.trim() }.filter { it.isNotEmpty() }.map { l -> l.split("|").map { it.trim() } }

/** Membaca kumpulan soal fakta: "#topik" lalu baris "tanya|jawab|salah1|salah2|salah3". */
internal fun factGroups(raw: String): Map<String, List<List<String>>> {
    val map = LinkedHashMap<String, MutableList<List<String>>>()
    var topic = "umum"
    raw.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() }.forEach { line ->
        if (line.startsWith("#")) topic = line.drop(1).trim()
        else map.getOrPut(topic) { mutableListOf() }.add(line.split("|").map { it.trim() })
    }
    return map
}

object ScienceBank {

    val animals: List<AnimalFact> by lazy {
        sciRows(
            """
            Kucing|🐱|karnivora|darat|melahirkan|rambut|berjalan|paru-paru|daging dan ikan
            Sapi|🐄|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput
            Kambing|🐐|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput dan daun
            Kuda|🐴|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput
            Kelinci|🐰|herbivora|darat|melahirkan|rambut|melompat|paru-paru|wortel dan sayuran
            Harimau|🐯|karnivora|darat|melahirkan|rambut|berjalan|paru-paru|daging
            Singa|🦁|karnivora|darat|melahirkan|rambut|berjalan|paru-paru|daging
            Ayam|🐔|omnivora|darat|bertelur|bulu|berjalan|paru-paru|biji-bijian dan cacing
            Bebek|🦆|omnivora|darat dan air|bertelur|bulu|berenang|paru-paru|biji-bijian dan ikan kecil
            Burung pipit|🐦|herbivora|udara|bertelur|bulu|terbang|paru-paru|biji-bijian
            Elang|🦅|karnivora|udara|bertelur|bulu|terbang|paru-paru|ikan dan hewan kecil
            Ikan mas|🐟|omnivora|air|bertelur|sisik|berenang|insang|lumut dan cacing kecil
            Paus|🐳|karnivora|air|melahirkan|-|berenang|paru-paru|ikan kecil dan udang kecil
            Lumba-lumba|🐬|karnivora|air|melahirkan|-|berenang|paru-paru|ikan
            Katak|🐸|karnivora|darat dan air|bertelur|kulit lembap|melompat|kulit dan paru-paru|serangga
            Ular|🐍|karnivora|darat|bertelur|sisik|melata|paru-paru|tikus dan katak
            Kura-kura|🐢|omnivora|darat dan air|bertelur|cangkang|berjalan|paru-paru|tumbuhan dan hewan kecil
            Buaya|🐊|karnivora|darat dan air|bertelur|sisik|berenang|paru-paru|ikan dan daging
            Kupu-kupu|🦋|herbivora|udara|bertelur|-|terbang|trakea|nektar bunga
            Lebah|🐝|herbivora|udara|bertelur|-|terbang|trakea|nektar bunga
            Semut|🐜|omnivora|darat|bertelur|-|berjalan|trakea|gula dan serangga kecil
            Belalang|🦗|herbivora|darat|bertelur|-|melompat|trakea|daun
            Gajah|🐘|herbivora|darat|melahirkan|-|berjalan|paru-paru|daun dan rumput
            Monyet|🐒|omnivora|darat|melahirkan|rambut|memanjat|paru-paru|buah dan serangga
            Beruang|🐻|omnivora|darat|melahirkan|rambut|berjalan|paru-paru|ikan, madu, dan buah
            Tikus|🐭|omnivora|darat|melahirkan|rambut|berjalan|paru-paru|biji-bijian dan sisa makanan
            Jerapah|🦒|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|daun pohon
            Zebra|🦓|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput
            Unta|🐫|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput dan daun
            Pinguin|🐧|karnivora|darat dan air|bertelur|bulu|berenang|paru-paru|ikan
            Domba|🐑|herbivora|darat|melahirkan|rambut|berjalan|paru-paru|rumput
            Udang|🦐|omnivora|air|bertelur|cangkang|berenang|insang|lumut dan hewan kecil
            Kepiting|🦀|omnivora|darat dan air|bertelur|cangkang|berjalan|insang|ikan kecil dan sisa makanan
            Gurita|🐙|karnivora|air|bertelur|-|berenang|insang|kepiting dan ikan
            """
        ).map { AnimalFact(it[0], it[1], it[2], it[3], it[4], it[5], it[6], it[7], it[8]) }
    }

    /** Indra: organ | emoji | nama indra | fungsi */
    val senses = listOf(
        listOf("Mata", "👁️", "indra penglihat", "melihat"),
        listOf("Telinga", "👂", "indra pendengar", "mendengar"),
        listOf("Hidung", "👃", "indra pembau (penciuman)", "mencium bau"),
        listOf("Lidah", "👅", "indra pengecap", "merasakan rasa makanan"),
        listOf("Kulit", "✋", "indra peraba", "merasakan sentuhan, panas, dan dingin")
    )

    /** Situasi indra: kegiatan | organ */
    val senseSituations: List<List<String>> by lazy {
        sciRows(
            """
            Melihat pelangi yang indah|Mata
            Membaca buku cerita|Mata
            Menonton kartun di televisi|Mata
            Mendengar suara azan|Telinga
            Mendengar kicauan burung|Telinga
            Mendengar lagu kesukaan|Telinga
            Mencium harumnya bunga melati|Hidung
            Mencium bau kue yang baru matang|Hidung
            Mencium bau sampah yang tidak sedap|Hidung
            Merasakan manisnya permen|Lidah
            Merasakan asinnya garam|Lidah
            Merasakan asamnya jeruk nipis|Lidah
            Merasakan air hangat saat mandi|Kulit
            Merasakan lembutnya bulu kucing|Kulit
            Merasakan dinginnya es batu di tangan|Kulit
            """
        )
    }

    val healthyHabits = listOf(
        "Mandi dua kali sehari", "Menggosok gigi sebelum tidur", "Mencuci tangan sebelum makan",
        "Memotong kuku secara teratur", "Makan sayur dan buah", "Minum air putih yang cukup",
        "Tidur yang cukup di malam hari", "Berolahraga setiap pagi", "Membaca di tempat yang terang",
        "Membuang sampah pada tempatnya", "Memakai alas kaki saat bermain di luar"
    )
    val unhealthyHabits = listOf(
        "Jajan sembarangan di pinggir jalan", "Makan permen terlalu banyak", "Membaca sambil tiduran di tempat gelap",
        "Jarang mandi", "Begadang sampai larut malam", "Menonton TV terlalu dekat",
        "Mengorek telinga dengan benda tajam", "Malas menggosok gigi", "Bermain hujan sampai kedinginan"
    )

    /** Benda dan wujudnya: nama | emoji | wujud */
    val matter: List<List<String>> by lazy {
        sciRows(
            """
            Batu|🪨|padat
            Kayu|🪵|padat
            Buku|📘|padat
            Es batu|🧊|padat
            Kursi|🪑|padat
            Pensil|✏️|padat
            Bola|⚽|padat
            Sendok|🥄|padat
            Air|💧|cair
            Susu|🥛|cair
            Minyak goreng|🫗|cair
            Kecap|🍶|cair
            Jus jeruk|🧃|cair
            Teh|🍵|cair
            Sirup|🥤|cair
            Udara|🌬️|gas
            Asap|💨|gas
            Uap air panas|♨️|gas
            Gas dalam balon|🎈|gas
            Oksigen|🫧|gas
            """
        )
    }

    /** Perubahan wujud: contoh | nama perubahan */
    val phaseExamples: List<List<String>> by lazy {
        sciRows(
            """
            Es batu dibiarkan di luar kulkas lama-lama menjadi air|Mencair
            Cokelat dipanaskan menjadi lembek dan cair|Mencair
            Lilin yang menyala meleleh|Mencair
            Mentega dipanaskan di wajan|Mencair
            Air dimasukkan ke freezer menjadi es|Membeku
            Air sirup dibuat menjadi es lilin|Membeku
            Air yang direbus lama-lama habis|Menguap
            Pakaian basah dijemur menjadi kering|Menguap
            Genangan air hujan hilang saat siang yang terik|Menguap
            Muncul titik air di daun pada pagi hari|Mengembun
            Gelas berisi es bagian luarnya basah|Mengembun
            Kaca mobil berembun saat hujan|Mengembun
            Kapur barus di lemari lama-lama habis|Menyublim
            Bunga es terbentuk di dinding freezer|Mengkristal
            """
        )
    }
    val phaseNames = listOf("Mencair", "Membeku", "Menguap", "Mengembun", "Menyublim", "Mengkristal")
    val phaseDefs = listOf(
        "padat menjadi cair" to "Mencair", "cair menjadi padat" to "Membeku", "cair menjadi gas" to "Menguap",
        "gas menjadi cair" to "Mengembun", "padat menjadi gas" to "Menyublim", "gas menjadi padat" to "Mengkristal"
    )

    /** Alat & perubahan energi: alat | emoji | energi awal | energi akhir */
    val energyDevices: List<List<String>> by lazy {
        sciRows(
            """
            Setrika listrik|🧺|listrik|panas
            Lampu|💡|listrik|cahaya
            Kipas angin|🌀|listrik|gerak
            Radio|📻|listrik|bunyi
            Bel listrik|🔔|listrik|bunyi
            Blender|🥤|listrik|gerak
            Rice cooker|🍚|listrik|panas
            Senter|🔦|kimia (baterai)|cahaya
            Panel surya|☀️|cahaya|listrik
            Kompor gas|🔥|kimia|panas
            Mobil mainan baterai|🚗|kimia (baterai)|gerak
            """
        )
    }

    /** Planet berurutan dari matahari. */
    val planets = listOf("Merkurius", "Venus", "Bumi", "Mars", "Jupiter", "Saturnus", "Uranus", "Neptunus")

    val conductors = listOf("Besi", "Aluminium", "Tembaga", "Baja", "Seng", "Perak")
    val insulators = listOf("Kayu", "Plastik", "Karet", "Kain", "Gabus", "Kertas")
    val magnetic = listOf("Paku", "Jarum jahit", "Peniti", "Klip kertas besi", "Gunting besi", "Mur dan baut besi")
    val nonMagnetic = listOf("Penghapus karet", "Kertas", "Kayu", "Gelas kaca", "Botol plastik", "Kain")

    /** Bagian tumbuhan yang dimakan: tumbuhan | emoji | bagian */
    val edibleParts: List<List<String>> by lazy {
        sciRows(
            """
            Wortel|🥕|akar
            Singkong|🍠|akar
            Lobak|🥕|akar
            Kentang|🥔|batang
            Tebu|🎋|batang
            Bayam|🥬|daun
            Kangkung|🥬|daun
            Selada|🥗|daun
            Brokoli|🥦|bunga
            Kembang kol|🥦|bunga
            Jagung|🌽|biji
            Kacang tanah|🥜|biji
            Padi (beras)|🍚|biji
            Apel|🍎|buah
            Tomat|🍅|buah
            Pisang|🍌|buah
            """
        )
    }

    /** Fungsi bagian tumbuhan: bagian | fungsi */
    val plantParts = listOf(
        "Akar" to "Menyerap air dan zat hara dari dalam tanah",
        "Batang" to "Mengangkut air dan makanan ke seluruh tubuh tumbuhan",
        "Daun" to "Tempat membuat makanan (fotosintesis)",
        "Bunga" to "Alat perkembangbiakan tumbuhan",
        "Buah" to "Melindungi biji",
        "Biji" to "Calon tumbuhan baru"
    )

    /** Perkembangbiakan tumbuhan: tumbuhan | cara */
    val plantBreed: List<List<String>> by lazy {
        sciRows(
            """
            Mangga|biji
            Padi|biji
            Kacang hijau|biji
            Kentang|umbi batang
            Ubi jalar|umbi akar
            Bawang merah|umbi lapis
            Pisang|tunas
            Bambu|tunas
            Cocor bebek|tunas daun
            Jahe|rimpang
            Kunyit|rimpang
            Tumbuhan paku|spora
            Jamur|spora
            Singkong|stek batang
            Tebu|stek batang
            """
        )
    }
    val plantBreedWays = listOf("biji", "umbi batang", "umbi akar", "umbi lapis", "tunas", "tunas daun", "rimpang", "spora", "stek batang")

    /** Adaptasi: hewan/tumbuhan | ciri adaptasi */
    val adaptations: List<List<String>> by lazy {
        sciRows(
            """
            Unta|Punuk menyimpan cadangan lemak untuk hidup di gurun
            Kaktus|Daun berbentuk duri agar tidak banyak kehilangan air
            Bunglon|Mengubah warna kulit sesuai lingkungan (mimikri)
            Cicak|Memutuskan ekornya saat terancam (autotomi)
            Bebek|Kaki berselaput agar mudah berenang
            Burung pelatuk|Paruh kuat untuk melubangi batang pohon
            Teratai|Daun lebar dan tipis untuk menguapkan air
            Beruang kutub|Bulu tebal agar tetap hangat di tempat dingin
            Landak|Tubuh berduri untuk melindungi diri
            Kelelawar|Memakai pantulan suara (ekolokasi) untuk terbang di malam hari
            Paus|Muncul ke permukaan air untuk bernapas
            Putri malu|Daun menguncup saat disentuh untuk melindungi diri
            """
        )
    }

    /** Daur hidup: hewan | urutan tahap (dipisah >) */
    val lifeCycles = listOf(
        "Kupu-kupu" to listOf("Telur", "Ulat", "Kepompong", "Kupu-kupu"),
        "Katak" to listOf("Telur", "Berudu", "Katak muda", "Katak dewasa"),
        "Nyamuk" to listOf("Telur", "Jentik-jentik", "Pupa", "Nyamuk"),
        "Ayam" to listOf("Telur", "Anak ayam", "Ayam remaja", "Ayam dewasa"),
        "Belalang" to listOf("Telur", "Nimfa", "Belalang dewasa")
    )

    /** Pencernaan berurutan. */
    val digestion = listOf("Mulut", "Kerongkongan", "Lambung", "Usus halus", "Usus besar", "Anus")
    val digestionFn = listOf(
        "Mulut" to "Mengunyah makanan dengan gigi dan air liur",
        "Kerongkongan" to "Jalan makanan dari mulut ke lambung",
        "Lambung" to "Mencerna makanan dengan bantuan asam lambung",
        "Usus halus" to "Menyerap sari-sari makanan",
        "Usus besar" to "Menyerap air dari sisa makanan",
        "Anus" to "Tempat keluarnya sisa makanan"
    )
    val breathing = listOf("Hidung", "Tenggorokan (trakea)", "Bronkus", "Paru-paru")

    /** Soal fakta per topik. */
    val facts: Map<String, List<List<String>>> by lazy {
        factGroups(
            """
            #tubuh
            Kita bernapas menggunakan ...|Hidung dan paru-paru|Mata dan telinga|Tangan dan kaki|Lidah dan gigi
            Untuk berjalan, kita menggunakan ...|Kaki|Telinga|Hidung|Rambut
            Untuk memegang pensil, kita menggunakan ...|Tangan|Kaki|Telinga|Lutut
            Gigi berguna untuk ...|Mengunyah makanan|Mendengar|Melihat|Berjalan
            Manusia memiliki ... panca indra.|5|3|4|6
            Anggota tubuh yang paling atas adalah ...|Kepala|Kaki|Perut|Lutut
            Kita berkedip menggunakan ...|Kelopak mata|Hidung|Bibir|Jari
            Agar gigi kuat dan tidak berlubang, kita harus ...|Menggosok gigi secara teratur|Makan permen terus|Jarang minum air|Tidur larut malam
            Makanan yang menyehatkan tubuh adalah ...|Sayur dan buah|Permen dan soda|Keripik setiap hari|Es krim setiap hari
            Agar mata tetap sehat, kita sebaiknya ...|Membaca di tempat yang terang|Menonton TV sangat dekat|Membaca di tempat gelap|Mengucek mata dengan tangan kotor
            #langit
            Matahari terbit di sebelah ...|Timur|Barat|Utara|Selatan
            Matahari terbenam di sebelah ...|Barat|Timur|Utara|Selatan
            Benda langit yang terlihat terang pada siang hari adalah ...|Matahari|Bulan purnama|Komet|Bintang jatuh
            Pada malam hari yang cerah, di langit tampak ...|Bulan dan bintang|Pelangi|Matahari|Awan hujan
            Matahari memberi kita ...|Cahaya dan panas|Hujan dan salju|Angin dan petir|Suara dan bunyi
            Waktu ketika matahari tepat di atas kepala adalah ...|Siang hari|Pagi hari|Malam hari|Subuh
            Kegiatan yang biasa dilakukan pada malam hari adalah ...|Tidur|Berangkat sekolah|Upacara bendera|Bermain layang-layang
            Bulan yang tampak bulat penuh disebut bulan ...|Purnama|Sabit|Baru|Separuh
            #cuaca
            Cuaca saat langit terang dan matahari bersinar disebut ...|Cerah|Hujan|Mendung|Badai
            Saat hujan, kita sebaiknya membawa ...|Payung|Kacamata hitam|Kipas|Topi pantai
            Langit gelap tertutup awan tebal disebut ...|Mendung|Cerah|Panas terik|Pelangi
            Indonesia memiliki dua musim, yaitu musim ...|Hujan dan kemarau|Salju dan gugur|Semi dan dingin|Panas dan salju
            Alat untuk mengukur suhu udara adalah ...|Termometer|Anemometer|Penggaris|Timbangan
            Alat untuk mengukur kecepatan angin adalah ...|Anemometer|Termometer|Barometer|Stetoskop
            Lembaga yang memberi informasi cuaca di Indonesia adalah ...|BMKG|PLN|PDAM|Pos Indonesia
            Pelangi biasanya muncul setelah ...|Hujan reda dan matahari bersinar|Malam hari|Badai salju|Gempa bumi
            Saat cuaca sangat panas, kita sebaiknya ...|Banyak minum air putih|Memakai jaket tebal|Bermain di bawah terik matahari lama|Tidak minum
            #makhluk
            Ciri makhluk hidup adalah ...|Bernapas, tumbuh, dan berkembang biak|Diam dan tidak berubah|Terbuat dari plastik|Tidak membutuhkan makanan
            Putri malu menguncup saat disentuh. Ini menunjukkan ciri ...|Peka terhadap rangsang|Berkembang biak|Bernapas|Mengeluarkan zat sisa
            Anak ayam menjadi ayam besar. Ini menunjukkan ciri ...|Tumbuh|Peka rangsang|Bergerak|Bernapas
            Kucing melahirkan anak. Ini menunjukkan ciri ...|Berkembang biak|Tumbuh|Peka rangsang|Bernapas
            Manusia berkeringat dan buang air kecil. Ini menunjukkan ciri ...|Mengeluarkan zat sisa|Tumbuh|Berkembang biak|Peka rangsang
            Tumbuhan membutuhkan ... untuk hidup.|Air, udara, dan cahaya matahari|Plastik dan kaca|Besi dan batu|Listrik dan bensin
            Manakah yang termasuk makhluk hidup?|Pohon mangga|Batu|Meja|Mobil
            Manakah yang termasuk benda mati?|Kursi|Kucing|Bunga mawar|Ikan
            Bunga matahari selalu menghadap ke arah matahari. Ini menunjukkan ciri ...|Peka terhadap rangsang|Bernapas|Berkembang biak|Mengeluarkan zat sisa
            #energi
            Sumber energi terbesar di bumi adalah ...|Matahari|Bulan|Bintang|Awan
            Energi yang kita dapat dari makanan digunakan untuk ...|Bergerak dan beraktivitas|Membuat hujan|Menyalakan lampu|Menggerakkan mobil
            Contoh sumber energi yang dapat diperbarui adalah ...|Angin|Minyak bumi|Batu bara|Gas alam
            Contoh sumber energi yang tidak dapat diperbarui adalah ...|Minyak bumi|Matahari|Angin|Air
            Pembangkit listrik yang memakai tenaga air disebut ...|PLTA|PLTU|PLTS|PLTB
            Pembangkit listrik tenaga surya memanfaatkan energi ...|Cahaya matahari|Angin|Batu bara|Gelombang laut
            Cara menghemat energi listrik adalah ...|Mematikan lampu yang tidak dipakai|Menyalakan TV tanpa ditonton|Membuka kulkas terlalu lama|Mengisi daya HP semalaman
            #gaya
            Menendang bola termasuk gaya ...|Dorong|Tarik|Gesek|Magnet
            Membuka laci meja termasuk gaya ...|Tarik|Dorong|Gesek|Magnet
            Mendorong gerobak termasuk gaya ...|Dorong|Tarik|Pegas|Magnet
            Menimba air dari sumur termasuk gaya ...|Tarik|Dorong|Gesek|Magnet
            Buah mangga jatuh ke bawah karena gaya ...|Gravitasi|Magnet|Pegas|Dorong
            Rem sepeda dapat menghentikan sepeda karena adanya gaya ...|Gesek|Magnet|Pegas|Listrik
            Plastisin yang ditekan berubah bentuk. Ini menunjukkan gaya dapat ...|Mengubah bentuk benda|Membuat benda menghilang|Mengubah warna benda|Membuat benda bersuara
            Bola yang ditendang dapat bergerak. Ini menunjukkan gaya dapat ...|Membuat benda diam menjadi bergerak|Mengubah warna benda|Membuat benda mencair|Membuat benda bersinar
            Ketapel dan busur panah memanfaatkan gaya ...|Pegas|Magnet|Gravitasi|Listrik
            #tumbuhan
            Zat hijau daun disebut ...|Klorofil|Oksigen|Nektar|Spora
            Proses tumbuhan membuat makanan sendiri disebut ...|Fotosintesis|Respirasi|Evaporasi|Metamorfosis
            Fotosintesis membutuhkan ...|Cahaya matahari, air, dan karbon dioksida|Garam dan gula|Pasir dan batu|Susu dan madu
            Fotosintesis menghasilkan ... dan zat gula.|Oksigen|Karbon dioksida|Asap|Nitrogen
            Tumbuhan padi dan jagung memiliki akar ...|Serabut|Tunggang|Gantung|Napas
            Tumbuhan mangga dan rambutan memiliki akar ...|Tunggang|Serabut|Gantung|Udara
            Tumbuhan hijau disebut produsen karena ...|Dapat membuat makanan sendiri|Memakan hewan|Tidak membutuhkan air|Hidup di air
            #rantai
            Dalam rantai makanan, tumbuhan hijau berperan sebagai ...|Produsen|Konsumen|Pengurai|Predator
            Hewan yang memakan tumbuhan dalam rantai makanan disebut konsumen ...|Tingkat pertama|Tingkat terakhir|Pengurai|Produsen
            Jamur dan bakteri yang menguraikan makhluk mati disebut ...|Pengurai|Produsen|Konsumen|Herbivora
            Rumput → belalang → katak → ular. Yang memakan belalang adalah ...|Katak|Rumput|Ular|Elang
            Rumput → belalang → katak → ular. Produsennya adalah ...|Rumput|Belalang|Katak|Ular
            Padi → tikus → ular → elang. Hewan pemangsa terakhir adalah ...|Elang|Tikus|Ular|Padi
            Hewan pemakan tumbuhan disebut ...|Herbivora|Karnivora|Omnivora|Insektivora
            Hewan pemakan daging disebut ...|Karnivora|Herbivora|Omnivora|Produsen
            Hewan pemakan tumbuhan dan daging disebut ...|Omnivora|Herbivora|Karnivora|Produsen
            #bunyi
            Bunyi terjadi karena benda yang ...|Bergetar|Diam|Berwarna|Dingin
            Bunyi dapat merambat melalui ...|Benda padat, cair, dan gas|Ruang hampa saja|Cahaya saja|Tidak dapat merambat
            Bunyi tidak dapat merambat di ...|Ruang hampa udara|Air|Udara|Kayu
            Pantulan bunyi yang terdengar setelah bunyi asli disebut ...|Gema|Gaung|Getaran|Nada
            Cahaya merambat dengan arah ...|Lurus|Melingkar|Zig-zag|Berputar
            Bayangan terbentuk karena cahaya ...|Terhalang benda gelap|Menembus kaca|Dipantulkan cermin|Menjadi pelangi
            Pensil di dalam gelas berisi air tampak patah karena cahaya ...|Dibiaskan|Dipantulkan|Diserap|Merambat lurus
            Cermin dapat ... cahaya.|Memantulkan|Membiaskan|Menyerap seluruhnya|Menghilangkan
            Benda yang dapat ditembus cahaya adalah ...|Kaca bening|Kayu|Batu|Tembok
            Pelangi terbentuk karena cahaya matahari ...|Diuraikan oleh titik air hujan|Ditutup awan|Dipantulkan tanah|Diserap pohon
            #air
            Proses air laut berubah menjadi uap karena panas matahari disebut ...|Penguapan (evaporasi)|Pengembunan (kondensasi)|Hujan (presipitasi)|Pembekuan
            Uap air yang mendingin di langit membentuk ...|Awan|Pelangi|Petir|Angin
            Titik-titik air yang jatuh dari awan disebut ...|Hujan|Embun|Kabut|Salju
            Urutan siklus air yang benar adalah ...|Penguapan → pengembunan → hujan|Hujan → penguapan → awan hilang|Pengembunan → hujan → penguapan tanpa matahari|Awan → laut → angin
            Penyebab utama terjadinya penguapan air laut adalah ...|Panas matahari|Cahaya bulan|Angin malam|Suara ombak
            Cara menjaga ketersediaan air adalah ...|Menanam pohon dan menghemat air|Menebang hutan|Membuang sampah ke sungai|Membiarkan keran menyala
            #organ
            Organ yang memompa darah ke seluruh tubuh adalah ...|Jantung|Paru-paru|Lambung|Ginjal
            Organ yang menyaring darah dan menghasilkan urine adalah ...|Ginjal|Jantung|Paru-paru|Usus
            Organ untuk berpikir dan mengatur tubuh adalah ...|Otak|Lambung|Ginjal|Hati
            Sel darah merah berfungsi mengangkut ...|Oksigen|Kuman|Makanan pedas|Air liur
            Sel darah putih berfungsi ...|Melawan kuman penyakit|Mengangkut oksigen|Mencerna makanan|Membekukan es
            Keping darah berfungsi ...|Membantu membekukan darah saat luka|Mengangkut oksigen|Melawan kuman|Mencerna makanan
            Pembuluh darah yang membawa darah dari jantung disebut ...|Arteri (nadi)|Vena (balik)|Kapiler usus|Trakea
            Pembuluh darah yang membawa darah kembali ke jantung disebut ...|Vena (balik)|Arteri (nadi)|Kerongkongan|Bronkus
            Saat bernapas, kita menghirup ... dan mengeluarkan karbon dioksida.|Oksigen|Asap|Nitrogen saja|Uap air saja
            Pertukaran oksigen dan karbon dioksida terjadi di ...|Paru-paru (alveolus)|Lambung|Hidung|Mulut
            Ikan bernapas menggunakan ...|Insang|Paru-paru|Trakea|Kulit
            Serangga seperti belalang bernapas menggunakan ...|Trakea|Insang|Paru-paru|Kulit saja
            Cacing tanah bernapas melalui ...|Kulit|Insang|Paru-paru|Trakea
            Rangka tubuh berfungsi ...|Menegakkan tubuh dan melindungi organ|Mencerna makanan|Memompa darah|Menyaring darah
            Agar paru-paru sehat, kita harus ...|Menjauhi asap rokok dan berolahraga|Sering menghirup asap|Tidak bergerak sama sekali|Tidur di dekat asap
            Gigi seri berfungsi untuk ...|Memotong makanan|Menghaluskan makanan|Merobek daging|Menelan makanan
            Gigi geraham berfungsi untuk ...|Mengunyah dan menghaluskan makanan|Memotong makanan|Merobek makanan|Menelan
            #kalor
            Perpindahan panas melalui benda padat, seperti sendok di teh panas, disebut ...|Konduksi|Konveksi|Radiasi|Evaporasi
            Perpindahan panas bersama aliran zat, seperti air mendidih, disebut ...|Konveksi|Konduksi|Radiasi|Kondensasi
            Panas matahari sampai ke bumi melalui ...|Radiasi|Konduksi|Konveksi|Kabel
            Merasa hangat di dekat api unggun adalah contoh ...|Radiasi|Konduksi|Konveksi|Sublimasi
            Pegangan panci dibuat dari plastik atau kayu karena bahan itu ...|Isolator (sulit menghantarkan panas)|Konduktor yang baik|Mudah meleleh|Sangat berat
            Alat untuk mengukur suhu badan adalah ...|Termometer|Barometer|Anemometer|Neraca
            Pakaian berwarna gelap lebih cepat terasa panas di bawah matahari karena ...|Lebih banyak menyerap panas|Lebih banyak memantulkan panas|Lebih tebal|Lebih ringan
            #tatasurya
            Pusat tata surya kita adalah ...|Matahari|Bumi|Bulan|Jupiter
            Matahari termasuk ...|Bintang|Planet|Satelit|Komet
            Bulan adalah satelit alami dari ...|Bumi|Mars|Matahari|Venus
            Planet terbesar dalam tata surya adalah ...|Jupiter|Bumi|Merkurius|Mars
            Planet terkecil dan terdekat dengan matahari adalah ...|Merkurius|Venus|Bumi|Neptunus
            Planet yang dijuluki planet merah adalah ...|Mars|Venus|Jupiter|Saturnus
            Planet yang terkenal dengan cincinnya yang indah adalah ...|Saturnus|Bumi|Mars|Merkurius
            Planet terpanas dalam tata surya adalah ...|Venus|Merkurius|Mars|Bumi
            Satu-satunya planet yang dihuni makhluk hidup adalah ...|Bumi|Mars|Venus|Jupiter
            Planet terjauh dari matahari adalah ...|Neptunus|Uranus|Saturnus|Mars
            Jumlah planet dalam tata surya adalah ...|8|7|9|10
            Bumi berada di urutan ke ... dari matahari.|3|1|4|5
            #bumi
            Perputaran bumi pada porosnya disebut ...|Rotasi|Revolusi|Gerhana|Gravitasi
            Bumi mengelilingi matahari disebut ...|Revolusi|Rotasi|Fotosintesis|Evaporasi
            Rotasi bumi menyebabkan terjadinya ...|Siang dan malam|Pergantian tahun|Gerhana|Pelangi
            Satu kali rotasi bumi memerlukan waktu sekitar ...|24 jam|12 jam|7 hari|30 hari
            Satu kali revolusi bumi memerlukan waktu sekitar ...|365 hari (1 tahun)|24 jam|30 hari|7 hari
            Bulan mengelilingi bumi dalam waktu sekitar ...|29,5 hari (1 bulan)|24 jam|1 tahun|7 hari
            Gerhana matahari terjadi saat ... berada di antara matahari dan bumi.|Bulan|Mars|Venus|Awan
            Gerhana bulan terjadi saat ... berada di antara matahari dan bulan.|Bumi|Mars|Bintang|Komet
            Lapisan bumi yang paling luar dan kita tinggali adalah ...|Kerak bumi|Inti bumi|Mantel bumi|Inti dalam
            Bulan bisa tampak bercahaya karena ...|Memantulkan cahaya matahari|Menghasilkan cahaya sendiri|Terbakar|Diterangi lampu
            #listrik
            Sumber listrik yang dipakai pada senter adalah ...|Baterai|Panel surya|Generator besar|Angin
            Alat untuk menyambung dan memutus arus listrik adalah ...|Sakelar|Kabel|Bola lampu|Baterai
            Benda yang dapat menghantarkan listrik disebut ...|Konduktor|Isolator|Magnet|Kutub
            Kabel listrik dibungkus plastik karena plastik adalah ...|Isolator|Konduktor|Magnet|Logam
            Pada rangkaian seri, jika satu lampu putus maka lampu lain ...|Ikut padam|Tetap menyala|Makin terang|Berubah warna
            Pada rangkaian paralel, jika satu lampu putus maka lampu lain ...|Tetap menyala|Ikut padam|Meledak|Berbunyi
            Rangkaian listrik di rumah biasanya memakai rangkaian ...|Paralel|Seri|Terbuka|Tertutup tunggal
            Sikap aman terhadap listrik adalah ...|Tidak memegang stopkontak dengan tangan basah|Bermain layang-layang dekat kabel listrik|Mencolokkan paku ke stopkontak|Memanjat tiang listrik
            Magnet memiliki dua kutub, yaitu ...|Utara dan selatan|Timur dan barat|Atas dan bawah|Kanan dan kiri
            Dua kutub magnet yang sejenis jika didekatkan akan ...|Tolak-menolak|Tarik-menarik|Menempel kuat|Meleleh
            Dua kutub magnet yang berbeda jika didekatkan akan ...|Tarik-menarik|Tolak-menolak|Berbunyi|Berputar
            Alat penunjuk arah yang memakai magnet adalah ...|Kompas|Termometer|Jam|Penggaris
            Magnet yang dibuat dengan mengalirkan arus listrik disebut ...|Elektromagnet|Magnet batang|Magnet alam|Magnet U
            #biak
            Hewan yang berkembang biak dengan bertelur disebut ...|Ovipar|Vivipar|Ovovivipar|Herbivora
            Hewan yang berkembang biak dengan melahirkan disebut ...|Vivipar|Ovipar|Ovovivipar|Karnivora
            Hewan yang bertelur dan melahirkan, seperti kadal, disebut ...|Ovovivipar|Ovipar|Vivipar|Omnivora
            Perkembangbiakan tumbuhan dengan biji disebut ...|Generatif|Vegetatif alami|Vegetatif buatan|Spora
            Mencangkok dan menyetek termasuk perkembangbiakan ...|Vegetatif buatan|Generatif|Vegetatif alami|Ovipar
            Penyerbukan bunga sering dibantu oleh ...|Lebah dan kupu-kupu|Ikan|Cacing|Ular
            Kita harus melestarikan hewan langka seperti komodo agar ...|Tidak punah|Cepat besar|Bisa dijual|Tidak lucu
            """
        )
    }

    fun factsOf(vararg topics: String): List<List<String>> = topics.flatMap { facts[it].orEmpty() }
}
