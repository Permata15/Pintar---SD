package com.example.domain

// =====================================================================
// SAINS (IPA) KELAS 1-6
// =====================================================================
internal object ScienceT {
    private val animals get() = ScienceBank.animals

    val topics = listOf(
        "Panca indra (Kelas 1)", "Merawat tubuh (Kelas 1)", "Hewan di sekitar kita (Kelas 1)", "Siang, malam & cuaca (Kelas 1)",
        "Wujud benda (Kelas 2)", "Bagian tumbuhan (Kelas 2)", "Cuaca & tempat hidup hewan (Kelas 2)", "Gerak & tempat hidup hewan (Kelas 2)",
        "Ciri makhluk hidup (Kelas 3)", "Perubahan wujud benda (Kelas 3)", "Energi & perubahannya (Kelas 3)", "Gaya & gerak (Kelas 3)",
        "Tumbuhan & fotosintesis (Kelas 4)", "Makanan hewan & rantai makanan (Kelas 4)", "Bunyi & cahaya (Kelas 4)", "Daur hidup & siklus air (Kelas 4)",
        "Sistem pernapasan (Kelas 5)", "Sistem pencernaan (Kelas 5)", "Peredaran darah & organ tubuh (Kelas 5)", "Kalor & perpindahannya (Kelas 5)",
        "Tata surya (Kelas 6)", "Bumi, bulan & gerhana (Kelas 6)", "Listrik & magnet (Kelas 6)", "Perkembangbiakan & adaptasi (Kelas 6)",
        "Juara Sains"
    )

    private fun QBuilder.others(all: List<String>, correct: String, n: Int = 3) = all.filter { it != correct }.distinct().shuffled(rnd).take(n).map { opt(it) }

    private fun animalProp(prop: String): QBuilder.() -> Unit = {
        val pool = animals.filter {
            when (prop) { "cover" -> it.cover != "-"; else -> true }
        }
        val a = pick(pool)
        val label = "${a.emoji} ${a.name}"
        when (prop) {
            "diet" -> add("$label termasuk hewan ...", opt(a.diet.replaceFirstChar { it.uppercase() }),
                others(listOf("Herbivora", "Karnivora", "Omnivora"), a.diet.replaceFirstChar { it.uppercase() }),
                "${a.name} memakan ${a.food}, jadi termasuk ${a.diet}.")
            "breed" -> add("$label berkembang biak dengan cara ...", opt(a.breed.replaceFirstChar { it.uppercase() }),
                others(listOf("Bertelur", "Melahirkan", "Membelah diri", "Bertunas"), a.breed.replaceFirstChar { it.uppercase() }),
                "${a.name} berkembang biak dengan ${a.breed}.")
            "breathe" -> add("$label bernapas dengan ...", opt(a.breathe.replaceFirstChar { it.uppercase() }),
                others(listOf("Paru-paru", "Insang", "Trakea", "Kulit dan paru-paru"), a.breathe.replaceFirstChar { it.uppercase() }),
                "${a.name} bernapas dengan ${a.breathe}.")
            "habitat" -> add("Tempat hidup $label adalah di ...", opt(a.habitat.replaceFirstChar { it.uppercase() }),
                others(listOf("Darat", "Air", "Udara", "Darat dan air"), a.habitat.replaceFirstChar { it.uppercase() }),
                "${a.name} hidup di ${a.habitat}.")
            "cover" -> add("Tubuh $label ditutupi oleh ...", opt(a.cover.replaceFirstChar { it.uppercase() }),
                others(listOf("Bulu", "Rambut", "Sisik", "Cangkang", "Kulit lembap"), a.cover.replaceFirstChar { it.uppercase() }),
                "Tubuh ${a.name} ditutupi ${a.cover}.")
            "move" -> add("$label bergerak dengan cara ...", opt(a.move.replaceFirstChar { it.uppercase() }),
                others(listOf("Berjalan", "Terbang", "Berenang", "Melata", "Melompat", "Memanjat"), a.move.replaceFirstChar { it.uppercase() }),
                "${a.name} bergerak dengan ${a.move}.")
            else -> {
                val wrongFoods = animals.filter { it.diet != a.diet }.map { it.food }
                add("Makanan utama $label adalah ...", opt(a.food.replaceFirstChar { it.uppercase() }),
                    others(wrongFoods.map { it.replaceFirstChar { c -> c.uppercase() } }, a.food.replaceFirstChar { it.uppercase() }),
                    "${a.name} memakan ${a.food}.")
            }
        }
    }

    private fun pickAnimal(label: String, test: (AnimalFact) -> Boolean): QBuilder.() -> Unit = {
        val yes = animals.filter(test)
        val no = animals.filterNot(test)
        if (yes.isNotEmpty() && no.size >= 3) {
            val c = pick(yes)
            add("Manakah hewan yang $label?", opt("${c.emoji} ${c.name}"), no.shuffled(rnd).take(3).map { opt("${it.emoji} ${it.name}") },
                "${c.name} adalah hewan yang $label.")
        }
    }

    private val senses: QBuilder.() -> Unit = {
        val s = pick(ScienceBank.senses)
        val all = ScienceBank.senses
        when (rnd.nextInt(4)) {
            0 -> add("${s[1]} ${s[0]} adalah ...", opt(s[2].replaceFirstChar { it.uppercase() }), others(all.map { it[2].replaceFirstChar { c -> c.uppercase() } }, s[2].replaceFirstChar { it.uppercase() }), "${s[0]} adalah ${s[2]}.")
            1 -> add("${s[0]} berfungsi untuk ...", opt(s[3].replaceFirstChar { it.uppercase() }), others(all.map { it[3].replaceFirstChar { c -> c.uppercase() } }, s[3].replaceFirstChar { it.uppercase() }), "${s[0]} digunakan untuk ${s[3]}.")
            2 -> add("Indra yang disebut ${s[2]} adalah ...", opt("${s[1]} ${s[0]}"), all.filter { it != s }.shuffled(rnd).take(3).map { opt("${it[1]} ${it[0]}") }, "${s[2].replaceFirstChar { it.uppercase() }} adalah ${s[0].lowercase()}.")
            else -> {
                val (act, organ) = pick(ScienceBank.senseSituations)
                add("$act menggunakan indra ...", opt(organ), others(all.map { it[0] }, organ), "$act menggunakan ${organ.lowercase()}.")
            }
        }
    }

    private val habits: QBuilder.() -> Unit = {
        val good = rnd.nextBoolean()
        when (rnd.nextInt(3)) {
            0 -> {
                val d = if (good) pick(ScienceBank.healthyHabits) else pick(ScienceBank.unhealthyHabits)
                val t = opt("Benar ✅", speech = "Benar")
                val f = opt("Salah ❌", speech = "Salah")
                add("Benar atau salah?\n\"$d\" adalah kebiasaan sehat.", if (good) t else f, listOf(if (good) f else t),
                    if (good) "Benar! $d membuat tubuh sehat." else "Salah. $d tidak baik untuk kesehatan.", type = QuestionType.TRUE_FALSE)
            }
            1 -> {
                val c = pick(ScienceBank.healthyHabits)
                add("Manakah kebiasaan yang sehat?", opt(c), ScienceBank.unhealthyHabits.shuffled(rnd).take(3).map { opt(it) }, "$c adalah kebiasaan sehat.")
            }
            else -> {
                val c = pick(ScienceBank.unhealthyHabits)
                add("Manakah kebiasaan yang TIDAK sehat?", opt(c), ScienceBank.healthyHabits.shuffled(rnd).take(3).map { opt(it) }, "$c sebaiknya dihindari.")
            }
        }
    }

    private val matter: QBuilder.() -> Unit = {
        val m = pick(ScienceBank.matter)
        when (rnd.nextInt(3)) {
            0 -> add("${m[1]} ${m[0]} berwujud ...", opt("Benda ${m[2]}"), others(listOf("Benda padat", "Benda cair", "Benda gas"), "Benda ${m[2]}"), "${m[0]} adalah benda ${m[2]}.")
            1 -> {
                val c = pick(ScienceBank.matter.filter { it[2] == m[2] })
                add("Manakah yang termasuk benda ${m[2]}?", opt("${c[1]} ${c[0]}"), ScienceBank.matter.filter { it[2] != m[2] }.shuffled(rnd).take(3).map { opt("${it[1]} ${it[0]}") }, "${c[0]} termasuk benda ${m[2]}.")
            }
            else -> {
                val q = listOf(
                    "Benda yang bentuknya selalu tetap adalah benda ..." to "Padat",
                    "Benda yang bentuknya mengikuti wadahnya adalah benda ..." to "Cair",
                    "Benda yang memenuhi seluruh ruangan dan tidak terlihat adalah benda ..." to "Gas",
                    "Permukaan benda cair yang diam selalu ..." to "Datar",
                    "Benda cair selalu mengalir dari tempat yang ..." to "Tinggi ke rendah"
                )
                val (text, ans) = pick(q)
                val pool = if (ans in listOf("Padat", "Cair", "Gas")) listOf("Padat", "Cair", "Gas", "Plastik") else if (ans == "Datar") listOf("Datar", "Miring", "Bergelombang", "Bulat") else listOf("Tinggi ke rendah", "Rendah ke tinggi", "Kiri ke kanan saja", "Tidak bisa mengalir")
                add(text, opt(ans), others(pool, ans), "Jawabannya: ${ans.lowercase()}.")
            }
        }
    }

    private val phase: QBuilder.() -> Unit = {
        when (rnd.nextInt(3)) {
            0 -> {
                val (ex, name) = pick(ScienceBank.phaseExamples)
                add("\"$ex\" adalah peristiwa ...", opt(name), others(ScienceBank.phaseNames, name), "Peristiwa itu disebut ${name.lowercase()}.")
            }
            1 -> {
                val (def, name) = pick(ScienceBank.phaseDefs)
                add("Perubahan wujud dari $def disebut ...", opt(name), others(ScienceBank.phaseNames, name), "$def = ${name.lowercase()}.")
            }
            else -> {
                val (def, name) = pick(ScienceBank.phaseDefs)
                add("$name adalah perubahan wujud dari ...", opt(def.replaceFirstChar { it.uppercase() }), others(ScienceBank.phaseDefs.map { it.first.replaceFirstChar { c -> c.uppercase() } }, def.replaceFirstChar { it.uppercase() }), "$name = $def.")
            }
        }
    }

    private val energy: QBuilder.() -> Unit = {
        val d = pick(ScienceBank.energyDevices)
        add(
            "${d[1]} ${d[0]} mengubah energi ${d[2]} menjadi energi ...", opt(d[3].replaceFirstChar { it.uppercase() }),
            others(listOf("Panas", "Cahaya", "Gerak", "Bunyi", "Listrik"), d[3].replaceFirstChar { it.uppercase() }),
            "${d[0]}: energi ${d[2]} → energi ${d[3]}."
        )
    }

    private val ediblePart: QBuilder.() -> Unit = {
        val p = pick(ScienceBank.edibleParts)
        add("Bagian tumbuhan ${p[1]} ${p[0]} yang biasa kita makan adalah ...", opt(p[2].replaceFirstChar { it.uppercase() }),
            others(listOf("Akar", "Batang", "Daun", "Bunga", "Biji", "Buah"), p[2].replaceFirstChar { it.uppercase() }),
            "Yang kita makan dari ${p[0].lowercase()} adalah ${p[2]}nya.")
    }

    private val plantParts: QBuilder.() -> Unit = {
        val (part, fn) = pick(ScienceBank.plantParts)
        if (rnd.nextBoolean()) add("Fungsi $part pada tumbuhan adalah ...", opt(fn), others(ScienceBank.plantParts.map { it.second }, fn), "$part: ${fn.lowercase()}.")
        else add("Bagian tumbuhan yang berfungsi \"${fn.lowercase()}\" adalah ...", opt(part), others(ScienceBank.plantParts.map { it.first }, part), "Itu adalah fungsi $part.")
    }

    private val plantBreed: QBuilder.() -> Unit = {
        val (plant, way) = pick(ScienceBank.plantBreed)
        add("Tumbuhan $plant berkembang biak dengan ...", opt(way.replaceFirstChar { it.uppercase() }),
            others(ScienceBank.plantBreedWays.map { it.replaceFirstChar { c -> c.uppercase() } }, way.replaceFirstChar { it.uppercase() }),
            "$plant berkembang biak dengan $way.")
    }

    private val adaptation: QBuilder.() -> Unit = {
        val (who, how) = pick(ScienceBank.adaptations)
        if (rnd.nextBoolean()) add("Cara $who menyesuaikan diri dengan lingkungannya adalah ...", opt(how), others(ScienceBank.adaptations.map { it[1] }, how), "$who: ${how.replaceFirstChar { it.lowercase() }}.")
        else add("\"$how\" adalah cara menyesuaikan diri dari ...", opt(who), others(ScienceBank.adaptations.map { it[0] }, who), "Itu adaptasi $who.")
    }

    private val lifeCycle: QBuilder.() -> Unit = {
        val (who, stages) = pick(ScienceBank.lifeCycles)
        val i = range(0, stages.size - 2)
        val allStages = ScienceBank.lifeCycles.flatMap { it.second }.distinct()
        if (rnd.nextBoolean()) {
            add("Dalam daur hidup $who, setelah tahap \"${stages[i]}\" adalah ...", opt(stages[i + 1]),
                others(allStages.filter { it !in stages || it == stages.first() }, stages[i + 1]),
                "Daur hidup $who: ${stages.joinToString(" → ")}.")
        } else {
            val full = stages.joinToString(" → ")
            val wrong = (1..6).map { stages.shuffled(rnd).joinToString(" → ") }.filter { it != full }.distinct().take(3)
            if (wrong.isNotEmpty()) add("Urutan daur hidup $who yang benar adalah ...", opt(full), wrong.map { opt(it) }, "Urutannya: $full.")
        }
    }

    private fun ordered(list: List<String>, what: String): QBuilder.() -> Unit = {
        val i = range(0, list.size - 2)
        add("Dalam $what, setelah ${list[i]} adalah ...", opt(list[i + 1]), others(list.filter { it != list[i] }, list[i + 1]), "Urutannya: ${list.joinToString(" → ")}.")
    }

    private val digestionFn: QBuilder.() -> Unit = {
        val (organ, fn) = pick(ScienceBank.digestionFn)
        if (rnd.nextBoolean()) add("Fungsi $organ dalam pencernaan adalah ...", opt(fn), others(ScienceBank.digestionFn.map { it.second }, fn), "$organ: ${fn.lowercase()}.")
        else add("Organ pencernaan yang berfungsi \"${fn.lowercase()}\" adalah ...", opt(organ), others(ScienceBank.digestion, organ), "Itu adalah $organ.")
    }

    private val planets: QBuilder.() -> Unit = {
        val p = ScienceBank.planets
        val i = range(0, p.lastIndex)
        if (rnd.nextBoolean() || i == p.lastIndex) add("Planet urutan ke-${i + 1} dari matahari adalah ...", opt(p[i]), others(p, p[i]), "Urutan planet: ${p.joinToString(", ")}.")
        else add("Planet sesudah ${p[i]} (lebih jauh dari matahari) adalah ...", opt(p[i + 1]), others(p.filter { it != p[i] }, p[i + 1]), "Sesudah ${p[i]} adalah ${p[i + 1]}.")
    }

    private val conductor: QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val isC = rnd.nextBoolean()
            val m = if (isC) pick(ScienceBank.conductors) else pick(ScienceBank.insulators)
            val ans = if (isC) "Konduktor" else "Isolator"
            add("$m termasuk bahan ...", opt(ans), listOf(opt(if (isC) "Isolator" else "Konduktor"), opt("Magnet"), opt("Gas")),
                "$m adalah ${ans.lowercase()} (${if (isC) "mudah" else "sulit"} menghantarkan panas dan listrik).")
        } else {
            val c = pick(ScienceBank.conductors)
            add("Manakah bahan yang mudah menghantarkan panas (konduktor)?", opt(c), ScienceBank.insulators.shuffled(rnd).take(3).map { opt(it) }, "$c adalah konduktor.")
        }
    }

    private val magnet: QBuilder.() -> Unit = {
        if (rnd.nextBoolean()) {
            val c = pick(ScienceBank.magnetic)
            add("Manakah benda yang dapat ditarik magnet?", opt(c), ScienceBank.nonMagnetic.shuffled(rnd).take(3).map { opt(it) }, "$c terbuat dari besi, jadi dapat ditarik magnet.")
        } else {
            val c = pick(ScienceBank.nonMagnetic)
            add("Manakah benda yang TIDAK dapat ditarik magnet?", opt(c), ScienceBank.magnetic.shuffled(rnd).take(3).map { opt(it) }, "$c tidak terbuat dari besi.")
        }
    }

    private fun facts(vararg topics: String): QBuilder.() -> Unit = {
        val pool = ScienceBank.factsOf(*topics)
        if (pool.isNotEmpty()) {
            val r = pick(pool)
            add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Jawabannya: ${r[1]}.")
        }
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(senses, senses, facts("tubuh"))
        2 -> listOf(habits, facts("tubuh"))
        3 -> listOf(animalProp("move"), animalProp("cover"), animalProp("food"), pickAnimal("dapat terbang") { it.move == "terbang" })
        4 -> listOf(facts("langit"), facts("cuaca"))
        5 -> listOf(matter, matter)
        6 -> listOf(ediblePart, plantParts)
        7 -> listOf(facts("cuaca"), animalProp("habitat"))
        8 -> listOf(animalProp("move"), animalProp("habitat"), pickAnimal("hidup di air") { it.habitat == "air" }, pickAnimal("bergerak dengan melata") { it.move == "melata" })
        9 -> listOf(facts("makhluk"), animalProp("breed"), pickAnimal("berkembang biak dengan bertelur") { it.breed == "bertelur" }, pickAnimal("berkembang biak dengan melahirkan") { it.breed == "melahirkan" })
        10 -> listOf(phase, phase)
        11 -> listOf(energy, facts("energi"))
        12 -> listOf(facts("gaya"), magnet)
        13 -> listOf(plantParts, facts("tumbuhan"), ediblePart)
        14 -> listOf(animalProp("diet"), facts("rantai"), pickAnimal("pemakan tumbuhan (herbivora)") { it.diet == "herbivora" }, pickAnimal("pemakan daging (karnivora)") { it.diet == "karnivora" })
        15 -> listOf(facts("bunyi"))
        16 -> listOf(lifeCycle, facts("air"))
        17 -> listOf(ordered(ScienceBank.breathing, "jalannya udara pernapasan"), animalProp("breathe"), facts("organ"), pickAnimal("bernapas dengan insang") { it.breathe == "insang" })
        18 -> listOf(ordered(ScienceBank.digestion, "urutan alat pencernaan"), digestionFn)
        19 -> listOf(facts("organ"))
        20 -> listOf(facts("kalor"), conductor)
        21 -> listOf(planets, facts("tatasurya"))
        22 -> listOf(facts("bumi"))
        23 -> listOf(facts("listrik"), magnet)
        24 -> listOf(plantBreed, adaptation, facts("biak"))
        else -> (1..24).flatMap { forLevel(it) }
    }
}

// =====================================================================
// SENI BUDAYA ISLAM KELAS 1-6
// =====================================================================
internal object IslamicArtT {
    private val items get() = IslamicArtBank.items

    val topics = listOf(
        "Busana & perlengkapan ibadah (Kelas 1)", "Masjid & bagiannya (Kelas 1)", "Alat musik islami (Kelas 1)", "Shalawat, nasyid & qasidah (Kelas 1)",
        "Mengenal kaligrafi (Kelas 2)", "Hari besar Islam (Kelas 2)", "Tradisi Ramadan & Lebaran (Kelas 2)", "Bulan Hijriah (Kelas 2)",
        "Jenis-jenis khat (Kelas 3)", "Ornamen & motif islami (Kelas 3)", "Masjid terkenal di Indonesia (Kelas 3)", "Masjid terkenal di dunia (Kelas 3)",
        "Seni musik islami Nusantara (Kelas 4)", "Tari bernuansa Islam (Kelas 4)", "Tradisi Islami daerah (Kelas 4)", "Seni baca Al-Qur'an (Kelas 4)",
        "Wali Songo (Kelas 5)", "Dakwah lewat seni (Kelas 5)", "Kerajaan Islam Nusantara (Kelas 5)", "Peninggalan kerajaan Islam (Kelas 5)",
        "Ilmuwan muslim (Kelas 6)", "Arsitektur Islam dunia (Kelas 6)", "Kaligrafi lanjutan (Kelas 6)", "Menghargai seni & budaya (Kelas 6)",
        "Juara Seni Budaya Islam"
    )

    private fun QBuilder.others(all: List<String>, correct: String, n: Int = 3) = all.filter { it != correct }.distinct().shuffled(rnd).take(n).map { opt(it) }

    private fun itemQ(groups: Set<String>): QBuilder.() -> Unit = {
        val pool = items.filter { it[3] in groups }
        val it0 = pick(pool)
        when (rnd.nextInt(3)) {
            0 -> add("Kegunaan ${it0[0]} adalah ...", opt(it0[2]), others(items.map { it[2] }, it0[2]), "${it0[0]}: ${it0[2].replaceFirstChar { it.lowercase() }}.")
            1 -> add("\"${it0[2]}\" adalah ...", opt(it0[0]), others(pool.map { it[0] } + items.map { it[0] }, it0[0]), "Jawabannya ${it0[0]}.")
            else -> add("Gambar ${it0[1]} ini paling cocok dengan ...", opt(it0[0]), others(items.filter { it[1] != it0[1] }.map { it[0] }, it0[0]), "${it0[1]} = ${it0[0]}.")
        }
    }

    private val holidays: QBuilder.() -> Unit = {
        val (name, date) = pick(IslamicArtBank.holidays)
        if (rnd.nextBoolean()) add("$name diperingati setiap tanggal ...", opt(date), others(IslamicArtBank.holidays.map { it.second }, date), "$name: $date.")
        else add("Hari besar Islam pada tanggal $date adalah ...", opt(name), others(IslamicArtBank.holidays.map { it.first }, name), "$date adalah $name.")
    }

    private val months: QBuilder.() -> Unit = {
        val m = IslamicArtBank.hijriMonths
        when (rnd.nextInt(3)) {
            0 -> { val i = range(0, 10); add("Bulan Hijriah sesudah ${m[i]} adalah ...", opt(m[i + 1]), others(m.filter { it != m[i] }, m[i + 1]), "Sesudah ${m[i]} adalah ${m[i + 1]}.") }
            1 -> { val i = range(1, 11); add("Bulan Hijriah sebelum ${m[i]} adalah ...", opt(m[i - 1]), others(m.filter { it != m[i] }, m[i - 1]), "Sebelum ${m[i]} adalah ${m[i - 1]}.") }
            else -> { val i = range(0, 11); add("Bulan ${m[i]} adalah bulan ke berapa dalam kalender Hijriah?", opt("${i + 1}"), (1..12).filter { it != i + 1 }.shuffled(rnd).take(3).map { opt("$it") }, "${m[i]} adalah bulan ke-${i + 1}.") }
        }
    }

    private val khat: QBuilder.() -> Unit = {
        val (name, ciri) = pick(IslamicArtBank.khat)
        if (rnd.nextBoolean()) add("Ciri khat $name adalah ...", opt(ciri), others(IslamicArtBank.khat.map { it.second }, ciri), "Khat $name: ${ciri.replaceFirstChar { it.lowercase() }}.")
        else add("Khat yang ciri-cirinya \"${ciri.replaceFirstChar { it.lowercase() }}\" adalah khat ...", opt(name), others(IslamicArtBank.khat.map { it.first }, name), "Itu adalah khat $name.")
    }

    private val wali: QBuilder.() -> Unit = {
        val w = pick(IslamicArtBank.waliSongo)
        val all = IslamicArtBank.waliSongo
        when (rnd.nextInt(3)) {
            0 -> add("Nama asli ${w[0]} adalah ...", opt(w[1]), others(all.map { it[1] }, w[1]), "${w[0]} bernama asli ${w[1]}.")
            1 -> add("${w[1]} dikenal dengan sebutan ...", opt(w[0]), others(all.map { it[0] }, w[0]), "${w[1]} adalah ${w[0]}.")
            else -> add("Wali yang \"${w[2].replaceFirstChar { it.lowercase() }}\" adalah ...", opt(w[0]), others(all.map { it[0] }, w[0]), "Itu adalah ${w[0]}.")
        }
    }

    private val kingdoms: QBuilder.() -> Unit = {
        val k = pick(IslamicArtBank.kingdoms)
        val all = IslamicArtBank.kingdoms
        if (rnd.nextBoolean()) add("${k[2]} adalah tokoh terkenal dari kerajaan ...", opt(k[0]), others(all.filter { it[2] != k[2] }.map { it[0] }, k[0]), "${k[2]} berasal dari kerajaan ${k[0]}.")
        else add("Kerajaan Islam ${k[0]} berada di daerah ...", opt(k[1]), others(all.filter { it[1] != k[1] }.map { it[1] }, k[1]), "Kerajaan ${k[0]} berada di ${k[1]}.")
    }

    private val scientists: QBuilder.() -> Unit = {
        val (name, field) = pick(IslamicArtBank.scientists)
        if (rnd.nextBoolean()) add("$name terkenal dalam bidang ...", opt(field), others(IslamicArtBank.scientists.map { it.second }, field), "$name: $field.")
        else add("Ilmuwan muslim yang terkenal dengan bidang: ${field}. Siapakah dia?", opt(name), others(IslamicArtBank.scientists.map { it.first }, name), "Dia adalah $name.")
    }

    private fun facts(vararg topics: String): QBuilder.() -> Unit = {
        val pool = IslamicArtBank.factsOf(*topics)
        if (pool.isNotEmpty()) {
            val r = pick(pool)
            add(r[0], opt(r[1]), r.drop(2).map { opt(it) }, "Jawabannya: ${r[1]}.")
        }
    }

    fun forLevel(level: Int): List<QBuilder.() -> Unit> = when (level) {
        1 -> listOf(itemQ(setOf("busana", "ibadah")))
        2 -> listOf(itemQ(setOf("masjid")), facts("masjid"))
        3 -> listOf(itemQ(setOf("musik")), facts("musik"))
        4 -> listOf(facts("musik"), facts("sikap"))
        5 -> listOf(facts("kaligrafi"), facts("sikap"))
        6 -> listOf(holidays, holidays)
        7 -> listOf(facts("tradisi"))
        8 -> listOf(months, facts("bulan"))
        9 -> listOf(khat, facts("kaligrafi"))
        10 -> listOf(facts("ornamen"), facts("kaligrafi"))
        11 -> listOf(facts("masjidindo"))
        12 -> listOf(facts("masjiddunia"))
        13 -> listOf(facts("musik"), facts("tari"))
        14 -> listOf(facts("tari"))
        15 -> listOf(facts("tradisidaerah"))
        16 -> listOf(facts("quran"))
        17 -> listOf(wali)
        18 -> listOf(facts("dakwah"), wali)
        19 -> listOf(kingdoms, facts("kerajaan"))
        20 -> listOf(facts("kerajaan"), facts("masjidindo"))
        21 -> listOf(scientists)
        22 -> listOf(facts("masjiddunia"), facts("ornamen"))
        23 -> listOf(khat, facts("kaligrafi"))
        24 -> listOf(facts("sikap"), facts("tradisi"), holidays)
        else -> (1..24).flatMap { forLevel(it) }
    }
}
