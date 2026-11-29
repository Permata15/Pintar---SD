package com.example.domain

// =====================================================================
// BAHASA JERMAN KIDS
// =====================================================================
internal object GermanT {
    private const val DE = "de-DE"
    private val words get() = GermanBank.words
    private fun QBuilder.de(w: String) = opt(w, speech = w, locale = DE)
    private fun inCat(cats: Set<String>) = words.filter { it.category in cats }

    private fun QBuilder.sameCatWrong(w: GermanWord, n: Int = 3): List<GermanWord> {
        val same = words.filter { it.category == w.category && it.word != w.word }.shuffled(rnd)
        val rest = words.filter { it.category != w.category }.shuffled(rnd)
        return (same + rest).filter { it.meaning != w.meaning }.take(n)
    }

    private fun emojiToWord(cats: Set<String>, ask: String = "Was ist das?"): QBuilder.() -> Unit = {
        val w = pick(inCat(cats))
        add(
            "$ask\n(Apa bahasa Jermannya?)", de(w.word), sameCatWrong(w).map { de(it.word) },
            "${w.emoji} dalam bahasa Jerman: \"${w.word}\" (${w.meaning}).",
            emoji1 = w.emoji, count1 = 1, speech = ask, speechLocale = DE
        )
    }

    private val colorOf: QBuilder.() -> Unit = {
        val w = pick(inCat(setOf("color")))
        add(
            "Welche Farbe ist das?\n(Warna apa ini?)", de(w.word), sameCatWrong(w).map { de(it.word) },
            "${w.emoji} = ${w.word} (${w.meaning}).", emoji1 = w.emoji, count1 = 1,
            speech = "Welche Farbe ist das?", speechLocale = DE
        )
    }

    private fun deToId(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(if (cats == null) words else inCat(cats))
        add(
            "\"${w.word}\" artinya ...", opt(w.meaning), sameCatWrong(w).map { opt(it.meaning) },
            "${w.word} ${w.emoji} artinya ${w.meaning}.", speech = w.word, speechLocale = DE
        )
    }

    private fun idToDe(cats: Set<String>?): QBuilder.() -> Unit = {
        val w = pick(if (cats == null) words else inCat(cats))
        add(
            "Bahasa Jerman dari \"${w.meaning}\" adalah ...", de(w.word), sameCatWrong(w).map { de(it.word) },
            "${w.meaning} ${w.emoji} = ${w.word}."
        )
    }

    private fun digitToWord(lo: Int, hi: Int): QBuilder.() -> Unit = {
        val n = range(lo, hi)
        val nums = GermanBank.numbers
        add(
            "Angka $n dalam bahasa Jerman adalah ...", de(nums[n]),
            ((lo - 2)..(hi + 2)).filter { it in 0..20 && it != n }.shuffled(rnd).take(3).map { de(nums[it]) },
            "$n = ${nums[n]}."
        )
    }

    private fun wordToDigit(lo: Int, hi: Int): QBuilder.() -> Unit = {
        val n = range(lo, hi)
        val nums = GermanBank.numbers
        add(
            "\"${nums[n]}\" adalah angka ...", opt("$n", speech = angkaKata(n)),
            listOf(n - 1, n + 1, n + 2, n - 2).filter { it in 0..20 && it != n }.shuffled(rnd).take(3).map { opt("$it", speech = angkaKata(it)) },
            "${nums[n]} = $n.", speech = nums[n], speechLocale = DE
        )
    }

    private val howMany: QBuilder.() -> Unit = {
        val w = pick(inCat(setOf("animal", "food")))
        val n = range(2, 10)
        val nums = GermanBank.numbers
        add(
            "Wie viele? (Ada berapa?)", de(nums[n]), listOf(n - 1, n + 1, n + 2).filter { it in 1..12 }.map { de(nums[it]) },
            "Ada $n = ${nums[n]}.", type = QuestionType.VISUAL_COUNT, emoji1 = w.emoji, count1 = n,
            speech = "Wie viele?", speechLocale = DE
        )
    }

    private val greetings: QBuilder.() -> Unit = {
        val (q, a) = pick(GermanBank.greetings)
        add(q, de(a), pickOthers(GermanBank.allGreetings, 3) { it == a }.map { de(it) }, "Dalam bahasa Jerman: \"$a\".")
    }

    private val article: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.article != null })
        val art = w.article!!
        add(
            "Artikel yang tepat:\n___ ${w.bare}  ${w.emoji}", de(art), listOf("der", "die", "das").filter { it != art }.map { de(it) },
            "Yang benar: \"${w.word}\" (${w.meaning}).", speech = w.bare, speechLocale = DE
        )
    }

    private val days: QBuilder.() -> Unit = {
        val d = GermanBank.days
        val id = WordBank.daysId
        val i = range(0, 6)
        if (rnd.nextBoolean()) add("Bahasa Jerman dari hari \"${id[i]}\" adalah ...", de(d[i]), pickOthers(d, 3) { it == d[i] }.map { de(it) }, "${id[i]} = ${d[i]}.")
        else add("Welcher Tag kommt nach ${d[i]}?\n(Hari apa sesudah ${d[i]}?)", de(d[(i + 1) % 7]), pickOthers(d, 3) { it == d[(i + 1) % 7] || it == d[i] }.map { de(it) }, "Sesudah ${d[i]} adalah ${d[(i + 1) % 7]}.", speech = "Welcher Tag kommt nach ${d[i]}?", speechLocale = DE)
    }

    private val months: QBuilder.() -> Unit = {
        val m = GermanBank.months
        val id = WordBank.monthsId
        val i = range(0, 10)
        if (rnd.nextBoolean()) add("Bahasa Jerman dari bulan \"${id[i]}\" adalah ...", de(m[i]), pickOthers(m, 3) { it == m[i] }.map { de(it) }, "${id[i]} = ${m[i]}.")
        else add("Bulan sesudah ${m[i]} adalah ...", de(m[i + 1]), pickOthers(m, 3) { it == m[i + 1] || it == m[i] }.map { de(it) }, "Sesudah ${m[i]} adalah ${m[i + 1]}.")
    }

    private val opposites: QBuilder.() -> Unit = {
        val (a, b) = pick(GermanBank.opposites)
        val flip = rnd.nextBoolean()
        val q = if (flip) b else a
        val c = if (flip) a else b
        val pool = GermanBank.opposites.filter { it.first != a }.flatMap { listOf(it.first, it.second) }
        add(
            "Das Gegenteil von \"$q\" ist ...\n(Lawan kata \"$q\" = ${GermanBank.adjectiveMeaning[q]})", de(c),
            pickOthers(pool, 3) { it == c || it == q }.map { de(it) },
            "Lawan kata $q (${GermanBank.adjectiveMeaning[q]}) adalah $c (${GermanBank.adjectiveMeaning[c]}).",
            speech = "Das Gegenteil von $q", speechLocale = DE
        )
    }

    private val missingLetter: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.bare.length in 3..7 && it.category != "verb" && !it.bare.contains("-") })
        val word = w.bare
        val i = range(1, word.length - 1)
        val c = word[i].toString()
        val masked = word.substring(0, i) + "_" + word.substring(i + 1)
        val allW = words.map { it.bare }.toSet()
        val wrong = "abdeghiklmnorstuä".map { it.toString() }
            .filter { it != c.lowercase() && (word.substring(0, i) + it + word.substring(i + 1)) !in allW }.shuffled(rnd).take(3)
        add("Lengkapi kata Jerman ini:\n$masked  ${w.emoji}", opt(c), wrong.map { opt(it) }, "Kata yang benar: ${w.word}.", speech = "Lengkapi kata ini.")
    }

    private fun QBuilder.misspell(word: String): List<String> {
        val out = LinkedHashSet<String>()
        val vowels = "aeiou"
        var guard = 0
        while (out.size < 3 && guard < 40) {
            guard++
            val i = rnd.nextInt(1, word.length)
            val m = when (rnd.nextInt(3)) {
                0 -> if (i < word.length - 1) word.substring(0, i) + word[i + 1] + word[i] + word.substring(i + 2) else word + "e"
                1 -> word.substring(0, i + 1) + word[i] + word.substring(i + 1)
                else -> if (word[i] in vowels) word.substring(0, i) + vowels.filter { it != word[i] }.random(rnd) + word.substring(i + 1) else word.removeRange(i, i + 1)
            }
            if (m != word && m.isNotEmpty()) out.add(m)
        }
        return out.toList()
    }

    private val spelling: QBuilder.() -> Unit = {
        val w = pick(words.filter { it.bare.length >= 3 && it.category != "verb" && it.category != "color" && !it.bare.contains("-") })
        add(
            "Ejaan bahasa Jerman yang benar untuk gambar ini adalah ...", de(w.bare), misspell(w.bare).map { opt(it) },
            "Ejaan yang benar: ${w.word}.", emoji1 = w.emoji, count1 = 1
        )
    }

    private val cloze: QBuilder.() -> Unit = {
        val r = pick(GermanBank.cloze)
        add("Lengkapi kalimat:\n${r[0]}", de(r[1]), r.drop(2).map { de(it) }, r[0].substringBefore(" (").replace("___", r[1]), speech = r[0].substringBefore(" (").replace("___", "..."), speechLocale = DE)
    }

    private val colorFacts: QBuilder.() -> Unit = {
        val r = pick(GermanBank.colorFacts)
        val colors = inCat(setOf("color")).map { it.word }
        add(r[0], de(r[1]), pickOthers(colors, 3) { it == r[1] }.map { de(it) }, "Jawabannya ${r[1]}.", speech = r[0], speechLocale = DE)
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(colorOf, deToId(setOf("color")), idToDe(setOf("color")))
        2 -> listOf(digitToWord(1, 10), wordToDigit(1, 10))
        3 -> listOf(greetings)
        4 -> listOf(emojiToWord(setOf("animal")))
        5 -> listOf(emojiToWord(setOf("food")))
        6 -> listOf(deToId(setOf("color", "animal")))
        7 -> listOf(emojiToWord(setOf("body")), deToId(setOf("body")))
        8 -> listOf(emojiToWord(setOf("family")), deToId(setOf("family")))
        9 -> listOf(digitToWord(11, 20), wordToDigit(11, 20))
        10 -> (1..9).flatMap { forLevel(it) }
        11 -> listOf(emojiToWord(setOf("thing", "nature")))
        12 -> listOf(emojiToWord(setOf("clothes")), deToId(setOf("clothes")))
        13 -> listOf(howMany)
        14 -> listOf(idToDe(setOf("animal", "food", "thing")))
        15 -> listOf(article)
        16 -> listOf(days)
        17 -> listOf(emojiToWord(setOf("verb"), "Was macht er/sie?"), deToId(setOf("verb")))
        18 -> listOf(opposites)
        19 -> listOf(months)
        20 -> (11..19).flatMap { forLevel(it) }
        21 -> listOf(missingLetter)
        22 -> listOf(spelling)
        23 -> listOf(cloze)
        24 -> listOf(colorFacts, cloze, article)
        else -> (11..24).flatMap { forLevel(it) }
    }
}

// =====================================================================
// PENDIDIKAN AGAMA ISLAM
// =====================================================================
internal object IslamT {
    private const val AR = "ar-SA"

    private val ordinals = listOf("pertama", "kedua", "ketiga", "keempat", "kelima", "keenam")

    private val thayyibahMeaning: QBuilder.() -> Unit = {
        val t = pick(IslamBank.thayyibah)
        add(
            "Apa arti kalimat ini?", opt(t[2]), pickOthers(IslamBank.thayyibah, 3) { it[0] == t[0] }.map { opt(it[2]) },
            "${t[1]} artinya \"${t[2]}\". Diucapkan: ${t[3].lowercase()}.",
            arabicDisplay = t[0], transliteration = t[1], speech = t[0], speechLocale = AR
        )
    }

    private val thayyibahWhen: QBuilder.() -> Unit = {
        val t = pick(IslamBank.thayyibah)
        add(
            "Kapan kita mengucapkan kalimat ini?", opt(t[3]), pickOthers(IslamBank.thayyibah, 3) { it[0] == t[0] }.map { opt(it[3]) },
            "${t[1]} (${t[2]}) diucapkan ${t[3].lowercase()}.",
            arabicDisplay = t[0], transliteration = t[1], speech = t[0], speechLocale = AR
        )
    }

    private val situation: QBuilder.() -> Unit = {
        val r = pick(IslamBank.thayyibahSituations)
        add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Kita mengucapkan \"${r[1]}\".")
    }

    private fun ordered(list: List<String>, name: String): QBuilder.() -> Unit = {
        when (rnd.nextInt(3)) {
            0 -> {
                val i = range(0, list.lastIndex)
                add("$name yang ${ordinals[i]} adalah ...", opt(list[i]), pickOthers(list, 3) { it == list[i] }.map { opt(it) }, "$name ${ordinals[i]}: ${list[i]}.")
            }
            1 -> {
                val i = range(0, list.lastIndex)
                add(
                    "\"${list[i]}\" adalah $name yang ke ...", opt("${i + 1}"),
                    list.indices.filter { it != i }.shuffled(rnd).take(3).map { opt("${it + 1}") },
                    "${list[i]} adalah $name ke-${i + 1}."
                )
            }
            else -> {
                val n = list.size
                add("$name ada berapa?", opt("$n"), listOf(n - 1, n + 1, n + 2).map { opt("$it") }, "$name ada $n.")
            }
        }
    }

    private val doaName: QBuilder.() -> Unit = {
        val d = pick(IslamBank.doa)
        add(
            "Bacaan ini adalah ...\n\"${d[1]}\"", opt(d[0]), pickOthers(IslamBank.doa, 3) { it[0] == d[0] }.map { opt(it[0]) },
            "${d[0]}. Artinya: ${d[2]}.", speech = d[1]
        )
    }

    private val doaMeaning: QBuilder.() -> Unit = {
        val d = pick(IslamBank.doa)
        add(
            "Arti dari ${d[0].lowercase()} adalah ...", opt(d[2]), pickOthers(IslamBank.doa, 3) { it[0] == d[0] }.map { opt(it[2]) },
            "${d[1]}"
        )
    }

    private val doaReading: QBuilder.() -> Unit = {
        val d = pick(IslamBank.doa)
        add(
            "Bacaan ${d[0].lowercase()} adalah ...", opt(d[1]), pickOthers(IslamBank.doa, 3) { it[0] == d[0] }.map { opt(it[1]) },
            "Artinya: ${d[2]}."
        )
    }

    private val adabTF: QBuilder.() -> Unit = {
        val good = rnd.nextBoolean()
        val d = if (good) pick(IslamBank.goodAdab) else pick(IslamBank.badAdab)
        val t = opt("Benar ✅", speech = "Benar")
        val f = opt("Salah ❌", speech = "Salah")
        add(
            "Benar atau salah?\n\"$d\" adalah akhlak terpuji.", if (good) t else f, listOf(if (good) f else t),
            if (good) "Benar! $d termasuk akhlak terpuji." else "Salah. $d termasuk akhlak tercela, sebaiknya dihindari.",
            type = QuestionType.TRUE_FALSE
        )
    }

    private val pickGood: QBuilder.() -> Unit = {
        val c = pick(IslamBank.goodAdab)
        add("Manakah akhlak terpuji?", opt(c), IslamBank.badAdab.shuffled(rnd).take(3).map { opt(it) }, "$c adalah akhlak terpuji yang disukai Allah.")
    }

    private val wudhu: QBuilder.() -> Unit = {
        val list = IslamBank.rukunWudhu
        if (rnd.nextBoolean()) {
            val i = range(0, list.lastIndex - 1)
            add("Dalam rukun wudhu, sesudah \"${list[i]}\" adalah ...", opt(list[i + 1]), pickOthers(list, 3) { it == list[i + 1] || it == list[i] }.map { opt(it) }, "Urutan wudhu: ${list.joinToString(" → ")}.")
        } else ordered(list, "Rukun wudhu").invoke(this)
    }

    private val shalat: QBuilder.() -> Unit = {
        val s = pick(IslamBank.shalat)
        when (rnd.nextInt(3)) {
            0 -> add("Shalat ${s[0]} terdiri dari ... rakaat.", opt("${s[1]} rakaat"), listOf(2, 3, 4, 5).filter { "$it" != s[1] }.map { opt("$it rakaat") }, "Shalat ${s[0]} ada ${s[1]} rakaat.")
            1 -> add("Shalat yang dikerjakan ${s[2].lowercase()} adalah ...", opt(s[0]), pickOthers(IslamBank.shalat, 3) { it[0] == s[0] }.map { opt(it[0]) }, "${s[2]} kita shalat ${s[0]}.")
            else -> {
                val match = IslamBank.shalat.filter { it[1] == s[1] }.map { it[0] }
                val wrong = IslamBank.shalat.filter { it[1] != s[1] }.map { it[0] }
                add("Shalat wajib yang jumlahnya ${s[1]} rakaat adalah ...", opt(s[0]), wrong.shuffled(rnd).take(3).map { opt(it) }, "${match.joinToString(", ")} masing-masing ${s[1]} rakaat.")
            }
        }
    }

    private val asmaul: QBuilder.() -> Unit = {
        val (n, m) = pick(IslamBank.asmaulHusna)
        if (rnd.nextBoolean()) add("Asmaul Husna \"$n\" artinya ...", opt(m), pickOthers(IslamBank.asmaulHusna, 3) { it.first == n }.map { opt(it.second) }, "$n artinya Allah $m.")
        else add("Allah $m. Asmaul Husnanya adalah ...", opt(n), pickOthers(IslamBank.asmaulHusna, 3) { it.first == n }.map { opt(it.first) }, "$m = $n.")
    }

    private val malaikat: QBuilder.() -> Unit = {
        val (n, t) = pick(IslamBank.malaikat)
        if (rnd.nextBoolean()) add("Tugas malaikat $n adalah ...", opt(t), pickOthers(IslamBank.malaikat, 3) { it.first == n }.map { opt(it.second) }, "Malaikat $n bertugas ${t.lowercase()}.")
        else add("Malaikat yang bertugas ${t.lowercase()} adalah ...", opt(n), pickOthers(IslamBank.malaikat, 3) { it.first == n }.map { opt(it.first) }, "Dia adalah malaikat $n.")
    }

    private val kitab: QBuilder.() -> Unit = {
        val (k, r) = pick(IslamBank.kitab)
        if (rnd.nextBoolean()) add("Kitab $k diturunkan kepada ...", opt(r), IslamBank.kitab.filter { it.first != k }.map { opt(it.second) }, "Kitab $k diturunkan kepada $r.")
        else add("Kitab yang diturunkan kepada $r adalah ...", opt(k), IslamBank.kitab.filter { it.first != k }.map { opt(it.first) }, "$r menerima kitab $k.")
    }

    private fun facts(vararg topics: String): QBuilder.() -> Unit = {
        val pool = IslamBank.factsOf(*topics)
        val r = pick(pool)
        add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Jawabannya: ${r[1]}.")
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(thayyibahMeaning, situation)
        2 -> listOf(ordered(IslamBank.rukunIslam, "Rukun Islam"))
        3 -> listOf(ordered(IslamBank.rukunIman, "Rukun Iman"))
        4 -> listOf(doaName)
        5 -> listOf(adabTF, pickGood)
        6 -> listOf(wudhu)
        7 -> listOf(shalat)
        8 -> listOf(asmaul)
        9 -> listOf(malaikat)
        10 -> (1..9).flatMap { forLevel(it) }
        11 -> listOf(kitab, facts("quran"))
        12 -> listOf(facts("nabi"))
        13 -> listOf(facts("muhammad"))
        14 -> listOf(facts("quran"))
        15 -> listOf(facts("quran", "nabi"))
        16 -> listOf(facts("puasa"))
        17 -> listOf(facts("puasa", "ibadah"))
        18 -> listOf(facts("akhlak"), adabTF)
        19 -> listOf(doaReading, doaMeaning)
        20 -> (11..19).flatMap { forLevel(it) }
        21 -> listOf(situation, thayyibahWhen)
        22 -> listOf(asmaul, thayyibahWhen)
        23 -> listOf(malaikat, kitab, ordered(IslamBank.rukunIman, "Rukun Iman"))
        24 -> listOf(facts("ibadah"), shalat, wudhu)
        else -> (11..24).flatMap { forLevel(it) }
    }
}
