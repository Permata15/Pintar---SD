package com.example.domain

/**
 * Bank kosakata untuk pembuat soal otomatis dan game.
 * Data ditulis sebagai teks ringkas (dipisah "|") agar tidak membuat method JVM terlalu besar.
 */

data class IndoWord(val word: String, val emoji: String, val syllables: List<String>)

data class EnglishWord(val word: String, val emoji: String, val meaning: String, val category: String)

data class ArabicWord(
    val arabic: String,
    val latin: String,
    val meaning: String,
    val emoji: String,
    val category: String
)

data class HijaiyahLetter(val char: String, val name: String, val sound: String)

object WordBank {

    private fun rows(raw: String): List<List<String>> =
        raw.trim().lines().map { it.trim() }.filter { it.isNotEmpty() }.map { line -> line.split("|").map { it.trim() } }

    // ---------------- BAHASA INDONESIA ----------------
    val indoWords: List<IndoWord> by lazy {
        rows(
            """
            buku|📘|bu-ku
            bola|⚽|bo-la
            sapi|🐄|sa-pi
            kuda|🐴|ku-da
            mata|👁️|ma-ta
            roti|🍞|ro-ti
            topi|🧢|to-pi
            kursi|🪑|kur-si
            kucing|🐱|ku-cing
            ikan|🐟|i-kan
            ayam|🐔|a-yam
            bebek|🦆|be-bek
            gajah|🐘|ga-jah
            rumah|🏠|ru-mah
            pisang|🍌|pi-sang
            apel|🍎|a-pel
            jeruk|🍊|je-ruk
            nanas|🍍|na-nas
            semangka|🍉|se-mang-ka
            bunga|🌸|bu-nga
            pohon|🌳|po-hon
            bulan|🌙|bu-lan
            bintang|⭐|bin-tang
            matahari|☀️|ma-ta-ha-ri
            mobil|🚗|mo-bil
            sepeda|🚲|se-pe-da
            kapal|🚢|ka-pal
            pesawat|✈️|pe-sa-wat
            kereta|🚆|ke-re-ta
            payung|☂️|pa-yung
            sepatu|👟|se-pa-tu
            baju|👕|ba-ju
            tas|🎒|tas
            pensil|✏️|pen-sil
            gunting|✂️|gun-ting
            jam|⏰|jam
            kunci|🔑|kun-ci
            lampu|💡|lam-pu
            telur|🥚|te-lur
            susu|🥛|su-su
            nasi|🍚|na-si
            kue|🍰|ku-e
            madu|🍯|ma-du
            tomat|🍅|to-mat
            wortel|🥕|wor-tel
            jagung|🌽|ja-gung
            anggur|🍇|ang-gur
            kelinci|🐰|ke-lin-ci
            monyet|🐒|mo-nyet
            singa|🦁|si-nga
            harimau|🐯|ha-ri-mau
            ular|🐍|u-lar
            semut|🐜|se-mut
            lebah|🐝|le-bah
            kodok|🐸|ko-dok
            tangan|✋|ta-ngan
            kaki|🦶|ka-ki
            hidung|👃|hi-dung
            telinga|👂|te-li-nga
            gigi|🦷|gi-gi
            awan|☁️|a-wan
            hujan|🌧️|hu-jan
            api|🔥|a-pi
            gitar|🎸|gi-tar
            balon|🎈|ba-lon
            kado|🎁|ka-do
            sendok|🥄|sen-dok
            pintu|🚪|pin-tu
            kasur|🛏️|ka-sur
            domba|🐑|dom-ba
            kambing|🐐|kam-bing
            jamur|🍄|ja-mur
            daun|🍃|da-un
            """
        ).map { IndoWord(it[0], it[1], it[2].split("-")) }
    }

    /** Pasangan lawan kata. */
    val antonyms: List<Pair<String, String>> by lazy {
        rows(
            """
            besar|kecil
            panjang|pendek
            tinggi|rendah
            panas|dingin
            siang|malam
            atas|bawah
            buka|tutup
            maju|mundur
            cepat|lambat
            gemuk|kurus
            senang|sedih
            kotor|bersih
            terang|gelap
            kanan|kiri
            datang|pergi
            masuk|keluar
            naik|turun
            tua|muda
            berat|ringan
            basah|kering
            jauh|dekat
            ramai|sepi
            keras|lunak
            """
        ).map { it[0] to it[1] }
    }

    /** Pasangan persamaan kata. */
    val synonyms: List<Pair<String, String>> by lazy {
        rows(
            """
            pintar|pandai
            senang|gembira
            ibu|bunda
            ayah|bapak
            cepat|lekas
            bohong|dusta
            cantik|elok
            melihat|memandang
            """
        ).map { it[0] to it[1] }
    }

    /** Kalimat rumpang: kalimat dengan ___ | jawaban | pengecoh1 | pengecoh2 | pengecoh3 */
    val clozeSentences: List<List<String>> by lazy {
        rows(
            """
            Ibu ___ sayur di dapur.|memasak|terbang|berenang|tidur
            Adik ___ susu setiap pagi.|minum|menyapu|menulis|berlari
            Kakak ___ buku cerita di perpustakaan.|membaca|memasak|berenang|terbang
            Burung ___ di langit.|terbang|berenang|membaca|menyapu
            Ikan ___ di dalam air.|berenang|terbang|menulis|memasak
            Kami ___ bola di lapangan.|bermain|tidur|minum|memasak
            Nenek ___ tanaman di kebun.|menyiram|terbang|membaca|minum
            Aku ___ gigi sebelum tidur.|menggosok|menanam|menyiram|terbang
            Pak tani ___ padi di sawah.|menanam|berenang|minum|terbang
            Bu guru ___ di depan kelas.|mengajar|berenang|terbang|tidur
            Aku ___ tangan sebelum makan.|mencuci|menanam|terbang|menendang
            Adik ___ di kamar karena mengantuk.|tidur|berenang|memasak|terbang
            Kuda ___ dengan cepat.|berlari|membaca|menulis|memasak
            Kakak ___ lantai dengan sapu.|menyapu|minum|terbang|berenang
            Aku ___ surat untuk nenek.|menulis|berenang|terbang|minum
            Kucing ___ ikan goreng.|makan|terbang|menulis|menyapu
            Adik ___ bola dengan kaki.|menendang|minum|membaca|menyiram
            Ayah ___ mobil di garasi.|mencuci|terbang|berenang|tidur
            Kami ___ lagu Indonesia Raya.|menyanyikan|memakan|menyapu|menanam
            Dokter ___ pasien yang sakit.|memeriksa|menanam|terbang|berenang
            """
        )
    }

    /** Kata tanya: kalimat | jawaban | petunjuk jawaban */
    val questionWords: List<List<String>> by lazy {
        rows(
            """
            ___ namamu? Namaku Rina.|Siapa
            ___ kamu tinggal? Aku tinggal di Bandung.|Di mana
            ___ kamu berangkat sekolah? Jam enam pagi.|Kapan
            ___ kabarmu hari ini? Aku baik-baik saja.|Bagaimana
            ___ harga buku ini? Lima ribu rupiah.|Berapa
            ___ kamu menangis? Karena mainanku rusak.|Mengapa
            ___ yang kamu makan? Aku makan roti.|Apa
            ___ jumlah kakimu? Ada dua.|Berapa
            ___ yang memasak di dapur? Ibu yang memasak.|Siapa
            ___ letak sekolahmu? Di dekat pasar.|Di mana
            ___ warna tasmu? Warnanya biru.|Apa
            ___ ulang tahunmu? Bulan Mei.|Kapan
            """
        )
    }
    val allQuestionWords = listOf("Apa", "Siapa", "Di mana", "Kapan", "Mengapa", "Bagaimana", "Berapa")

    /** Bacaan pendek: cerita | pertanyaan | jawaban | pengecoh1 | pengecoh2 | pengecoh3 */
    val readings: List<List<String>> by lazy {
        rows(
            """
            Dina pergi ke pasar bersama ibu. Mereka membeli apel dan jeruk.|Dina pergi ke pasar bersama siapa?|Ibu|Ayah|Kakak|Nenek
            Dina pergi ke pasar bersama ibu. Mereka membeli apel dan jeruk.|Apa yang dibeli Dina dan ibu?|Apel dan jeruk|Roti dan susu|Ikan dan telur|Baju dan topi
            Budi punya kucing berwarna putih. Namanya Manis.|Siapa nama kucing Budi?|Manis|Belang|Kiki|Bubu
            Budi punya kucing berwarna putih. Namanya Manis.|Apa warna kucing Budi?|Putih|Hitam|Cokelat|Oranye
            Setiap pagi Sari menyiram bunga mawar di taman.|Kapan Sari menyiram bunga?|Setiap pagi|Setiap malam|Hari Minggu saja|Saat hujan
            Setiap pagi Sari menyiram bunga mawar di taman.|Bunga apa yang disiram Sari?|Mawar|Melati|Anggrek|Matahari
            Ayah pergi ke kantor naik sepeda. Ayah memakai helm agar aman.|Ayah pergi ke kantor naik apa?|Sepeda|Mobil|Kereta|Kapal
            Ayah pergi ke kantor naik sepeda. Ayah memakai helm agar aman.|Mengapa ayah memakai helm?|Agar aman|Agar cepat|Agar tampan|Agar tidak lapar
            Hari Minggu, Rudi dan Andi bermain layang-layang di lapangan.|Kapan Rudi dan Andi bermain?|Hari Minggu|Hari Senin|Hari Rabu|Hari Jumat
            Hari Minggu, Rudi dan Andi bermain layang-layang di lapangan.|Di mana mereka bermain?|Di lapangan|Di kelas|Di dapur|Di pasar
            Nenek membuat kue cokelat. Kuenya dibagikan kepada tetangga.|Kue apa yang dibuat nenek?|Kue cokelat|Kue keju|Kue pisang|Kue nanas
            Nenek membuat kue cokelat. Kuenya dibagikan kepada tetangga.|Kepada siapa kue dibagikan?|Tetangga|Guru|Dokter|Penjual
            Lina rajin belajar. Ia mendapat nilai seratus.|Mengapa Lina mendapat nilai seratus?|Karena rajin belajar|Karena malas|Karena tidur|Karena bermain terus
            Di kebun ada tiga ekor ayam dan dua ekor bebek.|Ada berapa ekor ayam di kebun?|Tiga|Dua|Lima|Satu
            Di kebun ada tiga ekor ayam dan dua ekor bebek.|Hewan apa saja yang ada di kebun?|Ayam dan bebek|Sapi dan kuda|Kucing dan anjing|Ikan dan kodok
            Tono sakit perut karena makan permen terlalu banyak.|Mengapa Tono sakit perut?|Makan permen terlalu banyak|Minum air putih|Makan sayur|Tidur siang
            """
        )
    }

    /** Kalimat untuk disusun (kata pertama sudah huruf kapital). */
    val orderSentences: List<String> = listOf(
        "Adik minum susu", "Ibu memasak nasi", "Ayah membaca koran", "Kakak menyapu lantai",
        "Aku pergi ke sekolah", "Kucing makan ikan", "Budi bermain bola", "Nenek menanam bunga",
        "Kami belajar bersama", "Burung terbang tinggi"
    )

    val daysId = listOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu")
    val monthsId = listOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    )

    /** Situasi kata ajaib: situasi | jawaban */
    val magicWords: List<List<String>> by lazy {
        rows(
            """
            Saat diberi hadiah oleh teman, kita mengucapkan ...|Terima kasih
            Saat kita berbuat salah, kita mengucapkan ...|Maaf
            Saat meminta bantuan, kita mengucapkan ...|Tolong
            Saat ingin lewat di depan orang tua, kita mengucapkan ...|Permisi
            Saat bertemu guru di pagi hari, kita mengucapkan ...|Selamat pagi
            Saat akan tidur malam, kita mengucapkan ...|Selamat malam
            Saat teman berulang tahun, kita mengucapkan ...|Selamat ulang tahun
            Saat pulang sekolah berpisah dengan teman, kita mengucapkan ...|Sampai jumpa
            """
        )
    }
    val allMagicWords = listOf(
        "Terima kasih", "Maaf", "Tolong", "Permisi", "Selamat pagi",
        "Selamat malam", "Selamat ulang tahun", "Sampai jumpa"
    )

    // ---------------- BAHASA INGGRIS ----------------
    val englishWords: List<EnglishWord> by lazy {
        rows(
            """
            red|🔴|merah|color
            blue|🔵|biru|color
            green|🟢|hijau|color
            yellow|🟡|kuning|color
            orange|🟠|oranye|color
            purple|🟣|ungu|color
            black|⚫|hitam|color
            white|⚪|putih|color
            brown|🟤|cokelat|color
            cat|🐱|kucing|animal
            dog|🐶|anjing|animal
            bird|🐦|burung|animal
            fish|🐟|ikan|animal
            cow|🐄|sapi|animal
            horse|🐴|kuda|animal
            chicken|🐔|ayam|animal
            duck|🦆|bebek|animal
            rabbit|🐰|kelinci|animal
            lion|🦁|singa|animal
            tiger|🐯|harimau|animal
            elephant|🐘|gajah|animal
            monkey|🐒|monyet|animal
            snake|🐍|ular|animal
            frog|🐸|katak|animal
            bee|🐝|lebah|animal
            ant|🐜|semut|animal
            butterfly|🦋|kupu-kupu|animal
            goat|🐐|kambing|animal
            sheep|🐑|domba|animal
            apple|🍎|apel|food
            banana|🍌|pisang|food
            grape|🍇|anggur|food
            watermelon|🍉|semangka|food
            pineapple|🍍|nanas|food
            strawberry|🍓|stroberi|food
            mango|🥭|mangga|food
            bread|🍞|roti|food
            rice|🍚|nasi|food
            milk|🥛|susu|food
            egg|🥚|telur|food
            cake|🍰|kue|food
            carrot|🥕|wortel|food
            corn|🌽|jagung|food
            eye|👁️|mata|body
            ear|👂|telinga|body
            nose|👃|hidung|body
            mouth|👄|mulut|body
            hand|✋|tangan|body
            foot|🦶|kaki|body
            tooth|🦷|gigi|body
            father|👨|ayah|family
            mother|👩|ibu|family
            baby|👶|bayi|family
            grandfather|👴|kakek|family
            grandmother|👵|nenek|family
            boy|👦|anak laki-laki|family
            girl|👧|anak perempuan|family
            book|📘|buku|thing
            pencil|✏️|pensil|thing
            bag|🎒|tas|thing
            chair|🪑|kursi|thing
            ruler|📏|penggaris|thing
            scissors|✂️|gunting|thing
            clock|⏰|jam|thing
            door|🚪|pintu|thing
            ball|⚽|bola|thing
            car|🚗|mobil|thing
            bus|🚌|bus|thing
            bicycle|🚲|sepeda|thing
            house|🏠|rumah|thing
            tree|🌳|pohon|nature
            flower|🌸|bunga|nature
            sun|☀️|matahari|nature
            moon|🌙|bulan|nature
            star|⭐|bintang|nature
            rain|🌧️|hujan|nature
            eat|🍽️|makan|verb
            drink|🥤|minum|verb
            sleep|😴|tidur|verb
            run|🏃|berlari|verb
            swim|🏊|berenang|verb
            read|📖|membaca|verb
            write|✍️|menulis|verb
            sing|🎤|bernyanyi|verb
            walk|🚶|berjalan|verb
            dance|💃|menari|verb
            """
        ).map { EnglishWord(it[0], it[1], it[2], it[3]) }
    }

    val englishNumbers = listOf(
        "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
        "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen",
        "eighteen", "nineteen", "twenty"
    )

    val englishDays = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

    /** Kata Inggris tanpa gambar: kata | arti */
    val englishTextWords: List<Pair<String, String>> by lazy {
        rows(
            """
            big|besar
            small|kecil
            hot|panas
            cold|dingin
            happy|senang
            sad|sedih
            tall|tinggi
            short|pendek
            fast|cepat
            slow|lambat
            circle|lingkaran
            square|persegi
            triangle|segitiga
            rectangle|persegi panjang
            school|sekolah
            teacher|guru
            friend|teman
            water|air
            """
        ).map { it[0] to it[1] }
    }

    val englishOpposites = listOf(
        "big" to "small", "hot" to "cold", "happy" to "sad", "tall" to "short",
        "fast" to "slow", "up" to "down", "open" to "close", "day" to "night"
    )

    /** Sapaan: situasi | jawaban */
    val englishGreetings: List<List<String>> by lazy {
        rows(
            """
            Bertemu guru di pagi hari, kita berkata ...|Good morning
            Sebelum tidur malam, kita berkata ...|Good night
            Diberi hadiah, kita berkata ...|Thank you
            Berbuat salah, kita berkata ...|Sorry
            Berpisah dengan teman, kita berkata ...|Goodbye
            Bertemu teman, kita menyapa ...|Hello
            Menanyakan kabar teman, kita berkata ...|How are you?
            Menjawab pertanyaan kabar, kita berkata ...|I am fine
            """
        )
    }
    val allEnglishGreetings = listOf(
        "Good morning", "Good night", "Thank you", "Sorry", "Goodbye", "Hello", "How are you?", "I am fine"
    )

    /** Kalimat Inggris rumpang: kalimat | jawaban | p1 | p2 | p3 */
    val englishCloze: List<List<String>> by lazy {
        rows(
            """
            I ___ milk every morning.|drink|swim|write|sleep
            Fish can ___ in the water.|swim|read|sing|write
            Birds can ___ in the sky.|fly|swim|eat|read
            I ___ a book in the library.|read|drink|swim|fly
            I ___ rice for lunch.|eat|swim|fly|sing
            I ___ at night in my bed.|sleep|swim|fly|drink
            I ___ with a pencil.|write|drink|swim|fly
            This is my ___. Her name is Ani.|mother|father|grandfather|boy
            This is my ___. His name is Budi.|father|mother|grandmother|girl
            I have two ___ to see.|eyes|ears|hands|feet
            I have two ___ to hear.|ears|eyes|noses|mouths
            The banana is ___.|yellow|blue|purple|black
            The grass is ___.|green|red|purple|white
            The sky is ___.|blue|brown|black|orange
            Milk is ___.|white|green|red|blue
            """
        )
    }

    /** Warna benda: pertanyaan | jawaban */
    val englishColorFacts: List<List<String>> by lazy {
        rows(
            """
            What color is a banana? 🍌|yellow
            What color is the grass? 🌱|green
            What color is the sky? 🌤️|blue
            What color is milk? 🥛|white
            What color is a strawberry? 🍓|red
            What color is a carrot? 🥕|orange
            What color is chocolate? 🍫|brown
            What color is an eggplant? 🍆|purple
            What color is a tomato? 🍅|red
            """
        )
    }

    // ---------------- BAHASA ARAB ----------------
    val hijaiyah: List<HijaiyahLetter> by lazy {
        rows(
            """
            ا|Alif|a
            ب|Ba|b
            ت|Ta|t
            ث|Tsa|ts
            ج|Jim|j
            ح|Ḥa|ḥ
            خ|Kho|kh
            د|Dal|d
            ذ|Dzal|dz
            ر|Ro|r
            ز|Zai|z
            س|Sin|s
            ش|Syin|sy
            ص|Shod|sh
            ض|Dhod|dh
            ط|Tho|th
            ظ|Zho|zh
            ع|'Ain|'
            غ|Ghoin|gh
            ف|Fa|f
            ق|Qof|q
            ك|Kaf|k
            ل|Lam|l
            م|Mim|m
            ن|Nun|n
            و|Wau|w
            ه|Ha'|h
            ي|Ya|y
            """
        ).map { HijaiyahLetter(it[0], it[1], it[2]) }
    }

    val arabicWords: List<ArabicWord> by lazy {
        rows(
            """
            وَاحِد|wāḥid|satu|1️⃣|number
            اِثْنَان|itsnān|dua|2️⃣|number
            ثَلَاثَة|tsalātsah|tiga|3️⃣|number
            أَرْبَعَة|arba'ah|empat|4️⃣|number
            خَمْسَة|khamsah|lima|5️⃣|number
            سِتَّة|sittah|enam|6️⃣|number
            سَبْعَة|sab'ah|tujuh|7️⃣|number
            ثَمَانِيَة|tsamāniyah|delapan|8️⃣|number
            تِسْعَة|tis'ah|sembilan|9️⃣|number
            عَشَرَة|'asyarah|sepuluh|🔟|number
            أَب|ab|ayah|👨|family
            أُمّ|umm|ibu|👩|family
            أَخ|akh|saudara laki-laki|👦|family
            أُخْت|ukht|saudara perempuan|👧|family
            جَدّ|jadd|kakek|👴|family
            جَدَّة|jaddah|nenek|👵|family
            رَأْس|ra's|kepala|🙂|body
            عَيْن|'ain|mata|👁️|body
            أُذُن|udzun|telinga|👂|body
            أَنْف|anf|hidung|👃|body
            فَم|fam|mulut|👄|body
            يَد|yad|tangan|✋|body
            رِجْل|rijl|kaki|🦶|body
            أَحْمَر|aḥmar|merah|🔴|color
            أَزْرَق|azraq|biru|🔵|color
            أَخْضَر|akhdhar|hijau|🟢|color
            أَصْفَر|ashfar|kuning|🟡|color
            أَبْيَض|abyadh|putih|⚪|color
            أَسْوَد|aswad|hitam|⚫|color
            قِطّ|qiṭṭ|kucing|🐱|animal
            أَسَد|asad|singa|🦁|animal
            فِيل|fīl|gajah|🐘|animal
            حِصَان|ḥishān|kuda|🐴|animal
            بَقَرَة|baqarah|sapi|🐄|animal
            سَمَك|samak|ikan|🐟|animal
            طَائِر|thā'ir|burung|🐦|animal
            جَمَل|jamal|unta|🐫|animal
            أَرْنَب|arnab|kelinci|🐰|animal
            تُفَّاح|tuffāḥ|apel|🍎|fruit
            مَوْز|mauz|pisang|🍌|fruit
            عِنَب|'inab|anggur|🍇|fruit
            بُرْتُقَال|burtuqāl|jeruk|🍊|fruit
            تَمْر|tamr|kurma|🌴|fruit
            كِتَاب|kitāb|buku|📘|school
            قَلَم|qalam|pena|🖊️|school
            مَدْرَسَة|madrasah|sekolah|🏫|school
            كُرْسِيّ|kursiy|kursi|🪑|school
            حَقِيبَة|ḥaqībah|tas|🎒|school
            مُعَلِّم|mu'allim|guru|🧑‍🏫|school
            بَاب|bāb|pintu|🚪|house
            بَيْت|bait|rumah|🏠|house
            سَرِير|sarīr|tempat tidur|🛏️|house
            شَمْس|syams|matahari|☀️|nature
            قَمَر|qamar|bulan|🌙|nature
            نَجْم|najm|bintang|⭐|nature
            مَاء|mā'|air|💧|nature
            شَجَرَة|syajarah|pohon|🌳|nature
            """
        ).map { ArabicWord(it[0], it[1], it[2], it[3], it[4]) }
    }

    val arabicDigits = listOf("٠", "١", "٢", "٣", "٤", "٥", "٦", "٧", "٨", "٩", "١٠")

    /** Ungkapan: arab | latin | arti */
    val arabicPhrases: List<List<String>> by lazy {
        rows(
            """
            السَّلَامُ عَلَيْكُمْ|Assalāmu'alaikum|Salam sejahtera untukmu
            شُكْرًا|Syukran|Terima kasih
            صَبَاحُ الْخَيْر|Shabāḥul khair|Selamat pagi
            مَسَاءُ الْخَيْر|Masā'ul khair|Selamat sore
            مَعَ السَّلَامَة|Ma'as salāmah|Sampai jumpa
            كَيْفَ حَالُكَ؟|Kaifa ḥāluka?|Apa kabarmu?
            بِسْمِ اللّٰه|Bismillāh|Dengan nama Allah
            اَلْحَمْدُ لِلّٰه|Alḥamdulillāh|Segala puji bagi Allah
            """
        )
    }

    // ---------------- PKN ----------------
    /** Sila: nomor | bunyi | lambang | emoji */
    val sila: List<List<String>> by lazy {
        rows(
            """
            1|Ketuhanan Yang Maha Esa|Bintang|⭐
            2|Kemanusiaan yang Adil dan Beradab|Rantai|⛓️
            3|Persatuan Indonesia|Pohon Beringin|🌳
            4|Kerakyatan yang Dipimpin oleh Hikmat Kebijaksanaan dalam Permusyawaratan/Perwakilan|Kepala Banteng|🐃
            5|Keadilan Sosial bagi Seluruh Rakyat Indonesia|Padi dan Kapas|🌾
            """
        )
    }

    /** Contoh pengamalan: nomor sila | perilaku */
    val silaPractice: List<List<String>> by lazy {
        rows(
            """
            1|Berdoa sebelum belajar
            1|Beribadah sesuai agama masing-masing
            1|Menghormati teman yang berbeda agama
            1|Bersyukur atas rezeki dari Tuhan
            2|Menolong teman yang terjatuh
            2|Tidak mengejek teman
            2|Menjenguk teman yang sakit
            2|Menyayangi sesama manusia
            3|Bermain bersama tanpa membeda-bedakan teman
            3|Bangga menjadi anak Indonesia
            3|Mengikuti upacara bendera dengan tertib
            3|Rukun dengan teman dari suku lain
            4|Bermusyawarah memilih ketua kelas
            4|Menerima hasil keputusan bersama
            4|Tidak memaksakan kehendak kepada teman
            5|Membagi makanan dengan adil
            5|Menghargai hasil karya teman
            5|Tidak boros dalam memakai uang jajan
            5|Ikut kerja bakti membersihkan lingkungan
            """
        )
    }

    val goodDeeds: List<String> = listOf(
        "Membuang sampah pada tempatnya", "Antre saat membeli jajan", "Datang ke sekolah tepat waktu",
        "Mencuci tangan sebelum makan", "Membantu ibu menyapu rumah", "Meminta izin saat meminjam barang",
        "Mengembalikan barang yang dipinjam", "Berkata jujur", "Meminta maaf jika berbuat salah",
        "Mengucapkan terima kasih", "Menyayangi hewan peliharaan", "Menyiram tanaman",
        "Merapikan mainan setelah bermain", "Mendengarkan guru saat menjelaskan", "Menjenguk teman yang sakit",
        "Berbagi bekal dengan teman", "Menyeberang di zebra cross", "Mematikan lampu jika tidak dipakai",
        "Menghemat air", "Mengerjakan PR sendiri", "Menghormati orang yang lebih tua",
        "Bermain dengan semua teman", "Berdoa sebelum makan", "Menjaga kebersihan kelas",
        "Menolong teman yang jatuh", "Menyapa guru ketika bertemu", "Melaksanakan piket kelas"
    )

    val badDeeds: List<String> = listOf(
        "Membuang sampah ke sungai", "Mencontek saat ulangan", "Berbohong kepada orang tua",
        "Mengejek teman", "Menyerobot antrean", "Mencoret-coret meja sekolah",
        "Berkelahi dengan teman", "Mengambil barang teman tanpa izin", "Berteriak di perpustakaan",
        "Terlambat masuk sekolah", "Memetik bunga di taman umum", "Membiarkan keran air terus menyala",
        "Bermain-main saat upacara", "Merusak mainan teman", "Memilih-milih teman bermain",
        "Menyakiti hewan", "Tidak mau melaksanakan piket kelas", "Menginjak tanaman di taman"
    )

    /** Situasi: situasi | jawaban | p1 | p2 | p3 */
    val situations: List<List<String>> by lazy {
        rows(
            """
            Temanmu terjatuh saat bermain. Apa yang kamu lakukan?|Menolongnya berdiri|Menertawakannya|Meninggalkannya|Pura-pura tidak melihat
            Kamu menemukan uang di kelas. Apa yang sebaiknya dilakukan?|Memberikannya kepada guru|Menyimpannya sendiri|Membelikan jajan|Membuangnya
            Temanmu tidak membawa pensil. Apa yang kamu lakukan?|Meminjamkan pensil|Mengejeknya|Diam saja|Menyembunyikan pensilnya
            Ada teman baru di kelasmu. Apa yang kamu lakukan?|Mengajaknya berkenalan|Menjauhinya|Mengejeknya|Tidak mau duduk dekatnya
            Kamu tidak sengaja menumpahkan minuman teman. Apa yang kamu ucapkan?|Maaf ya|Biarkan saja|Salahmu sendiri|Rasain
            Ibu sedang sibuk memasak. Apa yang bisa kamu lakukan?|Membantu ibu|Bermain gim terus|Merengek minta jajan|Berteriak-teriak
            Saat guru menjelaskan pelajaran, kamu sebaiknya ...|Mendengarkan dengan baik|Mengobrol dengan teman|Tidur di kelas|Bermain di kelas
            Lampu lalu lintas berwarna merah. Kendaraan harus ...|Berhenti|Jalan terus|Mempercepat laju|Membunyikan klakson
            Lampu lalu lintas berwarna hijau. Kendaraan boleh ...|Berjalan|Berhenti lama|Mundur|Parkir di tengah jalan
            Saat naik motor bersama ayah, kita harus memakai ...|Helm|Topi ulang tahun|Kacamata renang|Sarung tangan dapur
            Teman berbeda agama sedang berdoa. Sikap kita adalah ...|Menghormatinya|Mengganggunya|Menertawakannya|Berteriak di dekatnya
            Saat pemilihan ketua kelas, temanmu yang terpilih. Sikapmu?|Menerima dengan senang hati|Marah-marah|Menangis|Tidak mau sekolah
            Kamu ingin meminjam buku teman. Apa yang kamu lakukan?|Meminta izin terlebih dahulu|Langsung mengambilnya|Merebutnya|Menyembunyikannya
            Saat bel masuk berbunyi, kamu sebaiknya ...|Segera masuk kelas|Tetap bermain di luar|Pulang ke rumah|Bersembunyi
            Ada sampah plastik di halaman sekolah. Apa yang kamu lakukan?|Memungut dan membuangnya ke tempat sampah|Menendangnya|Membiarkannya|Melemparnya ke teman
            Saat menyeberang jalan, kita menyeberang di ...|Zebra cross|Tengah jalan tol|Tikungan tajam|Mana saja
            """
        )
    }

    /** Fakta: pertanyaan | jawaban | p1 | p2 | p3 */
    val pknFacts: List<List<String>> by lazy {
        rows(
            """
            Apa lambang negara Indonesia?|Garuda Pancasila|Bendera Merah Putih|Pohon Beringin|Bintang
            Apa warna bendera Indonesia?|Merah dan putih|Merah dan biru|Kuning dan hijau|Putih dan hitam
            Apa lagu kebangsaan Indonesia?|Indonesia Raya|Balonku|Pelangi-Pelangi|Bintang Kecil
            Kapan hari kemerdekaan Indonesia?|17 Agustus|1 Januari|2 Mei|10 November
            Apa semboyan bangsa Indonesia?|Bhinneka Tunggal Ika|Tut Wuri Handayani|Gotong Royong|Merdeka Belajar
            Bhinneka Tunggal Ika artinya ...|Berbeda-beda tetapi tetap satu|Sama-sama senang|Bekerja sendiri|Satu untuk semua
            Siapa presiden pertama Indonesia?|Ir. Soekarno|Ki Hajar Dewantara|Pangeran Diponegoro|R.A. Kartini
            Pancasila terdiri dari berapa sila?|Lima|Tiga|Empat|Enam
            Di dada burung Garuda terdapat ...|Perisai|Mahkota|Pedang|Bunga
            Kaki burung Garuda mencengkeram pita bertuliskan ...|Bhinneka Tunggal Ika|Indonesia Raya|Merdeka|Pancasila
            Bekerja sama membersihkan lingkungan disebut ...|Kerja bakti|Lomba lari|Upacara|Tamasya
            Mengambil keputusan bersama dengan berdiskusi disebut ...|Musyawarah|Bertengkar|Berlomba|Bermain
            Tempat ibadah umat Islam adalah ...|Masjid|Gereja|Pura|Vihara
            Tempat ibadah umat Kristen dan Katolik adalah ...|Gereja|Masjid|Pura|Klenteng
            Tempat ibadah umat Hindu adalah ...|Pura|Vihara|Masjid|Gereja
            Tempat ibadah umat Buddha adalah ...|Vihara|Pura|Masjid|Gereja
            Tempat ibadah umat Konghucu adalah ...|Klenteng|Masjid|Gereja|Pura
            Belajar dengan rajin adalah ... seorang anak.|Kewajiban|Hukuman|Larangan|Hadiah
            Mendapatkan kasih sayang orang tua adalah ... anak.|Hak|Kewajiban|Hukuman|Larangan
            Bermain dan beristirahat adalah ... anak.|Hak|Kewajiban|Hukuman|Larangan
            Membantu orang tua di rumah adalah ... anak.|Kewajiban|Hak|Hukuman|Larangan
            Mendapat pendidikan di sekolah adalah ... anak.|Hak|Larangan|Hukuman|Kewajiban guru
            Lampu kuning pada lampu lalu lintas artinya ...|Hati-hati|Berhenti|Jalan cepat|Belok kanan
            Upacara bendera biasanya dilaksanakan setiap hari ...|Senin|Sabtu|Minggu|Rabu
            Indonesia memiliki banyak suku, agama, dan budaya. Kita harus ...|Saling menghormati|Saling mengejek|Bermusuhan|Memilih teman
            """
        )
    }
}
