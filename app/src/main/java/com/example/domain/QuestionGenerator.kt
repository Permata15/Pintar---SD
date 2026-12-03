package com.example.domain

import kotlin.random.Random

/**
 * Membuat 15 soal untuk setiap mapel & jenjang (1..25) secara otomatis dari bank kosakata.
 * Seed tetap per mapel+jenjang, jadi isi jenjang selalu sama (urutan soal & pilihan diacak saat main).
 */
object QuestionGenerator {

    private val cache = HashMap<String, List<QuizQuestion>>()

    fun generate(subject: Subject, level: Int): List<QuizQuestion> = synchronized(cache) {
        cache.getOrPut("${subject.name}_$level") { build(subject, level) }
    }

    fun topicFor(subject: Subject, level: Int): String {
        val list = when (subject) {
            Subject.MATH -> mathTopics
            Subject.INDONESIAN -> indoTopics
            Subject.ENGLISH -> englishTopics
            Subject.ARABIC -> arabicTopics
            Subject.PKN -> pknTopics
            Subject.GERMAN -> germanTopics
            Subject.ISLAMIC -> islamTopics
            Subject.SCIENCE -> ScienceT.topics
            Subject.ISLAMIC_ART -> IslamicArtT.topics
        }
        return list.getOrElse(level - 1) { "Campuran" }
    }

    /** Jumlah soal per jenjang: Sains & Seni Budaya Islam 30 soal, mapel lain 15 soal. */
    fun questionsPerLevel(subject: Subject): Int =
        if (subject == Subject.SCIENCE || subject == Subject.ISLAMIC_ART) 30 else DifficultyTier.QUESTIONS_PER_LEVEL

    /** Label kelas untuk mapel kelas 1-6 (jenjang 1-4 kelas 1, 5-8 kelas 2, dst; 21-25 kelas 6). */
    fun gradeLabel(subject: Subject, level: Int): String? =
        if (subject == Subject.SCIENCE || subject == Subject.ISLAMIC_ART) "Kelas ${((level - 1) / 4 + 1).coerceAtMost(6)} SD" else null

    private fun build(subject: Subject, level: Int): List<QuizQuestion> {
        val target = questionsPerLevel(subject)
        val b = QBuilder(subject, level, subject.ordinal * 7919 + level * 131 + 17, target)
        val primary = templatesFor(subject, level)
        var attempts = 0
        while (b.size < target && attempts < 1500) {
            primary[b.rnd.nextInt(primary.size)].invoke(b)
            attempts++
        }
        if (b.size < target) {
            // Cadangan: ambil dari jenjang sekitar agar jumlah soal selalu penuh
            val backup = (maxOf(1, level - 6)..minOf(DifficultyTier.MAX_LEVEL, level + 3)).flatMap { templatesFor(subject, it) }
            while (b.size < target && attempts < 6000) {
                backup[b.rnd.nextInt(backup.size)].invoke(b)
                attempts++
            }
        }
        return b.result()
    }

    private fun templatesFor(subject: Subject, level: Int): List<QBuilder.() -> Unit> = when (subject) {
        Subject.MATH -> MathT.forLevel(level)
        Subject.INDONESIAN -> IndoT.forLevel(level)
        Subject.ENGLISH -> EngT.forLevel(level)
        Subject.ARABIC -> ArabT.forLevel(level)
        Subject.PKN -> PknT.forLevel(level)
        Subject.GERMAN -> GermanT.forLevel(level)
        Subject.ISLAMIC -> IslamT.forLevel(level)
        Subject.SCIENCE -> ScienceT.forLevel(level)
        Subject.ISLAMIC_ART -> IslamicArtT.forLevel(level)
    }

    private val mathTopics = listOf(
        "Menghitung benda 1-5", "Menghitung benda 1-10", "Urutan angka 1-10", "Penjumlahan bergambar sampai 5",
        "Penjumlahan bergambar sampai 10", "Pengurangan bergambar sampai 5", "Pengurangan bergambar sampai 10",
        "Tambah & kurang sampai 10", "Membandingkan angka", "Pola & urutan bilangan",
        "Penjumlahan sampai 20", "Pengurangan sampai 20", "Mencari angka yang hilang", "Mengenal bangun datar",
        "Puluhan & satuan", "Lompat hitung & bilangan sampai 50", "Soal cerita penjumlahan", "Soal cerita pengurangan",
        "Penjumlahan dua angka", "Pengurangan dua angka", "Berhitung puluhan", "Membaca jam",
        "Berat, uang & kalender", "Tambah & kurang sampai 100", "Tantangan Juara Matematika"
    )
    private val indoTopics = listOf(
        "Huruf vokal & gambar", "Huruf awal kata", "Nama benda bergambar", "Huruf awal & akhir", "Suku kata pertama",
        "Menggabung suku kata", "Menghitung suku kata", "Melengkapi huruf", "Menghitung huruf", "Ulangan huruf & suku kata",
        "Menyusun huruf acak", "Kata ajaib & susun kata", "Lawan kata", "Lawan & persamaan kata", "Melengkapi kalimat",
        "Kalimat & suku kata", "Kata tanya", "Huruf kapital & tanda baca", "Nama hari & bulan", "Ulangan kata & kalimat",
        "Membaca cerita pendek", "Cerita & menyusun kalimat", "Menyusun kalimat", "Tantangan kata", "Tantangan Juara Bahasa"
    )
    private val englishTopics = listOf(
        "Colors (Warna)", "Numbers 1-10", "Animals (Hewan)", "Food & Fruits", "Arti kata warna & hewan",
        "Body Parts (Anggota tubuh)", "Family (Keluarga)", "Things & Nature (Benda)", "Numbers 11-20", "Review 1",
        "Indonesia ke Inggris", "Greetings (Sapaan)", "How many? (Berapa?)", "Missing letter (Huruf hilang)",
        "Spelling (Ejaan)", "Days of the week", "Action words (Kata kerja)", "Opposites & sifat", "Shapes & kata lain",
        "Review 2", "Complete the sentence", "Colors around us", "Arti kata campuran", "Spelling & sentences",
        "English Champion"
    )
    private val arabicTopics = listOf(
        "Hijaiyah Alif - Kho", "Hijaiyah Dal - Shod", "Hijaiyah Dhod - Fa", "Hijaiyah Qof - Ya", "Mengenal semua huruf",
        "Urutan huruf hijaiyah", "Harakat Fathah", "Harakat Kasrah & Dhammah", "Harakat campuran", "Angka 1-5",
        "Angka 6-10", "Angka Arab ١ - ١٠", "Keluarga (Al-Usrah)", "Anggota tubuh", "Warna (Al-Alwan)",
        "Hewan (Al-Hayawan)", "Buah-buahan", "Benda di sekolah", "Rumah & alam", "Gambar ke bahasa Arab",
        "Indonesia ke bahasa Arab", "Ungkapan sehari-hari", "Tanwin", "Kosakata campuran", "Juara Bahasa Arab"
    )
    private val germanTopics = listOf(
        "Farben (Warna)", "Zahlen 1-10 (Angka)", "Hallo! (Sapaan)", "Tiere (Hewan)", "Obst & Essen (Makanan)",
        "Arti kata warna & hewan", "Körper (Anggota tubuh)", "Familie (Keluarga)", "Zahlen 11-20", "Wiederholung 1",
        "Dinge & Natur (Benda)", "Kleidung (Pakaian)", "Wie viele? (Berapa?)", "Indonesia ke Jerman", "Artikel der/die/das",
        "Wochentage (Hari)", "Verben (Kata kerja)", "Gegenteile (Lawan kata)", "Monate (Bulan)", "Wiederholung 2",
        "Huruf yang hilang", "Ejaan (Rechtschreibung)", "Kalimat sederhana", "Warna benda & kalimat", "Deutsch-Champion"
    )
    private val islamTopics = listOf(
        "Kalimat thayyibah", "Rukun Islam", "Rukun Iman", "Doa sehari-hari", "Akhlak terpuji",
        "Wudhu", "Shalat lima waktu", "Asmaul Husna", "Malaikat & tugasnya", "Ulangan PAI 1",
        "Kitab suci", "Kisah para nabi", "Nabi Muhammad SAW", "Surat-surat pendek", "Al-Qur'an & nabi",
        "Puasa & hari raya", "Ibadah & tempat suci", "Akhlak kepada sesama", "Bacaan doa & artinya", "Ulangan PAI 2",
        "Kapan mengucapkan kalimat thayyibah", "Asmaul Husna lanjutan", "Rukun iman lanjutan", "Shalat & wudhu lanjutan",
        "Juara Anak Saleh"
    )
    private val pknTopics = listOf(
        "Sikap baik & buruk", "Lambang sila Pancasila", "Sikap kepada teman", "Lambang & sikap baik", "Aturan di rumah",
        "Yang tidak boleh dilakukan", "Simbol negara", "Bunyi sila Pancasila", "Tertib di jalan", "Ulangan PKN 1",
        "Pengamalan sila", "Apa yang harus kulakukan?", "Memilih sikap terpuji", "Menjauhi sikap buruk",
        "Hak & kewajiban anak", "Keberagaman & rumah ibadah", "Garuda & semboyan", "Gotong royong & musyawarah",
        "Perilaku sesuai sila", "Ulangan PKN 2", "Situasi sehari-hari", "Hak, kewajiban & aturan",
        "Pancasila & negaraku", "Tantangan sikap", "Juara Pancasila"
    )
}

/** Alat bantu pembuat soal. */
internal class QBuilder(val subject: Subject, val level: Int, seed: Int, private val target: Int = DifficultyTier.QUESTIONS_PER_LEVEL) {
    val rnd = Random(seed)
    private val out = mutableListOf<QuizQuestion>()
    private val keys = HashSet<String>()
    private val tier = DifficultyTier.fromLevel(level)
    val size: Int get() = out.size

    fun result(): List<QuizQuestion> = out.take(target)

    fun opt(
        text: String,
        secondary: String? = null,
        emoji: String? = null,
        speech: String = text,
        locale: String = "id-ID"
    ) = QuizOption(text = text, secondaryText = secondary, emoji = emoji, speechText = speech, speechLocaleTag = locale)

    fun add(
        prompt: String,
        correct: QuizOption,
        wrong: List<QuizOption>,
        explanation: String,
        type: QuestionType = QuestionType.MULTIPLE_CHOICE,
        arabicDisplay: String? = null,
        transliteration: String? = null,
        emoji1: String? = null,
        count1: Int = 0,
        operator: String? = null,
        emoji2: String? = null,
        count2: Int = 0,
        speech: String = prompt,
        speechLocale: String = "id-ID",
        maxOptions: Int = 4
    ): Boolean {
        if (out.size >= target) return false
        val key = "$prompt|${arabicDisplay ?: ""}|${emoji1 ?: ""}$count1|${emoji2 ?: ""}$count2|${correct.text}"
        if (key in keys) return false
        val cleanWrong = wrong.filter { it.text != correct.text }.distinctBy { it.text }.take(maxOptions - 1)
        if (cleanWrong.isEmpty()) return false
        keys.add(key)
        val options = (cleanWrong + correct).shuffled(rnd)
        out.add(
            QuizQuestion(
                id = "gen_${subject.name}_${level}_${out.size}",
                subject = subject,
                tier = tier,
                type = type,
                prompt = prompt,
                arabicDisplay = arabicDisplay,
                transliteration = transliteration,
                visualGroup1Emoji = emoji1,
                visualGroup1Count = count1,
                visualOperator = operator,
                visualGroup2Emoji = emoji2,
                visualGroup2Count = count2,
                speechText = speech,
                speechLocaleTag = speechLocale,
                options = options,
                correctIndex = options.indexOf(correct),
                explanation = explanation
            )
        )
        return true
    }

    fun <T> pick(list: List<T>): T = list[rnd.nextInt(list.size)]
    fun <T> pickOthers(list: List<T>, n: Int, exclude: (T) -> Boolean): List<T> =
        list.filterNot(exclude).shuffled(rnd).take(n)

    fun range(from: Int, to: Int): Int = if (to <= from) from else from + rnd.nextInt(to - from + 1)
}

/** Angka -> kata bahasa Indonesia (untuk suara). */
internal fun angkaKata(n: Int): String {
    val s = listOf("nol", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh", "sebelas")
    return when {
        n < 0 -> "minus ${angkaKata(-n)}"
        n < 12 -> s[n]
        n < 20 -> "${s[n - 10]} belas"
        n < 100 -> "${if (n / 10 == 1) "sepuluh" else s[n / 10] + " puluh"}${if (n % 10 != 0) " " + s[n % 10] else ""}"
        n == 100 -> "seratus"
        else -> n.toString()
    }
}

// =====================================================================
// MATEMATIKA
// =====================================================================
internal object MathT {
    private val things = listOf(
        "🍎" to "apel", "⭐" to "bintang", "🐟" to "ikan", "🎈" to "balon", "🌸" to "bunga", "🚗" to "mobil",
        "🐤" to "anak ayam", "🍓" to "stroberi", "⚽" to "bola", "🧁" to "kue", "🐞" to "kepik", "🍌" to "pisang"
    )
    private val names = listOf("Ani", "Budi", "Citra", "Dodi", "Eka", "Fajar", "Gita", "Hana", "Raka", "Sinta")
    private val items = listOf("kelereng", "permen", "buku", "pensil", "balon", "apel", "kue", "stiker")

    private fun QBuilder.num(n: Int) = opt("$n", speech = angkaKata(n))
    private fun QBuilder.numsNear(c: Int, min: Int = 0, spread: Int = 3): List<QuizOption> {
        val pool = ((c - spread)..(c + spread)).filter { it >= min && it != c }.shuffled(rnd)
        return pool.take(3).map { num(it) }
    }

    private fun count(max: Int): QBuilder.() -> Unit = {
        val (e, name) = pick(things)
        val n = range(1, max)
        add(
            "Ada berapa $name di bawah ini?", num(n), numsNear(n, 1),
            "Coba hitung satu per satu: ada $n $name.",
            type = QuestionType.VISUAL_COUNT, emoji1 = e, count1 = n,
            speech = "Ada berapa $name? Ayo hitung bersama!"
        )
    }

    private fun afterBefore(max: Int): QBuilder.() -> Unit = {
        val a = range(1, max - 1)
        if (rnd.nextBoolean()) add("Angka sesudah $a adalah ...", num(a + 1), numsNear(a + 1, 0, 2), "Sesudah $a adalah ${a + 1}.")
        else add("Angka sebelum ${a + 1} adalah ...", num(a), numsNear(a, 0, 2), "Sebelum ${a + 1} adalah $a.")
    }

    private fun numberWord(max: Int): QBuilder.() -> Unit = {
        val n = range(1, max)
        if (rnd.nextBoolean()) add("Angka \"${angkaKata(n)}\" ditulis ...", num(n), numsNear(n, 1), "${angkaKata(n)} ditulis $n.")
        else add(
            "Angka $n dibaca ...", opt(angkaKata(n)),
            ((n - 2)..(n + 2)).filter { it >= 1 && it != n }.shuffled(rnd).take(3).map { opt(angkaKata(it)) },
            "$n dibaca ${angkaKata(n)}."
        )
    }

    private fun addVisual(maxSum: Int): QBuilder.() -> Unit = {
        val (e, name) = pick(things)
        val a = range(1, maxSum - 1)
        val b = range(1, maxSum - a)
        add(
            "$a + $b = ...", num(a + b), numsNear(a + b, 1),
            "$a $name ditambah $b $name menjadi ${a + b} $name.",
            type = QuestionType.VISUAL_COUNT, emoji1 = e, count1 = a, operator = "+", emoji2 = e, count2 = b,
            speech = "${angkaKata(a)} ditambah ${angkaKata(b)} sama dengan berapa?"
        )
    }

    private fun subVisual(max: Int): QBuilder.() -> Unit = {
        val (e, name) = pick(things)
        val a = range(2, max)
        val b = range(1, a - 1)
        add(
            "Ada $a $name, diambil $b. Sisa berapa?", num(a - b), numsNear(a - b, 0),
            "$a dikurangi $b sama dengan ${a - b}.",
            type = QuestionType.VISUAL_COUNT, emoji1 = e, count1 = a, operator = "−", emoji2 = "❌", count2 = b,
            speech = "Ada ${angkaKata(a)} $name, diambil ${angkaKata(b)}. Sisa berapa?"
        )
    }

    private fun addPlain(maxSum: Int, minSum: Int = 2): QBuilder.() -> Unit = {
        val sum = range(minSum, maxSum)
        val a = range(maxOf(1, sum - 9), minOf(9, sum - 1))
        val b = sum - a
        if (b in 1..9) add(
            "$a + $b = ...", num(sum), numsNear(sum, 0),
            "$a ditambah $b sama dengan $sum.", speech = "${angkaKata(a)} ditambah ${angkaKata(b)} sama dengan berapa?"
        )
    }

    private fun subPlain(max: Int, minA: Int = 2): QBuilder.() -> Unit = {
        val a = range(minA, max)
        val b = range(1, minOf(9, a - 1))
        add(
            "$a − $b = ...", num(a - b), numsNear(a - b, 0),
            "$a dikurangi $b sama dengan ${a - b}.", speech = "${angkaKata(a)} dikurangi ${angkaKata(b)} sama dengan berapa?"
        )
    }

    private fun compare(max: Int): QBuilder.() -> Unit = {
        val nums = (1..max).shuffled(rnd).take(4)
        if (rnd.nextBoolean()) {
            val c = nums.max()
            add("Manakah angka yang paling besar?", num(c), nums.filter { it != c }.map { num(it) }, "$c adalah angka yang paling besar.")
        } else {
            val c = nums.min()
            add("Manakah angka yang paling kecil?", num(c), nums.filter { it != c }.map { num(it) }, "$c adalah angka yang paling kecil.")
        }
    }

    private fun compareSymbol(max: Int): QBuilder.() -> Unit = {
        val a = range(1, max)
        val b = if (rnd.nextInt(5) == 0) a else range(1, max)
        val sym = when { a > b -> ">"; a < b -> "<"; else -> "=" }
        val word = when (sym) { ">" -> "lebih besar dari"; "<" -> "lebih kecil dari"; else -> "sama dengan" }
        add(
            "$a ... $b\nTanda yang tepat adalah ...", opt(sym, speech = word),
            listOf(">", "<", "=").filter { it != sym }.map { opt(it, speech = if (it == ">") "lebih besar" else if (it == "<") "lebih kecil" else "sama dengan") },
            "$a $word $b, jadi tandanya $sym."
        )
    }

    private fun sequence(steps: List<Int>, maxStart: Int): QBuilder.() -> Unit = {
        val s = pick(steps)
        val start = range(0, maxStart) / s * s + if (s == 1) range(0, 3) else 0
        val seq = (0..3).map { start + it * s }
        val ans = start + 4 * s
        add(
            "${seq.joinToString(", ")}, ... ?\nAngka selanjutnya adalah ...", num(ans), listOf(ans - s + 1, ans + s, ans + 1, ans - 1)
                .filter { it >= 0 && it != ans }.distinct().take(3).map { num(it) },
            "Polanya bertambah $s, jadi sesudah ${seq.last()} adalah $ans."
        )
    }

    private fun missing(max: Int): QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val c = range(3, max)
            val a = range(1, c - 1)
            add("$a + ... = $c", num(c - a), numsNear(c - a, 1), "$a + ${c - a} = $c.")
        } else {
            val a = range(3, max)
            val c = range(1, a - 1)
            add("$a − ... = $c", num(a - c), numsNear(a - c, 1), "$a − ${a - c} = $c.")
        }
    }

    private val shapeNames = listOf("Lingkaran", "Segitiga", "Persegi", "Persegi panjang")
    private val shapeQs = listOf(
        "Roda sepeda berbentuk ...|Lingkaran", "Uang koin berbentuk ...|Lingkaran", "Bentuk 🔵 adalah ...|Lingkaran",
        "Jam dinding yang bulat berbentuk ...|Lingkaran", "Atap rumah biasanya berbentuk ...|Segitiga",
        "Bentuk 🔺 adalah ...|Segitiga", "Bentuk 🟥 adalah ...|Persegi", "Ubin lantai berbentuk ...|Persegi",
        "Papan catur berbentuk ...|Persegi", "Pintu kelas berbentuk ...|Persegi panjang", "Buku tulis berbentuk ...|Persegi panjang",
        "Papan tulis berbentuk ...|Persegi panjang", "Rambu yield/segitiga peringatan berbentuk ...|Segitiga"
    )
    private val shapeCount = listOf("Segitiga memiliki berapa sisi?|3", "Persegi memiliki berapa sisi?|4", "Persegi panjang memiliki berapa sisi?|4", "Segitiga memiliki berapa sudut?|3")

    private val shapes: QBuilder.() -> Unit = {
        if (rnd.nextInt(4) == 0) {
            val (q, a) = pick(shapeCount).split("|")
            val n = a.toInt()
            add(q, num(n), listOf(n - 1, n + 1, n + 2).map { num(it) }, "Jawabannya $n.")
        } else {
            val (q, a) = pick(shapeQs).split("|")
            add(q, opt(a), shapeNames.filter { it != a }.map { opt(it) }, "Jawabannya ${a.lowercase()}.")
        }
    }

    private fun placeValue(max: Int): QBuilder.() -> Unit = {
        val n = range(11, max)
        val t = n / 10
        val o = n % 10
        if (rnd.nextBoolean()) {
            val c = "$t puluhan $o satuan"
            val wrong = listOf("$o puluhan $t satuan", "${t + 1} puluhan $o satuan", "$t puluhan ${(o + 1) % 10} satuan")
            add("Angka $n terdiri dari ...", opt(c), wrong.map { opt(it) }, "$n = $t puluhan dan $o satuan.")
        } else {
            add(
                "$t puluhan dan $o satuan adalah angka ...", num(n),
                listOf(o * 10 + t, t + o, t * 10).filter { it != n }.map { num(it) } + num(n + 10),
                "$t puluhan = ${t * 10}, ditambah $o menjadi $n."
            )
        }
    }

    private fun story(isAdd: Boolean, max: Int): QBuilder.() -> Unit = {
        val name = pick(names)
        val item = pick(items)
        if (isAdd) {
            val a = range(2, max - 2)
            val b = range(1, minOf(9, max - a))
            add(
                "$name punya $a $item. Ibu memberi $b $item lagi. Berapa $item $name sekarang?",
                num(a + b), numsNear(a + b, 1), "$a + $b = ${a + b} $item."
            )
        } else {
            val a = range(5, max)
            val b = range(1, minOf(9, a - 1))
            add(
                "$name punya $a $item. Sebanyak $b $item diberikan kepada adik. Berapa sisa $item $name?",
                num(a - b), numsNear(a - b, 0), "$a − $b = ${a - b} $item."
            )
        }
    }

    private val twoDigitAdd: QBuilder.() -> Unit = {
        val a = range(10, 49)
        val b = range(1, 9 - a % 10).coerceAtLeast(1)
        if (a % 10 + b < 10) add("$a + $b = ...", num(a + b), numsNear(a + b, 0), "Satuan: ${a % 10} + $b = ${a % 10 + b}. Jadi ${a + b}.")
    }

    private val twoDigitSub: QBuilder.() -> Unit = {
        val a = range(11, 59)
        if (a % 10 >= 1) {
            val b = range(1, a % 10)
            add("$a − $b = ...", num(a - b), numsNear(a - b, 0), "Satuan: ${a % 10} − $b = ${a % 10 - b}. Jadi ${a - b}.")
        }
    }

    private val tens: QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val a = range(1, 8) * 10
            val b = range(1, (100 - a) / 10) * 10
            add("$a + $b = ...", num(a + b), listOf(a + b - 10, a + b + 10, a + b + 1).map { num(it) }, "${a / 10} puluhan + ${b / 10} puluhan = ${(a + b) / 10} puluhan.")
        } else {
            val a = range(2, 10) * 10
            val b = range(1, a / 10 - 1) * 10
            add("$a − $b = ...", num(a - b), listOf(a - b - 10, a - b + 10, a - b + 1).filter { it >= 0 }.map { num(it) }, "${a / 10} puluhan − ${b / 10} puluhan = ${(a - b) / 10} puluhan.")
        }
    }

    private val clockEmoji = listOf("🕐", "🕑", "🕒", "🕓", "🕔", "🕕", "🕖", "🕗", "🕘", "🕙", "🕚", "🕛")
    private val clock: QBuilder.() -> Unit = {
        val h = range(1, 12)
        val wrong = listOf((h % 12) + 1, ((h + 10) % 12) + 1, ((h + 5) % 12) + 1).filter { it != h }.map { opt("Pukul $it") }
        if (rnd.nextBoolean()) add(
            "Jam ini menunjukkan pukul berapa?", opt("Pukul $h"), wrong,
            "Jarum pendek menunjuk angka $h dan jarum panjang di angka 12, jadi pukul $h.",
            emoji1 = clockEmoji[h - 1], count1 = 1
        ) else add(
            "Jarum pendek menunjuk angka $h, jarum panjang menunjuk angka 12. Pukul berapa?", opt("Pukul $h"), wrong,
            "Itu artinya pukul $h tepat."
        )
    }

    private val weights = listOf("🐜 Semut", "🐭 Tikus", "🐱 Kucing", "🐐 Kambing", "🐄 Sapi", "🐘 Gajah")
    private val measure: QBuilder.() -> Unit = {
        when (rnd.nextInt(3)) {
            0 -> {
                val idx = (weights.indices).shuffled(rnd).take(4)
                val heavy = rnd.nextBoolean()
                val c = if (heavy) idx.max() else idx.min()
                add(
                    if (heavy) "Manakah yang paling berat?" else "Manakah yang paling ringan?",
                    opt(weights[c]), idx.filter { it != c }.map { opt(weights[it]) },
                    "${weights[c]} adalah yang paling ${if (heavy) "berat" else "ringan"}."
                )
            }
            1 -> {
                val a = range(1, 5)
                val b = range(1, 5)
                add(
                    "Uang Rp${a}.000 ditambah Rp${b}.000 menjadi ...", opt("Rp${a + b}.000"),
                    listOf(a + b + 1, a + b - 1, a + b + 2).filter { it > 0 }.map { opt("Rp$it.000") },
                    "$a ribu + $b ribu = ${a + b} ribu rupiah."
                )
            }
            else -> {
                val days = WordBank.daysId
                val i = range(0, 6)
                add(
                    "Hari sesudah ${days[i]} adalah ...", opt(days[(i + 1) % 7]),
                    days.filter { it != days[(i + 1) % 7] && it != days[i] }.shuffled(rnd).take(3).map { opt(it) },
                    "Sesudah ${days[i]} adalah ${days[(i + 1) % 7]}."
                )
            }
        }
    }

    private val bigAddSub: QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val a = range(11, 60)
            val b = range(10, 99 - a)
            if (a % 10 + b % 10 < 10) add("$a + $b = ...", num(a + b), listOf(a + b + 10, a + b - 10, a + b + 1).map { num(it) }, "Jumlahkan puluhan dan satuan: ${a + b}.")
        } else {
            val a = range(30, 99)
            val b = range(10, a - 10)
            if (a % 10 >= b % 10) add("$a − $b = ...", num(a - b), listOf(a - b + 10, a - b - 10, a - b + 1).filter { it >= 0 }.map { num(it) }, "Kurangi puluhan dan satuan: ${a - b}.")
        }
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(count(5), numberWord(5))
        2 -> listOf(count(10))
        3 -> listOf(afterBefore(10), numberWord(10))
        4 -> listOf(addVisual(5))
        5 -> listOf(addVisual(10))
        6 -> listOf(subVisual(5))
        7 -> listOf(subVisual(10))
        8 -> listOf(addPlain(10), subPlain(10))
        9 -> listOf(compare(20), compareSymbol(20))
        10 -> listOf(sequence(listOf(1, 2), 10), afterBefore(20))
        11 -> listOf(addPlain(18, 11))
        12 -> listOf(subPlain(20, 11))
        13 -> listOf(missing(20))
        14 -> listOf(shapes)
        15 -> listOf(placeValue(50))
        16 -> listOf(sequence(listOf(2, 5, 10), 20), compare(50))
        17 -> listOf(story(true, 20))
        18 -> listOf(story(false, 20))
        19 -> listOf(twoDigitAdd)
        20 -> listOf(twoDigitSub)
        21 -> listOf(tens)
        22 -> listOf(clock)
        23 -> listOf(measure)
        24 -> listOf(bigAddSub, placeValue(99))
        else -> (11..24).flatMap { forLevel(it) }
    }
}

// =====================================================================
// BAHASA INDONESIA
// =====================================================================
internal object IndoT {
    private val words get() = WordBank.indoWords
    private val vowels = listOf("A", "I", "U", "E", "O")
    private val consonants = "BCDFGHJKLMNPRSTWY".map { it.toString() }

    private fun QBuilder.letterOpts(correct: String): List<QuizOption> =
        pickOthers(consonants + vowels, 3) { it == correct }.map { opt(it) }

    private val vowelPick: QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val c = pick(vowels)
            add("Manakah yang termasuk huruf vokal?", opt(c), pickOthers(consonants, 3) { false }.map { opt(it) }, "Huruf vokal adalah A, I, U, E, O.")
        } else {
            val c = pick(consonants)
            add("Manakah yang BUKAN huruf vokal?", opt(c), vowels.shuffled(rnd).take(3).map { opt(it) }, "$c adalah huruf konsonan, bukan vokal.")
        }
    }

    private fun pictureWord(maxLen: Int): QBuilder.() -> Unit = {
        val pool = words.filter { it.word.length <= maxLen }
        val w = pick(pool)
        add(
            "Gambar apakah ini?", opt(w.word), pickOthers(words, 3) { it.word == w.word }.map { opt(it.word) },
            "Ini adalah gambar ${w.word}.", emoji1 = w.emoji, count1 = 1, speech = "Gambar apakah ini?"
        )
    }

    private val initialLetter: QBuilder.() -> Unit = {
        val w = pick(words)
        val c = w.word.first().uppercase()
        add("Kata \"${w.word}\" ${w.emoji} diawali huruf ...", opt(c), letterOpts(c), "${w.word} diawali huruf $c.")
    }

    private val lastLetter: QBuilder.() -> Unit = {
        val w = pick(words)
        val c = w.word.last().uppercase()
        add("Kata \"${w.word}\" ${w.emoji} diakhiri huruf ...", opt(c), letterOpts(c), "${w.word} diakhiri huruf $c.")
    }

    private val firstSyllable: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.syllables.size >= 2 })
        val c = w.syllables.first()
        val wrong = (listOf(w.syllables[1]) + words.map { it.syllables.first() }.filter { it != c }.shuffled(rnd)).distinct().take(3)
        add("Suku kata pertama dari kata \"${w.word}\" ${w.emoji} adalah ...", opt(c), wrong.map { opt(it) }, "${w.word} = ${w.syllables.joinToString(" - ")}. Suku kata pertamanya \"$c\".")
    }

    private val joinSyllables: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.syllables.size >= 2 })
        val reversed = w.syllables.reversed().joinToString("")
        val others = words.filter { it.syllables.size == w.syllables.size && it.word != w.word }.shuffled(rnd).map { it.word }
        val wrong = (listOf(reversed) + others).filter { it != w.word }.distinct().take(3)
        add("${w.syllables.joinToString(" + ")} = ...", opt(w.word), wrong.map { opt(it) }, "${w.syllables.joinToString(" + ")} dibaca \"${w.word}\" ${w.emoji}.")
    }

    private val countSyllables: QBuilder.() -> Unit = {
        val w = pick(words)
        val n = w.syllables.size
        add(
            "Kata \"${w.word}\" ${w.emoji} terdiri dari berapa suku kata?", opt("$n suku kata"),
            (1..4).filter { it != n }.map { opt("$it suku kata") },
            "${w.word} = ${w.syllables.joinToString(" - ")}, ada $n suku kata."
        )
    }

    private val missingLetter: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.word.length >= 4 })
        val i = range(1, w.word.length - 1)
        val c = w.word[i].toString()
        val masked = w.word.substring(0, i) + "_" + w.word.substring(i + 1)
        val allWords = words.map { it.word }.toSet()
        val wrong = ("abcdefghijklmnoprstuy".map { it.toString() })
            .filter { it != c && (w.word.substring(0, i) + it + w.word.substring(i + 1)) !in allWords }
            .shuffled(rnd).take(3)
        add("Lengkapi kata ini: $masked ${w.emoji}", opt(c), wrong.map { opt(it) }, "Kata yang benar adalah \"${w.word}\".", speech = "Lengkapi kata ini.")
    }

    private val letterCount: QBuilder.() -> Unit = {
        val w = pick(words)
        val n = w.word.length
        add("Kata \"${w.word}\" ${w.emoji} terdiri dari berapa huruf?", opt("$n huruf"), listOf(n - 1, n + 1, n + 2).filter { it > 0 }.map { opt("$it huruf") }, "${w.word.uppercase().toList().joinToString("-")} = $n huruf.")
    }

    private val scramble: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.word.length in 3..7 })
        var s = w.word.toList().shuffled(rnd).joinToString("")
        if (s == w.word) s = w.word.reversed()
        if (s != w.word) {
            val perms = (1..10).map { w.word.toList().shuffled(rnd).joinToString("") }.filter { it != w.word }.distinct()
            val others = words.filter { it.word.length == w.word.length && it.word != w.word }.map { it.word }.shuffled(rnd)
            add(
                "Susun huruf ini menjadi kata yang benar:\n${s.uppercase().toList().joinToString(" - ")}  ${w.emoji}",
                opt(w.word), (perms.take(2) + others).take(3).map { opt(it) }, "Susunan yang benar adalah \"${w.word}\".",
                speech = "Susun huruf ini menjadi kata yang benar."
            )
        }
    }

    private val magic: QBuilder.() -> Unit = {
        val (q, a) = pick(WordBank.magicWords)
        add(q, opt(a), pickOthers(WordBank.allMagicWords, 3) { it == a }.map { opt(it) }, "Kita mengucapkan \"$a\".")
    }

    private val antonym: QBuilder.() -> Unit = {
        val (a, b) = pick(WordBank.antonyms)
        val flip = rnd.nextBoolean()
        val q = if (flip) b else a
        val c = if (flip) a else b
        val pool = WordBank.antonyms.filter { it.first != a }.flatMap { listOf(it.first, it.second) }
        add("Lawan kata \"$q\" adalah ...", opt(c), pickOthers(pool, 3) { it == c || it == q }.map { opt(it) }, "Lawan kata $q adalah $c.")
    }

    private val synonym: QBuilder.() -> Unit = {
        val (a, b) = pick(WordBank.synonyms)
        val pool = WordBank.synonyms.filter { it.first != a }.flatMap { listOf(it.first, it.second) }
        add("Persamaan kata \"$a\" adalah ...", opt(b), pickOthers(pool, 3) { it == b }.map { opt(it) }, "$a sama artinya dengan $b.")
    }

    private val cloze: QBuilder.() -> Unit = {
        val r = pick(WordBank.clozeSentences)
        add("Lengkapi kalimat:\n${r[0]}", opt(r[1]), r.drop(2).map { opt(it) }, r[0].replace("___", r[1]), speech = r[0].replace("___", "titik titik"))
    }

    private val questionWord: QBuilder.() -> Unit = {
        val r = pick(WordBank.questionWords)
        add("Kata tanya yang tepat:\n${r[0]}", opt(r[1]), pickOthers(WordBank.allQuestionWords, 3) { it == r[1] }.map { opt(it) }, r[0].replace("___", r[1]), speech = r[0].replace("___", "titik titik"))
    }

    private val people = listOf("Budi", "Sari", "Rina", "Dodi", "Ani")
    private val cities = listOf("Jakarta", "Bandung", "Surabaya", "Medan", "Bogor", "Serang")
    private val capital: QBuilder.() -> Unit = {
        when (rnd.nextInt(6)) {
            0 -> {
                val n = pick(people)
                add("Penulisan nama orang yang benar adalah ...", opt(n), listOf(n.lowercase(), n.uppercase().take(2) + n.drop(2), n.first().lowercase() + n.drop(1).uppercase()).map { opt(it) }, "Nama orang diawali huruf kapital: $n.")
            }
            1 -> {
                val n = pick(cities)
                add("Penulisan nama kota yang benar adalah ...", opt(n), listOf(n.lowercase(), n.take(2).uppercase() + n.drop(2), n.dropLast(1) + n.last().uppercase()).map { opt(it) }, "Nama kota diawali huruf kapital: $n.")
            }
            2 -> add("Huruf pertama di awal kalimat ditulis dengan huruf ...", opt("Kapital (besar)"), listOf("Kecil", "Miring", "Angka").map { opt(it) }, "Awal kalimat selalu huruf kapital.")
            3 -> add("Kalimat tanya diakhiri dengan tanda ...", opt("?", speech = "tanda tanya"), listOf(".", "!", ",").map { opt(it) }, "Kalimat tanya memakai tanda tanya (?).")
            4 -> add("Kalimat berita diakhiri dengan tanda ...", opt(".", speech = "tanda titik"), listOf("?", "!", ",").map { opt(it) }, "Kalimat berita memakai tanda titik (.).")
            else -> {
                val s = pick(WordBank.orderSentences)
                val correct = "$s."
                add(
                    "Penulisan kalimat yang benar adalah ...", opt(correct),
                    listOf(s.lowercase() + ".", s, s.replaceFirstChar { it.lowercase() } + "?").map { opt(it) },
                    "Diawali huruf kapital dan diakhiri tanda titik."
                )
            }
        }
    }

    private val daysMonths: QBuilder.() -> Unit = {
        val d = WordBank.daysId
        val m = WordBank.monthsId
        when (rnd.nextInt(5)) {
            0 -> { val i = range(0, 6); add("Hari sesudah ${d[i]} adalah ...", opt(d[(i + 1) % 7]), pickOthers(d, 3) { it == d[(i + 1) % 7] || it == d[i] }.map { opt(it) }, "Sesudah ${d[i]} adalah ${d[(i + 1) % 7]}.") }
            1 -> { val i = range(1, 6); add("Hari sebelum ${d[i]} adalah ...", opt(d[i - 1]), pickOthers(d, 3) { it == d[i - 1] || it == d[i] }.map { opt(it) }, "Sebelum ${d[i]} adalah ${d[i - 1]}.") }
            2 -> { val i = range(0, 10); add("Bulan sesudah ${m[i]} adalah ...", opt(m[i + 1]), pickOthers(m, 3) { it == m[i + 1] || it == m[i] }.map { opt(it) }, "Sesudah ${m[i]} adalah ${m[i + 1]}.") }
            3 -> add("Satu minggu ada berapa hari?", opt("7 hari"), listOf("5 hari", "6 hari", "10 hari").map { opt(it) }, "Senin sampai Minggu = 7 hari.")
            else -> add("Satu tahun ada berapa bulan?", opt("12 bulan"), listOf("10 bulan", "7 bulan", "24 bulan").map { opt(it) }, "Januari sampai Desember = 12 bulan.")
        }
    }

    private val reading: QBuilder.() -> Unit = {
        val r = pick(WordBank.readings)
        add("Bacalah cerita ini:\n\"${r[0]}\"\n\n${r[1]}", opt(r[2]), r.drop(3).map { opt(it) }, "Jawabannya ada di cerita: ${r[2]}.", speech = "${r[0]} ${r[1]}")
    }

    private val orderSentence: QBuilder.() -> Unit = {
        val s = pick(WordBank.orderSentences)
        val parts = s.split(" ")
        val shuffled = parts.map { it.lowercase() }.shuffled(rnd)
        val perms = (1..12).map { parts.shuffled(rnd) }.filter { it != parts }.map { p -> p.joinToString(" ").lowercase().replaceFirstChar { it.uppercase() } + "." }.distinct()
        if (perms.size >= 2) add(
            "Susun kata-kata ini menjadi kalimat yang benar:\n${shuffled.joinToString("  /  ")}",
            opt("$s."), perms.take(3).map { opt(it) }, "Kalimat yang benar: $s.", speech = "Susun kata-kata ini menjadi kalimat yang benar."
        )
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(vowelPick, pictureWord(4))
        2 -> listOf(initialLetter)
        3 -> listOf(pictureWord(8))
        4 -> listOf(lastLetter, initialLetter)
        5 -> listOf(firstSyllable)
        6 -> listOf(joinSyllables)
        7 -> listOf(countSyllables)
        8 -> listOf(missingLetter)
        9 -> listOf(letterCount, missingLetter)
        10 -> listOf(initialLetter, pictureWord(8), firstSyllable, joinSyllables, countSyllables, missingLetter)
        11 -> listOf(scramble)
        12 -> listOf(magic, scramble)
        13 -> listOf(antonym)
        14 -> listOf(antonym, synonym)
        15 -> listOf(cloze)
        16 -> listOf(cloze, joinSyllables)
        17 -> listOf(questionWord)
        18 -> listOf(capital)
        19 -> listOf(daysMonths)
        20 -> listOf(scramble, magic, antonym, cloze, questionWord, capital, daysMonths)
        21 -> listOf(reading)
        22 -> listOf(reading, orderSentence)
        23 -> listOf(orderSentence, cloze)
        24 -> listOf(questionWord, synonym, antonym, capital)
        else -> listOf(reading, orderSentence, cloze, questionWord, antonym, synonym, scramble, capital, daysMonths, missingLetter)
    }
}

// =====================================================================
// BAHASA INGGRIS
// =====================================================================
internal object EngT {
    private const val EN = "en-US"
    private val words get() = WordBank.englishWords
    private fun QBuilder.en(w: String) = opt(w, speech = w, locale = EN)

    private fun inCat(cats: Set<String>) = words.filter { it.category in cats }

    private fun QBuilder.sameCatWrong(w: EnglishWord, n: Int = 3): List<EnglishWord> {
        val same = words.filter { it.category == w.category && it.word != w.word }.shuffled(rnd)
        val rest = words.filter { it.category != w.category }.shuffled(rnd)
        return (same + rest).take(n)
    }

    private fun emojiToWord(cats: Set<String>, ask: String = "What is this?"): QBuilder.() -> Unit = {
        val w = pick(inCat(cats))
        add(
            "$ask\n(Apa bahasa Inggrisnya?)", en(w.word), sameCatWrong(w).map { en(it.word) },
            "${w.emoji} dalam bahasa Inggris adalah \"${w.word}\" (${w.meaning}).",
            emoji1 = w.emoji, count1 = 1, speech = ask, speechLocale = EN
        )
    }

    private val colorOf: QBuilder.() -> Unit = {
        val w = pick(inCat(setOf("color")))
        add(
            "What color is this?\n(Warna apa ini?)", en(w.word), sameCatWrong(w).map { en(it.word) },
            "${w.emoji} = ${w.word} (${w.meaning}).", emoji1 = w.emoji, count1 = 1, speech = "What color is this?", speechLocale = EN
        )
    }

    private fun enToId(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(if (cats == null) words else inCat(cats))
        add(
            "\"${w.word}\" artinya ...", opt(w.meaning), sameCatWrong(w).map { opt(it.meaning) },
            "${w.word} ${w.emoji} artinya ${w.meaning}.", speech = w.word, speechLocale = EN
        )
    }

    private fun idToEn(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(if (cats == null) words else inCat(cats))
        add(
            "Bahasa Inggris dari \"${w.meaning}\" adalah ...", en(w.word), sameCatWrong(w).map { en(it.word) },
            "${w.meaning} ${w.emoji} = ${w.word}."
        )
    }

    private fun numDigitToWord(lo: Int, hi: Int): QBuilder.() -> Unit = {
        val n = range(lo, hi)
        val nums = WordBank.englishNumbers
        add(
            "Angka $n dalam bahasa Inggris adalah ...", en(nums[n]),
            ((lo - 2)..(hi + 2)).filter { it in 0..20 && it != n }.shuffled(rnd).take(3).map { en(nums[it]) },
            "$n = ${nums[n]}."
        )
    }

    private fun numWordToDigit(lo: Int, hi: Int): QBuilder.() -> Unit = {
        val n = range(lo, hi)
        val nums = WordBank.englishNumbers
        add(
            "\"${nums[n]}\" adalah angka ...", opt("$n", speech = angkaKata(n)),
            listOf(n - 1, n + 1, n + 2, n - 2).filter { it in 0..20 && it != n }.shuffled(rnd).take(3).map { opt("$it", speech = angkaKata(it)) },
            "${nums[n]} = $n.", speech = nums[n], speechLocale = EN
        )
    }

    private val howMany: QBuilder.() -> Unit = {
        val w = pick(inCat(setOf("animal", "food")))
        val n = range(2, 10)
        val nums = WordBank.englishNumbers
        add(
            "How many? (Ada berapa?)", en(nums[n]), listOf(n - 1, n + 1, n + 2).filter { it in 1..12 }.map { en(nums[it]) },
            "Ada $n = ${nums[n]}.", type = QuestionType.VISUAL_COUNT, emoji1 = w.emoji, count1 = n,
            speech = "How many?", speechLocale = EN
        )
    }

    private val greetings: QBuilder.() -> Unit = {
        val (q, a) = pick(WordBank.englishGreetings)
        add(q, en(a), pickOthers(WordBank.allEnglishGreetings, 3) { it == a }.map { en(it) }, "Kita berkata \"$a\".")
    }

    private val missingLetter: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.word.length in 3..7 && it.category != "verb" })
        val i = range(0, w.word.length - 1)
        val c = w.word[i].toString()
        val masked = w.word.substring(0, i) + "_" + w.word.substring(i + 1)
        val allW = words.map { it.word }.toSet()
        val wrong = "abcdeghiklmnoprstuy".map { it.toString() }
            .filter { it != c && (w.word.substring(0, i) + it + w.word.substring(i + 1)) !in allW }.shuffled(rnd).take(3)
        add("Complete the word (Lengkapi):\n$masked  ${w.emoji}", opt(c), wrong.map { opt(it) }, "Kata yang benar: ${w.word}.", speech = "Complete the word.", speechLocale = EN)
    }

    private fun QBuilder.misspell(word: String): List<String> {
        val out = LinkedHashSet<String>()
        val vowels = "aeiou"
        var guard = 0
        while (out.size < 3 && guard < 40) {
            guard++
            val i = rnd.nextInt(word.length)
            val m = when (rnd.nextInt(4)) {
                0 -> if (i < word.length - 1) word.substring(0, i) + word[i + 1] + word[i] + word.substring(i + 2) else word + word.last()
                1 -> word.substring(0, i + 1) + word[i] + word.substring(i + 1)
                2 -> if (word.length > 3) word.removeRange(i, i + 1) else word + "e"
                else -> if (word[i] in vowels) word.substring(0, i) + vowels.filter { it != word[i] }.random(rnd) + word.substring(i + 1) else word + "h"
            }
            if (m != word) out.add(m)
        }
        return out.toList()
    }

    private val spelling: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.word.length >= 3 && it.category != "verb" })
        add(
            "Ejaan yang benar untuk gambar ini adalah ...", en(w.word), misspell(w.word).map { opt(it) },
            "Ejaan yang benar: ${w.word}.", emoji1 = w.emoji, count1 = 1
        )
    }

    private val days: QBuilder.() -> Unit = {
        val d = WordBank.englishDays
        val id = WordBank.daysId
        val i = range(0, 6)
        if (rnd.nextBoolean()) add("Bahasa Inggris dari hari \"${id[i]}\" adalah ...", en(d[i]), pickOthers(d, 3) { it == d[i] }.map { en(it) }, "${id[i]} = ${d[i]}.")
        else add("What day comes after ${d[i]}?\n(Hari apa sesudah ${d[i]}?)", en(d[(i + 1) % 7]), pickOthers(d, 3) { it == d[(i + 1) % 7] || it == d[i] }.map { en(it) }, "Sesudah ${d[i]} adalah ${d[(i + 1) % 7]}.", speech = "What day comes after ${d[i]}?", speechLocale = EN)
    }

    private val textEnToId: QBuilder.() -> Unit = {
        val all = WordBank.englishTextWords
        val (w, m) = pick(all)
        add("\"$w\" artinya ...", opt(m), pickOthers(all, 3) { it.first == w }.map { opt(it.second) }, "$w artinya $m.", speech = w, speechLocale = EN)
    }

    private val textIdToEn: QBuilder.() -> Unit = {
        val all = WordBank.englishTextWords
        val (w, m) = pick(all)
        add("Bahasa Inggris dari \"$m\" adalah ...", en(w), pickOthers(all, 3) { it.first == w }.map { en(it.first) }, "$m = $w.")
    }

    private val opposites: QBuilder.() -> Unit = {
        val (a, b) = pick(WordBank.englishOpposites)
        val pool = WordBank.englishOpposites.filter { it.first != a }.flatMap { listOf(it.first, it.second) }
        add("The opposite of \"$a\" is ...\n(Lawan kata \"$a\")", en(b), pickOthers(pool, 3) { it == b }.map { en(it) }, "Lawan kata $a adalah $b.", speech = "The opposite of $a is", speechLocale = EN)
    }

    private val cloze: QBuilder.() -> Unit = {
        val r = pick(WordBank.englishCloze)
        add("Complete the sentence:\n${r[0]}", en(r[1]), r.drop(2).map { en(it) }, r[0].replace("___", r[1]), speech = r[0].replace("___", "blank"), speechLocale = EN)
    }

    private val colorFacts: QBuilder.() -> Unit = {
        val r = pick(WordBank.englishColorFacts)
        val colors = inCat(setOf("color")).map { it.word }
        add(r[0], en(r[1]), pickOthers(colors, 3) { it == r[1] }.map { en(it) }, "Jawabannya ${r[1]}.", speech = r[0], speechLocale = EN)
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(colorOf, enToId(setOf("color")), idToEn(setOf("color")))
        2 -> listOf(numDigitToWord(1, 10), numWordToDigit(1, 10))
        3 -> listOf(emojiToWord(setOf("animal")))
        4 -> listOf(emojiToWord(setOf("food")))
        5 -> listOf(enToId(setOf("color", "animal")))
        6 -> listOf(emojiToWord(setOf("body")))
        7 -> listOf(emojiToWord(setOf("family")))
        8 -> listOf(emojiToWord(setOf("thing", "nature")))
        9 -> listOf(numDigitToWord(11, 20), numWordToDigit(11, 20))
        10 -> (1..9).flatMap { forLevel(it) }
        11 -> listOf(idToEn(setOf("animal", "food", "thing")))
        12 -> listOf(greetings)
        13 -> listOf(howMany)
        14 -> listOf(missingLetter)
        15 -> listOf(spelling)
        16 -> listOf(days)
        17 -> listOf(emojiToWord(setOf("verb"), "What is the action?"), enToId(setOf("verb")))
        18 -> listOf(textEnToId, opposites)
        19 -> listOf(textIdToEn)
        20 -> (11..19).flatMap { forLevel(it) }
        21 -> listOf(cloze)
        22 -> listOf(colorFacts, cloze)
        23 -> listOf(enToId(null), idToEn(null))
        24 -> listOf(spelling, missingLetter, cloze)
        else -> (11..24).flatMap { forLevel(it) }
    }
}

// =====================================================================
// BAHASA ARAB
// =====================================================================
internal object ArabT {
    private const val AR = "ar-SA"
    private val letters get() = WordBank.hijaiyah
    private val words get() = WordBank.arabicWords
    private const val FATHAH = "َ"
    private const val KASRAH = "ِ"
    private const val DHAMMAH = "ُ"
    private const val FATHATAIN = "ً"
    private const val KASRATAIN = "ٍ"
    private const val DHAMMATAIN = "ٌ"

    // Huruf yang namanya mirip tidak dimunculkan bersamaan
    private fun confusing(a: String, b: String) = setOf(a, b) == setOf("Ḥa", "Ha'")

    private fun QBuilder.arOpt(w: ArabicWord) = opt(w.arabic, secondary = w.latin, speech = w.arabic, locale = AR)

    private fun letterName(from: Int, to: Int): QBuilder.() -> Unit = {
        val l = letters[range(from, to)]
        val pool = letters.slice(from..to) + letters
        val wrong = pool.filter { it.name != l.name && !confusing(it.name, l.name) }.distinctBy { it.name }.shuffled(rnd).take(3)
        add("Huruf hijaiyah ini dibaca ...", opt(l.name), wrong.map { opt(it.name) }, "Huruf ${l.char} dibaca ${l.name}.", arabicDisplay = l.char)
    }

    private fun nameToLetter(from: Int, to: Int): QBuilder.() -> Unit = {
        val l = letters[range(from, to)]
        val wrong = letters.filter { it.char != l.char && !confusing(it.name, l.name) }.shuffled(rnd).take(3)
        add("Manakah huruf ${l.name}?", opt(l.char, speech = l.name), wrong.map { opt(it.char, speech = it.name) }, "Huruf ${l.name} ditulis ${l.char}.")
    }

    private fun letterAfter(from: Int, to: Int): QBuilder.() -> Unit = {
        val i = range(from, minOf(to, letters.size - 2))
        val c = letters[i + 1]
        val wrong = letters.filter { it.char != c.char && it.char != letters[i].char }.shuffled(rnd).take(3)
        add(
            "Huruf sesudah ${letters[i].name} adalah ...", opt(c.char, secondary = c.name, speech = c.name),
            wrong.map { opt(it.char, secondary = it.name, speech = it.name) },
            "Sesudah ${letters[i].name} (${letters[i].char}) adalah ${c.name} (${c.char}).", arabicDisplay = letters[i].char
        )
    }

    private val harakatLetters get() = letters.filter { it.name != "Alif" }

    private fun harakat(marks: List<Int>, tanwin: Boolean = false): QBuilder.() -> Unit = {
        val l = pick(harakatLetters)
        val mk = pick(marks) // 0=a 1=i 2=u
        val sym = if (tanwin) listOf(FATHATAIN, KASRATAIN, DHAMMATAIN)[mk] else listOf(FATHAH, KASRAH, DHAMMAH)[mk]
        val ends = if (tanwin) listOf("an", "in", "un") else listOf("a", "i", "u")
        val markName = if (tanwin) listOf("fathatain", "kasratain", "dhammatain")[mk] else listOf("fathah", "kasrah", "dhammah")[mk]
        val correct = l.sound + ends[mk]
        val other = pick(harakatLetters.filter { it.sound != l.sound && !confusing(it.name, l.name) })
        val wrong = ends.filter { it != ends[mk] }.map { l.sound + it } + (other.sound + ends[mk])
        add(
            "Huruf berharakat ini dibaca ...", opt(correct), wrong.map { opt(it) },
            "${l.name} dengan $markName dibaca \"$correct\".", arabicDisplay = l.char + sym
        )
    }

    private val numberWords get() = words.filter { it.category == "number" }

    private fun numberArToMeaning(from: Int, to: Int): QBuilder.() -> Unit = {
        val i = range(from, to)
        val w = numberWords[i - 1]
        add(
            "Angka berapakah ini?", opt("$i", speech = angkaKata(i)),
            (1..10).filter { it != i }.shuffled(rnd).take(3).map { opt("$it", speech = angkaKata(it)) },
            "${w.arabic} (${w.latin}) artinya $i.", arabicDisplay = w.arabic, transliteration = w.latin,
            speech = w.arabic, speechLocale = AR
        )
    }

    private fun numberIdToAr(from: Int, to: Int): QBuilder.() -> Unit = {
        val i = range(from, to)
        val w = numberWords[i - 1]
        add(
            "Bahasa Arab dari angka $i adalah ...", arOpt(w),
            numberWords.filter { it != w }.shuffled(rnd).take(3).map { arOpt(it) },
            "$i dalam bahasa Arab adalah ${w.arabic} (${w.latin})."
        )
    }

    private fun arabicDigit(from: Int, to: Int): QBuilder.() -> Unit = {
        val i = range(from, to)
        add(
            "Angka Arab ini adalah ...", opt("$i", speech = angkaKata(i)),
            (0..10).filter { it != i }.shuffled(rnd).take(3).map { opt("$it", speech = angkaKata(it)) },
            "${WordBank.arabicDigits[i]} adalah angka $i.", arabicDisplay = WordBank.arabicDigits[i]
        )
    }

    private fun cat(cats: Set<String>?) = if (cats == null) words.filter { it.category != "number" } else words.filter { it.category in cats }

    private fun QBuilder.wrongWords(w: ArabicWord): List<ArabicWord> {
        val same = words.filter { it.category == w.category && it != w }.shuffled(rnd)
        val rest = words.filter { it.category != w.category && it.category != "number" }.shuffled(rnd)
        return (same + rest).filter { it.meaning != w.meaning }.take(3)
    }

    private fun arToId(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(cat(cats))
        add(
            "Apa arti kata ini?", opt(w.meaning), wrongWords(w).map { opt(it.meaning) },
            "${w.arabic} (${w.latin}) artinya ${w.meaning} ${w.emoji}.", arabicDisplay = w.arabic, transliteration = w.latin,
            speech = w.arabic, speechLocale = AR
        )
    }

    private fun emojiToAr(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(cat(cats))
        add(
            "Bahasa Arab dari gambar ini adalah ...", arOpt(w), wrongWords(w).map { arOpt(it) },
            "${w.emoji} ${w.meaning} = ${w.arabic} (${w.latin}).", emoji1 = w.emoji, count1 = 1
        )
    }

    private fun idToAr(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(cat(cats))
        add(
            "Bahasa Arab dari \"${w.meaning}\" adalah ...", arOpt(w), wrongWords(w).map { arOpt(it) },
            "${w.meaning} = ${w.arabic} (${w.latin})."
        )
    }

    private val phrases: QBuilder.() -> Unit = {
        if (rnd.nextInt(5) == 0) {
            add(
                "Jika ada yang mengucapkan \"Assalāmu'alaikum\", kita menjawab ...", opt("Wa'alaikumussalām"),
                listOf("Syukran", "Ma'as salāmah", "Shabāḥul khair").map { opt(it) }, "Jawaban salam adalah Wa'alaikumussalām."
            )
        } else {
            val p = pick(WordBank.arabicPhrases)
            add(
                "Apa arti ungkapan ini?", opt(p[2]), pickOthers(WordBank.arabicPhrases, 3) { it[0] == p[0] }.map { opt(it[2]) },
                "${p[1]} artinya ${p[2]}.", arabicDisplay = p[0], transliteration = p[1], speech = p[0], speechLocale = AR
            )
        }
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(letterName(0, 6), nameToLetter(0, 6), letterAfter(0, 6))
        2 -> listOf(letterName(7, 13), nameToLetter(7, 13), letterAfter(7, 13))
        3 -> listOf(letterName(14, 20), nameToLetter(14, 20), letterAfter(14, 20))
        4 -> listOf(letterName(21, 27), nameToLetter(21, 27), letterAfter(20, 26))
        5 -> listOf(letterName(0, 27), nameToLetter(0, 27))
        6 -> listOf(letterAfter(0, 26))
        7 -> listOf(harakat(listOf(0)))
        8 -> listOf(harakat(listOf(1, 2)))
        9 -> listOf(harakat(listOf(0, 1, 2)))
        10 -> listOf(numberArToMeaning(1, 5), numberIdToAr(1, 5), arabicDigit(1, 5))
        11 -> listOf(numberArToMeaning(6, 10), numberIdToAr(6, 10), arabicDigit(6, 10))
        12 -> listOf(arabicDigit(0, 10), numberArToMeaning(1, 10))
        13 -> listOf(arToId(setOf("family")), emojiToAr(setOf("family")), idToAr(setOf("family")))
        14 -> listOf(arToId(setOf("body")), emojiToAr(setOf("body")), idToAr(setOf("body")))
        15 -> listOf(arToId(setOf("color")), emojiToAr(setOf("color")), idToAr(setOf("color")))
        16 -> listOf(arToId(setOf("animal")), emojiToAr(setOf("animal")), idToAr(setOf("animal")))
        17 -> listOf(arToId(setOf("fruit")), emojiToAr(setOf("fruit")), idToAr(setOf("fruit")))
        18 -> listOf(arToId(setOf("school")), emojiToAr(setOf("school")), idToAr(setOf("school")))
        19 -> listOf(arToId(setOf("house", "nature")), emojiToAr(setOf("house", "nature")), idToAr(setOf("house", "nature")))
        20 -> listOf(emojiToAr(null))
        21 -> listOf(idToAr(null))
        22 -> listOf(phrases)
        23 -> listOf(harakat(listOf(0, 1, 2), tanwin = true))
        24 -> listOf(arToId(null), emojiToAr(null), idToAr(null))
        else -> listOf(letterName(0, 27), harakat(listOf(0, 1, 2)), arToId(null), emojiToAr(null), idToAr(null), phrases, harakat(listOf(0, 1, 2), true), numberArToMeaning(1, 10))
    }
}

// =====================================================================
// PKN PANCASILA
// =====================================================================
internal object PknT {
    private val sila get() = WordBank.sila
    private fun lambang(r: List<String>) = "${r[3]} ${r[2]}"

    private val silaSymbol: QBuilder.() -> Unit = {
        val r = pick(sila)
        add("Lambang sila ke-${r[0]} Pancasila adalah ...", opt(lambang(r)), sila.filter { it != r }.shuffled(rnd).take(3).map { opt(lambang(it)) }, "Sila ke-${r[0]} dilambangkan ${r[2]}.")
    }

    private val symbolToSila: QBuilder.() -> Unit = {
        val r = pick(sila)
        add("${lambang(r)} adalah lambang sila ke ...", opt("Sila ke-${r[0]}"), sila.filter { it != r }.shuffled(rnd).take(3).map { opt("Sila ke-${it[0]}") }, "${r[2]} adalah lambang sila ke-${r[0]}.")
    }

    private val silaText: QBuilder.() -> Unit = {
        val r = pick(sila)
        add("Bunyi sila ke-${r[0]} Pancasila adalah ...", opt(r[1]), sila.filter { it != r }.shuffled(rnd).take(3).map { opt(it[1]) }, "Sila ke-${r[0]}: ${r[1]}.")
    }

    private val textToSila: QBuilder.() -> Unit = {
        val r = pick(sila)
        add("\"${r[1]}\" adalah bunyi sila ke ...", opt("Sila ke-${r[0]}"), sila.filter { it != r }.shuffled(rnd).take(3).map { opt("Sila ke-${it[0]}") }, "Itu bunyi sila ke-${r[0]}.")
    }

    private val practiceToSila: QBuilder.() -> Unit = {
        val p = pick(WordBank.silaPractice)
        add(
            "\"${p[1]}\" adalah contoh pengamalan Pancasila sila ke ...", opt("Sila ke-${p[0]}"),
            (1..5).filter { "$it" != p[0] }.shuffled(rnd).take(3).map { opt("Sila ke-$it") },
            "Perilaku ini sesuai sila ke-${p[0]}."
        )
    }

    private val silaToPractice: QBuilder.() -> Unit = {
        val p = pick(WordBank.silaPractice)
        val wrong = WordBank.silaPractice.filter { it[0] != p[0] }.shuffled(rnd).distinctBy { it[0] }.take(3).map { opt(it[1]) }
        add("Contoh pengamalan sila ke-${p[0]} adalah ...", opt(p[1]), wrong, "\"${p[1]}\" sesuai sila ke-${p[0]}.")
    }

    private val deedTF: QBuilder.() -> Unit = {
        val good = rnd.nextBoolean()
        val d = if (good) pick(WordBank.goodDeeds) else pick(WordBank.badDeeds)
        val t = opt("Benar ✅", speech = "Benar")
        val f = opt("Salah ❌", speech = "Salah")
        add(
            "Benar atau salah?\n\"$d\" adalah sikap yang baik.", if (good) t else f, listOf(if (good) f else t),
            if (good) "Benar! $d adalah sikap terpuji." else "Salah. $d adalah sikap yang tidak baik.",
            type = QuestionType.TRUE_FALSE
        )
    }

    private val pickGood: QBuilder.() -> Unit = {
        val c = pick(WordBank.goodDeeds)
        add("Manakah sikap yang baik?", opt(c), WordBank.badDeeds.shuffled(rnd).take(3).map { opt(it) }, "$c adalah sikap terpuji.")
    }

    private val pickBad: QBuilder.() -> Unit = {
        val c = pick(WordBank.badDeeds)
        add("Manakah yang TIDAK boleh dilakukan?", opt(c), WordBank.goodDeeds.shuffled(rnd).take(3).map { opt(it) }, "$c tidak boleh dilakukan.")
    }

    private fun situation(indices: IntRange? = null): QBuilder.() -> Unit = {
        val all = WordBank.situations
        val r = if (indices == null) pick(all) else pick(all.slice(indices.first..minOf(indices.last, all.lastIndex)))
        add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Sikap yang tepat: ${r[1]}.")
    }

    private fun facts(indices: List<Int>): QBuilder.() -> Unit = {
        val all = WordBank.pknFacts
        val r = all[pick(indices.filter { it in all.indices })]
        add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Jawabannya: ${r[1]}.")
    }

    private val symbols = (0..9).toList()
    private val worship = listOf(12, 13, 14, 15, 16, 24)
    private val rights = (17..21).toList()

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(deedTF)
        2 -> listOf(silaSymbol, symbolToSila, deedTF)
        3 -> listOf(situation(0..6), deedTF)
        4 -> listOf(symbolToSila, pickGood)
        5 -> listOf(pickGood)
        6 -> listOf(pickBad)
        7 -> listOf(facts(symbols), silaSymbol)
        8 -> listOf(silaText, textToSila, facts(symbols))
        9 -> listOf(situation(7..15), facts(listOf(22, 23)), deedTF)
        10 -> listOf(deedTF, silaSymbol, symbolToSila, pickGood, pickBad, facts(symbols))
        11 -> listOf(silaToPractice)
        12 -> listOf(situation())
        13 -> listOf(pickGood, pickBad)
        14 -> listOf(pickBad, deedTF)
        15 -> listOf(facts(rights), pickGood)
        16 -> listOf(facts(worship), symbolToSila)
        17 -> listOf(facts((4..9).toList()), silaText)
        18 -> listOf(facts(listOf(10, 11)), silaToPractice, practiceToSila)
        19 -> listOf(practiceToSila)
        20 -> (11..19).flatMap { forLevel(it) }
        21 -> listOf(situation())
        22 -> listOf(facts(rights + listOf(22, 23)), pickBad)
        23 -> listOf(facts(symbols), silaText, textToSila)
        24 -> listOf(practiceToSila, silaToPractice, situation())
        else -> listOf(situation(), facts((0..24).toList()), practiceToSila, silaToPractice, silaText, pickGood, pickBad)
    }
}
