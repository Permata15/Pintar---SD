package com.example.domain

/** Kata benda/kata Jerman: kata (dengan artikel bila kata benda), emoji, arti, kategori. */
data class GermanWord(val word: String, val emoji: String, val meaning: String, val category: String) {
    /** Kata tanpa artikel (der/die/das). */
    val bare: String get() = word.removePrefix("der ").removePrefix("die ").removePrefix("das ")
    val article: String? get() = listOf("der", "die", "das").firstOrNull { word.startsWith("$it ") }
}

private fun rowsOf(raw: String): List<List<String>> =
    raw.trim().lines().map { it.trim() }.filter { it.isNotEmpty() }.map { l -> l.split("|").map { it.trim() } }

object GermanBank {

    val words: List<GermanWord> by lazy {
        rowsOf(
            """
            rot|🔴|merah|color
            blau|🔵|biru|color
            grün|🟢|hijau|color
            gelb|🟡|kuning|color
            orange|🟠|oranye|color
            lila|🟣|ungu|color
            schwarz|⚫|hitam|color
            weiß|⚪|putih|color
            braun|🟤|cokelat|color
            der Hund|🐶|anjing|animal
            die Katze|🐱|kucing|animal
            der Vogel|🐦|burung|animal
            der Fisch|🐟|ikan|animal
            die Kuh|🐄|sapi|animal
            das Pferd|🐴|kuda|animal
            das Huhn|🐔|ayam|animal
            die Ente|🦆|bebek|animal
            der Hase|🐰|kelinci|animal
            der Löwe|🦁|singa|animal
            der Tiger|🐯|harimau|animal
            der Elefant|🐘|gajah|animal
            der Affe|🐒|monyet|animal
            die Schlange|🐍|ular|animal
            der Frosch|🐸|katak|animal
            die Biene|🐝|lebah|animal
            die Maus|🐭|tikus|animal
            das Schaf|🐑|domba|animal
            der Bär|🐻|beruang|animal
            der Apfel|🍎|apel|food
            die Banane|🍌|pisang|food
            die Traube|🍇|anggur|food
            die Erdbeere|🍓|stroberi|food
            die Orange|🍊|jeruk|food
            die Ananas|🍍|nanas|food
            die Wassermelone|🍉|semangka|food
            das Brot|🍞|roti|food
            der Reis|🍚|nasi|food
            die Milch|🥛|susu|food
            das Ei|🥚|telur|food
            der Kuchen|🍰|kue|food
            die Karotte|🥕|wortel|food
            der Käse|🧀|keju|food
            die Tomate|🍅|tomat|food
            das Auge|👁️|mata|body
            das Ohr|👂|telinga|body
            die Nase|👃|hidung|body
            der Mund|👄|mulut|body
            die Hand|✋|tangan|body
            der Fuß|🦶|kaki|body
            der Zahn|🦷|gigi|body
            der Vater|👨|ayah|family
            die Mutter|👩|ibu|family
            das Baby|👶|bayi|family
            der Opa|👴|kakek|family
            die Oma|👵|nenek|family
            der Junge|👦|anak laki-laki|family
            das Mädchen|👧|anak perempuan|family
            das Buch|📘|buku|thing
            der Stift|✏️|pensil|thing
            die Schultasche|🎒|tas sekolah|thing
            der Stuhl|🪑|kursi|thing
            die Schere|✂️|gunting|thing
            die Uhr|⏰|jam|thing
            die Tür|🚪|pintu|thing
            der Ball|⚽|bola|thing
            das Auto|🚗|mobil|thing
            der Bus|🚌|bus|thing
            das Fahrrad|🚲|sepeda|thing
            das Haus|🏠|rumah|thing
            das Flugzeug|✈️|pesawat|thing
            der Zug|🚆|kereta|thing
            der Baum|🌳|pohon|nature
            die Blume|🌸|bunga|nature
            die Sonne|☀️|matahari|nature
            der Mond|🌙|bulan|nature
            der Stern|⭐|bintang|nature
            die Hose|👖|celana|clothes
            das T-Shirt|👕|kaus|clothes
            die Mütze|🧢|topi|clothes
            der Schuh|👟|sepatu|clothes
            das Kleid|👗|gaun|clothes
            die Socke|🧦|kaus kaki|clothes
            die Jacke|🧥|jaket|clothes
            essen|🍽️|makan|verb
            trinken|🥤|minum|verb
            schlafen|😴|tidur|verb
            laufen|🏃|berlari|verb
            schwimmen|🏊|berenang|verb
            lesen|📖|membaca|verb
            schreiben|✍️|menulis|verb
            singen|🎤|bernyanyi|verb
            tanzen|💃|menari|verb
            malen|🎨|melukis|verb
            """
        ).map { GermanWord(it[0], it[1], it[2], it[3]) }
    }

    val numbers = listOf(
        "null", "eins", "zwei", "drei", "vier", "fünf", "sechs", "sieben", "acht", "neun", "zehn",
        "elf", "zwölf", "dreizehn", "vierzehn", "fünfzehn", "sechzehn", "siebzehn", "achtzehn", "neunzehn", "zwanzig"
    )

    val days = listOf("Montag", "Dienstag", "Mittwoch", "Donnerstag", "Freitag", "Samstag", "Sonntag")
    val months = listOf(
        "Januar", "Februar", "März", "April", "Mai", "Juni",
        "Juli", "August", "September", "Oktober", "November", "Dezember"
    )

    /** Sapaan: situasi | jawaban */
    val greetings: List<List<String>> by lazy {
        rowsOf(
            """
            Bertemu teman, kita menyapa ...|Hallo!
            Bertemu guru di pagi hari, kita berkata ...|Guten Morgen!
            Bertemu orang di siang hari, kita berkata ...|Guten Tag!
            Bertemu orang di sore/malam hari, kita berkata ...|Guten Abend!
            Sebelum tidur, kita berkata ...|Gute Nacht!
            Diberi hadiah, kita berkata ...|Danke!
            Berbuat salah, kita berkata ...|Entschuldigung!
            Berpisah dengan teman, kita berkata ...|Tschüss!
            Menanyakan kabar teman, kita berkata ...|Wie geht's?
            Menjawab kabar baik, kita berkata ...|Mir geht's gut!
            Menyebut nama sendiri: "Namaku Rina" adalah ...|Ich heiße Rina.
            """
        )
    }
    val allGreetings = listOf(
        "Hallo!", "Guten Morgen!", "Guten Tag!", "Guten Abend!", "Gute Nacht!", "Danke!",
        "Entschuldigung!", "Tschüss!", "Wie geht's?", "Mir geht's gut!", "Ich heiße Rina."
    )

    val opposites = listOf(
        "groß" to "klein", "heiß" to "kalt", "schnell" to "langsam", "lang" to "kurz",
        "alt" to "jung", "glücklich" to "traurig", "hell" to "dunkel", "laut" to "leise", "dick" to "dünn"
    )
    val adjectiveMeaning = mapOf(
        "groß" to "besar", "klein" to "kecil", "heiß" to "panas", "kalt" to "dingin", "schnell" to "cepat",
        "langsam" to "lambat", "lang" to "panjang", "kurz" to "pendek", "alt" to "tua", "jung" to "muda",
        "glücklich" to "senang", "traurig" to "sedih", "hell" to "terang", "dunkel" to "gelap",
        "laut" to "keras (suara)", "leise" to "pelan (suara)", "dick" to "tebal/gemuk", "dünn" to "tipis/kurus"
    )

    /** Kalimat rumpang: kalimat | jawaban | p1 | p2 | p3 */
    val cloze: List<List<String>> by lazy {
        rowsOf(
            """
            Ich ___ Milch. (Aku minum susu)|trinke|schwimme|schreibe|tanze
            Der Fisch kann ___.|schwimmen|lesen|schreiben|singen
            Der Vogel kann ___.|fliegen|schwimmen|lesen|schreiben
            Ich ___ ein Buch. (Aku membaca buku)|lese|trinke|schwimme|tanze
            Ich ___ Brot. (Aku makan roti)|esse|lese|schwimme|singe
            Das ist meine ___. Sie heißt Ani.|Mutter|Vater|Opa|Junge
            Das ist mein ___. Er heißt Budi.|Vater|Mutter|Oma|Katze
            Die Banane ist ___.|gelb|blau|lila|schwarz
            Das Gras ist ___.|grün|rot|lila|weiß
            Der Himmel ist ___.|blau|braun|schwarz|orange
            Die Milch ist ___.|weiß|grün|rot|blau
            Wie ___ du? (Siapa namamu?)|heißt|trinkst|isst|läufst
            Guten ___! (Selamat pagi)|Morgen|Nacht|Danke|Tschüss
            Ich habe zwei ___ zum Sehen.|Augen|Ohren|Hände|Füße
            Der Elefant ist sehr ___.|groß|klein|kurz|dünn
            """
        )
    }

    /** Warna benda: pertanyaan | jawaban */
    val colorFacts: List<List<String>> by lazy {
        rowsOf(
            """
            Welche Farbe hat die Banane? 🍌|gelb
            Welche Farbe hat das Gras? 🌱|grün
            Welche Farbe hat der Himmel? 🌤️|blau
            Welche Farbe hat die Milch? 🥛|weiß
            Welche Farbe hat die Erdbeere? 🍓|rot
            Welche Farbe hat die Karotte? 🥕|orange
            Welche Farbe hat die Schokolade? 🍫|braun
            Welche Farbe hat die Aubergine? 🍆|lila
            Welche Farbe hat die Tomate? 🍅|rot
            """
        )
    }
}

object IslamBank {

    /** Kalimat thayyibah: arab | latin | arti | kapan diucapkan */
    val thayyibah: List<List<String>> by lazy {
        rowsOf(
            """
            بِسْمِ اللّٰهِ|Bismillāh|Dengan nama Allah|Saat memulai sesuatu, misalnya sebelum makan
            اَلْحَمْدُ لِلّٰهِ|Alḥamdulillāh|Segala puji bagi Allah|Saat mendapat nikmat atau selesai makan
            سُبْحَانَ اللّٰهِ|Subḥānallāh|Maha Suci Allah|Saat kagum melihat ciptaan Allah
            اَللّٰهُ أَكْبَرُ|Allāhu akbar|Allah Maha Besar|Saat takbir dan memuji kebesaran Allah
            أَسْتَغْفِرُ اللّٰهَ|Astaghfirullāh|Aku memohon ampun kepada Allah|Saat berbuat salah
            لَا إِلٰهَ إِلَّا اللّٰهُ|Lā ilāha illallāh|Tiada Tuhan selain Allah|Kalimat tauhid
            مَا شَاءَ اللّٰهُ|Māsyā Allāh|Atas kehendak Allah|Saat melihat hal yang baik pada orang lain
            إِنْ شَاءَ اللّٰهُ|Insyā Allāh|Jika Allah menghendaki|Saat berjanji akan melakukan sesuatu
            """
        )
    }

    /** Situasi kalimat thayyibah: situasi | jawaban | p1 | p2 | p3 */
    val thayyibahSituations: List<List<String>> by lazy {
        rowsOf(
            """
            Sebelum makan, kita membaca ...|Bismillāh|Astaghfirullāh|Innā lillāhi|Allāhu akbar
            Setelah selesai makan, kita mengucapkan ...|Alḥamdulillāh|Astaghfirullāh|Insyā Allāh|Innā lillāhi
            Saat bersin, kita mengucapkan ...|Alḥamdulillāh|Bismillāh|Innā lillāhi|Allāhu akbar
            Mendengar teman bersin dan berkata Alhamdulillah, kita menjawab ...|Yarḥamukallāh|Bismillāh|Astaghfirullāh|Insyā Allāh
            Saat berbuat salah, kita mengucapkan ...|Astaghfirullāh|Alḥamdulillāh|Māsyā Allāh|Insyā Allāh
            Saat berjanji akan datang besok, kita mengucapkan ...|Insyā Allāh|Innā lillāhi|Astaghfirullāh|Yarḥamukallāh
            Mendengar kabar ada orang meninggal dunia, kita mengucapkan ...|Innā lillāhi wa innā ilaihi rāji'ūn|Alḥamdulillāh|Māsyā Allāh|Insyā Allāh
            Melihat pelangi yang indah ciptaan Allah, kita mengucapkan ...|Subḥānallāh|Astaghfirullāh|Innā lillāhi|Yarḥamukallāh
            Bertemu teman muslim, kita mengucapkan salam ...|Assalāmu'alaikum|Alḥamdulillāh|Astaghfirullāh|Insyā Allāh
            Ada yang mengucapkan Assalamu'alaikum, kita menjawab ...|Wa'alaikumussalām|Bismillāh|Allāhu akbar|Astaghfirullāh
            Sebelum belajar, kita membaca ...|Bismillāh|Innā lillāhi|Astaghfirullāh|Yarḥamukallāh
            """
        )
    }

    val rukunIslam = listOf(
        "Membaca dua kalimat syahadat", "Mendirikan shalat", "Membayar zakat",
        "Berpuasa di bulan Ramadan", "Pergi haji bagi yang mampu"
    )
    val rukunIman = listOf(
        "Iman kepada Allah", "Iman kepada malaikat-malaikat Allah", "Iman kepada kitab-kitab Allah",
        "Iman kepada rasul-rasul Allah", "Iman kepada hari akhir", "Iman kepada qada dan qadar"
    )

    /** Doa: nama doa | bacaan latin | arti */
    val doa: List<List<String>> by lazy {
        rowsOf(
            """
            Doa sebelum makan|Allāhumma bārik lanā fīmā razaqtanā wa qinā 'adzāban nār|Ya Allah, berkahilah rezeki yang Engkau berikan kepada kami dan peliharalah kami dari siksa api neraka
            Doa sesudah makan|Alḥamdulillāhilladzī ath'amanā wa saqānā wa ja'alanā muslimīn|Segala puji bagi Allah yang telah memberi kami makan dan minum serta menjadikan kami orang muslim
            Doa sebelum tidur|Bismikallāhumma aḥyā wa bismika amūt|Dengan nama-Mu ya Allah aku hidup dan dengan nama-Mu aku mati
            Doa bangun tidur|Alḥamdulillāhilladzī aḥyānā ba'da mā amātanā wa ilaihin nusyūr|Segala puji bagi Allah yang menghidupkan kami setelah menidurkan kami, dan kepada-Nya kami kembali
            Doa masuk kamar mandi|Allāhumma innī a'ūdzu bika minal khubutsi wal khabā'its|Ya Allah, aku berlindung kepada-Mu dari setan laki-laki dan setan perempuan
            Doa keluar kamar mandi|Ghufrānaka|Aku memohon ampunan-Mu
            Doa sebelum belajar|Rabbi zidnī 'ilmā warzuqnī fahmā|Ya Allah, tambahkanlah ilmuku dan berilah aku pemahaman
            Doa naik kendaraan|Subḥānalladzī sakhkhara lanā hādzā wa mā kunnā lahū muqrinīn|Maha Suci Allah yang telah menundukkan kendaraan ini untuk kami
            Doa untuk kedua orang tua|Rabbighfir lī wa liwālidayya warḥamhumā kamā rabbayānī shaghīrā|Ya Allah, ampunilah aku dan kedua orang tuaku, sayangilah mereka seperti mereka menyayangiku sejak kecil
            Doa keluar rumah|Bismillāhi tawakkaltu 'alallāh, lā ḥaula wa lā quwwata illā billāh|Dengan nama Allah aku bertawakal kepada Allah, tiada daya dan kekuatan kecuali dengan pertolongan Allah
            Doa masuk masjid|Allāhummaftaḥ lī abwāba raḥmatik|Ya Allah, bukakanlah untukku pintu-pintu rahmat-Mu
            Doa kebaikan dunia akhirat|Rabbanā ātinā fid dunyā ḥasanah wa fil ākhirati ḥasanah wa qinā 'adzāban nār|Ya Tuhan kami, berilah kami kebaikan di dunia dan di akhirat, dan lindungilah kami dari siksa neraka
            """
        )
    }

    /** Asmaul Husna: nama | arti */
    val asmaulHusna: List<Pair<String, String>> by lazy {
        rowsOf(
            """
            Ar-Raḥmān|Maha Pengasih
            Ar-Raḥīm|Maha Penyayang
            Al-Malik|Maha Merajai
            Al-Quddūs|Maha Suci
            As-Salām|Maha Memberi Kesejahteraan
            Al-Khāliq|Maha Pencipta
            Al-Ghaffār|Maha Pengampun
            Ar-Razzāq|Maha Pemberi Rezeki
            Al-'Alīm|Maha Mengetahui
            As-Samī'|Maha Mendengar
            Al-Baṣīr|Maha Melihat
            Al-Karīm|Maha Mulia
            Al-Ḥakīm|Maha Bijaksana
            Al-'Azīz|Maha Perkasa
            Al-Wahhāb|Maha Pemberi Karunia
            """
        ).map { it[0] to it[1] }
    }

    /** Malaikat: nama | tugas */
    val malaikat: List<Pair<String, String>> by lazy {
        rowsOf(
            """
            Jibril|Menyampaikan wahyu kepada para nabi dan rasul
            Mikail|Membagikan rezeki dan menurunkan hujan
            Israfil|Meniup sangkakala pada hari kiamat
            Izrail|Mencabut nyawa
            Munkar dan Nakir|Menanyai manusia di alam kubur
            Raqib|Mencatat amal baik
            Atid|Mencatat amal buruk
            Malik|Menjaga pintu neraka
            Ridwan|Menjaga pintu surga
            """
        ).map { it[0] to it[1] }
    }

    /** Kitab: nama kitab | rasul penerima */
    val kitab = listOf("Taurat" to "Nabi Musa a.s.", "Zabur" to "Nabi Daud a.s.", "Injil" to "Nabi Isa a.s.", "Al-Qur'an" to "Nabi Muhammad SAW")

    /** Shalat: nama | rakaat | waktu */
    val shalat: List<List<String>> by lazy {
        rowsOf(
            """
            Subuh|2|Saat fajar sebelum matahari terbit
            Zuhur|4|Saat tengah hari
            Asar|4|Saat sore hari
            Magrib|3|Saat matahari terbenam
            Isya|4|Saat malam hari
            """
        )
    }

    val rukunWudhu = listOf(
        "Niat", "Membasuh muka", "Membasuh kedua tangan sampai siku",
        "Mengusap sebagian kepala", "Membasuh kedua kaki sampai mata kaki", "Tertib (berurutan)"
    )

    /** Fakta: pertanyaan | jawaban | p1 | p2 | p3  (dikelompokkan per topik lewat awalan "#topik") */
    val facts: Map<String, List<List<String>>> by lazy {
        val map = LinkedHashMap<String, MutableList<List<String>>>()
        var topic = "umum"
        """
        #nabi
        Nabi pertama sekaligus manusia pertama adalah ...|Nabi Adam a.s.|Nabi Nuh a.s.|Nabi Musa a.s.|Nabi Isa a.s.
        Nabi dan rasul terakhir adalah ...|Nabi Muhammad SAW|Nabi Isa a.s.|Nabi Ibrahim a.s.|Nabi Adam a.s.
        Nabi yang membuat kapal besar saat banjir adalah ...|Nabi Nuh a.s.|Nabi Yunus a.s.|Nabi Musa a.s.|Nabi Sulaiman a.s.
        Nabi yang pernah berada di dalam perut ikan besar adalah ...|Nabi Yunus a.s.|Nabi Nuh a.s.|Nabi Yusuf a.s.|Nabi Daud a.s.
        Nabi yang tongkatnya bisa membelah lautan adalah ...|Nabi Musa a.s.|Nabi Ibrahim a.s.|Nabi Isa a.s.|Nabi Adam a.s.
        Nabi yang tidak terbakar saat dibakar dalam api adalah ...|Nabi Ibrahim a.s.|Nabi Musa a.s.|Nabi Yunus a.s.|Nabi Nuh a.s.
        Nabi yang bisa memahami bahasa hewan adalah ...|Nabi Sulaiman a.s.|Nabi Ayyub a.s.|Nabi Yusuf a.s.|Nabi Nuh a.s.
        Nabi yang terkenal sangat sabar saat sakit adalah ...|Nabi Ayyub a.s.|Nabi Sulaiman a.s.|Nabi Musa a.s.|Nabi Daud a.s.
        Nabi yang terkenal tampan dan pandai menafsirkan mimpi adalah ...|Nabi Yusuf a.s.|Nabi Yunus a.s.|Nabi Nuh a.s.|Nabi Adam a.s.
        Nabi dan rasul yang wajib kita ketahui ada ...|25|10|5|99
        #muhammad
        Nabi Muhammad SAW lahir di kota ...|Mekah|Madinah|Jakarta|Mesir
        Ayah Nabi Muhammad SAW bernama ...|Abdullah|Abu Thalib|Abdul Muthalib|Abu Bakar
        Ibu Nabi Muhammad SAW bernama ...|Aminah|Khadijah|Halimah|Fatimah
        Kakek Nabi Muhammad SAW bernama ...|Abdul Muthalib|Abdullah|Abu Thalib|Umar
        Paman yang merawat Nabi Muhammad SAW bernama ...|Abu Thalib|Abu Lahab|Abdullah|Ali
        Nabi Muhammad SAW diberi gelar Al-Amin, artinya ...|Orang yang dapat dipercaya|Orang yang kuat|Orang yang kaya|Orang yang pemberani
        Nabi Muhammad SAW lahir pada tahun ...|Tahun Gajah|Tahun Kuda|Tahun Unta|Tahun Singa
        Wahyu pertama diterima Nabi Muhammad SAW di ...|Gua Hira|Gua Tsur|Masjid Nabawi|Bukit Uhud
        Nabi Muhammad SAW hijrah dari Mekah ke kota ...|Madinah|Mesir|Yaman|Syam
        Istri pertama Nabi Muhammad SAW adalah ...|Khadijah|Aisyah|Fatimah|Aminah
        #quran
        Kitab suci umat Islam adalah ...|Al-Qur'an|Taurat|Zabur|Injil
        Al-Qur'an terdiri dari ... surat.|114|30|99|25
        Al-Qur'an terdiri dari ... juz.|30|114|10|25
        Surat pertama dalam Al-Qur'an adalah ...|Al-Fatihah|An-Nas|Al-Ikhlas|Al-Baqarah
        Surat terakhir dalam Al-Qur'an adalah ...|An-Nas|Al-Fatihah|Al-Falaq|Al-Ikhlas
        Al-Qur'an pertama kali diturunkan pada bulan ...|Ramadan|Syawal|Muharram|Rajab
        Malaikat yang menyampaikan Al-Qur'an kepada Nabi Muhammad adalah ...|Jibril|Mikail|Israfil|Ridwan
        Surat Al-Fatihah terdiri dari ... ayat.|7|4|6|5
        Surat Al-Ikhlas terdiri dari ... ayat.|4|7|3|6
        Surat An-Nas terdiri dari ... ayat.|6|4|5|3
        Surat Al-Falaq terdiri dari ... ayat.|5|6|7|3
        Surat Al-Kautsar terdiri dari ... ayat.|3|5|7|6
        "Qul huwallāhu aḥad" adalah awal surat ...|Al-Ikhlas|An-Nas|Al-Falaq|Al-Kautsar
        "Qul a'ūdzu birabbin nās" adalah awal surat ...|An-Nas|Al-Falaq|Al-Ikhlas|Al-Fatihah
        "Qul a'ūdzu birabbil falaq" adalah awal surat ...|Al-Falaq|An-Nas|Al-Ikhlas|Al-'Ashr
        "Innā a'thainākal kautsar" adalah awal surat ...|Al-Kautsar|Al-Ikhlas|An-Nashr|Al-Lahab
        "Wal 'ashr" adalah awal surat ...|Al-'Ashr|Al-Fil|An-Nas|Al-Kautsar
        "Idzā jā'a nashrullāhi wal fatḥ" adalah awal surat ...|An-Nashr|Al-Lahab|Al-Ikhlas|Al-Falaq
        #ibadah
        Arah kiblat umat Islam saat shalat adalah ke ...|Ka'bah di Mekah|Masjid Nabawi|Gunung Uhud|Masjid Istiqlal
        Shalat wajib dalam sehari semalam ada ... waktu.|5|3|4|7
        Jumlah rakaat shalat wajib dalam sehari semalam adalah ...|17|15|20|10
        Panggilan untuk shalat disebut ...|Azan|Iqamah|Doa|Zikir
        Orang yang mengumandangkan azan disebut ...|Muazin|Imam|Makmum|Khatib
        Orang yang memimpin shalat berjamaah disebut ...|Imam|Makmum|Muazin|Marbot
        Gerakan pertama shalat adalah ...|Takbiratul ihram|Salam|Sujud|Rukuk
        Shalat diakhiri dengan ...|Salam|Takbir|Rukuk|Sujud
        Bersuci sebelum shalat dengan air disebut ...|Wudhu|Mandi|Tayamum|Zikir
        Hal yang membatalkan wudhu adalah ...|Buang angin|Minum air|Tersenyum|Membaca buku
        Shalat Jumat dilaksanakan pada hari ...|Jumat|Senin|Minggu|Sabtu
        Rumah ibadah umat Islam adalah ...|Masjid|Gereja|Pura|Vihara
        #puasa
        Puasa wajib dilaksanakan pada bulan ...|Ramadan|Syawal|Dzulhijjah|Muharram
        Makan sebelum fajar saat akan berpuasa disebut ...|Sahur|Berbuka|Takjil|Iftar
        Saat matahari terbenam, orang yang berpuasa boleh ...|Berbuka puasa|Sahur|Tidur siang|Mandi
        Hari raya setelah bulan Ramadan adalah ...|Idul Fitri|Idul Adha|Maulid Nabi|Isra Mikraj
        Idul Fitri jatuh pada tanggal 1 bulan ...|Syawal|Ramadan|Muharram|Rajab
        Hari raya kurban adalah ...|Idul Adha|Idul Fitri|Tahun Baru Islam|Maulid Nabi
        Zakat yang dibayar sebelum shalat Idul Fitri disebut ...|Zakat fitrah|Zakat mal|Sedekah jariyah|Infak
        Ibadah haji dilaksanakan di kota ...|Mekah|Madinah|Jakarta|Kairo
        Masjid tempat makam Nabi Muhammad SAW adalah ...|Masjid Nabawi|Masjidil Haram|Masjid Istiqlal|Masjidil Aqsa
        Ka'bah berada di dalam ...|Masjidil Haram|Masjid Nabawi|Masjid Istiqlal|Masjid Quba
        #akhlak
        Makan dan minum sebaiknya menggunakan tangan ...|Kanan|Kiri|Kedua kaki|Siku
        Saat masuk rumah, kita mengucapkan ...|Salam|Selamat tinggal|Terima kasih|Permisi pergi
        Saat orang tua memanggil, kita sebaiknya ...|Segera menjawab dan datang|Pura-pura tidak dengar|Marah-marah|Terus bermain
        Berkata jujur termasuk akhlak ...|Terpuji|Tercela|Biasa saja|Buruk
        Berbohong termasuk akhlak ...|Tercela|Terpuji|Mulia|Baik
        Sikap kepada teman yang sedang sakit adalah ...|Menjenguk dan mendoakannya|Mengejeknya|Menjauhinya|Membiarkannya
        Saat makan, kita sebaiknya duduk dan ...|Tidak berbicara sambil mengunyah|Berlari-lari|Berteriak|Bermain HP
        Membaca Al-Qur'an sebaiknya dalam keadaan ...|Suci dan sopan|Sambil bermain|Sambil tiduran sembarangan|Sambil berlari
        Berbakti kepada orang tua disebut ...|Birrul walidain|Tayamum|Iqamah|Takbir
        Allah menyukai orang yang ...|Bersih dan rapi|Malas|Suka marah|Suka berbohong
        """.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() }.forEach { line ->
            if (line.startsWith("#")) topic = line.drop(1)
            else map.getOrPut(topic) { mutableListOf() }.add(line.split("|").map { it.trim() })
        }
        map
    }

    fun factsOf(vararg topics: String): List<List<String>> = topics.flatMap { facts[it].orEmpty() }

    val goodAdab = listOf(
        "Membaca doa sebelum makan", "Makan dengan tangan kanan", "Mengucapkan salam saat masuk rumah",
        "Membantu orang tua di rumah", "Shalat tepat waktu", "Menyayangi adik", "Berbagi makanan dengan teman",
        "Mendengarkan nasihat guru", "Membaca Al-Qur'an setiap hari", "Menjaga kebersihan", "Berwudhu sebelum shalat",
        "Mendoakan kedua orang tua", "Meminta maaf jika berbuat salah"
    )
    val badAdab = listOf(
        "Makan sambil berjalan-jalan", "Berbohong kepada ibu", "Membentak orang tua", "Bermain saat azan berkumandang",
        "Mengambil barang tanpa izin", "Membuang sampah sembarangan", "Mengejek teman", "Malas shalat",
        "Berkata kasar", "Makan dengan tangan kiri tanpa alasan"
    )
}
