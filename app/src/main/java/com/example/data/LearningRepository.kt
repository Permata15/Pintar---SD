package com.example.data

import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.PintarDao
import com.example.data.local.QuizSessionEntity
import com.example.data.local.SubjectProgressEntity
import com.example.domain.DifficultyTier
import com.example.domain.Rewards
import com.example.domain.Subject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.util.Calendar
import kotlin.math.roundToInt

data class QuizCompletionOutcome(
    val unlockedNextTier: Boolean,
    val firstClear: Boolean,
    val bonusPoints: Int
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val unlocked: Boolean,
    val progressText: String
)

data class DailyBarStat(
    val dayLabel: String,
    val questionsCount: Int,
    val pointsEarned: Int,
    val isToday: Boolean
)

data class SubjectMasteryReport(
    val subject: Subject,
    val totalCorrect: Int,
    val totalAnswered: Int,
    val accuracyPercent: Int,
    val starsEarned: Int,
    val maxStars: Int,
    val highestTierUnlocked: DifficultyTier
)

data class ParentReportSummary(
    val profile: ChildProfileEntity,
    val totalSessions: Int,
    val totalQuestionsAnswered: Int,
    val overallAccuracyPercent: Int,
    val totalMinutesStudied: Int,
    val weeklyBars: List<DailyBarStat>,
    val subjectReports: List<SubjectMasteryReport>,
    val recentSessions: List<QuizSessionEntity>,
    val periodicNarrative: String,
    val strongestSubject: Subject?,
    val focusSubject: Subject?
)

class LearningRepository(private val dao: PintarDao) {

    fun currentEpochDay(): Long {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        return (year * 366L) + dayOfYear
    }

    suspend fun ensureInitialized() {
        if (dao.getProfileOnce() == null) {
            dao.upsertProfile(ChildProfileEntity())
        }
        val initialProgress = mutableListOf<SubjectProgressEntity>()
        Subject.entries.forEach { subject ->
            DifficultyTier.entries.forEach { tier ->
                val id = progressId(subject, tier)
                if (dao.getProgressOnce(id) == null) {
                    initialProgress.add(
                        SubjectProgressEntity(
                            id = id,
                            subjectName = subject.name,
                            tierLevel = tier.level,
                            unlocked = tier == DifficultyTier.LEVEL_1
                        )
                    )
                }
            }
        }
        if (initialProgress.isNotEmpty()) {
            dao.upsertAllProgress(initialProgress)
        }
    }

    val profileFlow: Flow<ChildProfileEntity> =
        dao.observeProfile().map { it ?: ChildProfileEntity() }

    val allProgressFlow: Flow<List<SubjectProgressEntity>> =
        dao.observeAllProgress()

    // Ikut berganti hari otomatis setelah tengah malam (aplikasi tetap terbuka)
    @OptIn(ExperimentalCoroutinesApi::class)
    val todayQuestionsFlow: Flow<Int> =
        flow {
            while (true) {
                emit(currentEpochDay())
                delay(60_000L)
            }
        }
            .distinctUntilChanged()
            .flatMapLatest { day -> dao.observeQuestionsAnsweredOnDay(day) }

    val badgesFlow: Flow<List<BadgeItem>> =
        combine(profileFlow, allProgressFlow, dao.observeRecentSessions(), dao.observeGameScores()) { profile, progress, sessions, games ->
            val levelsCleared = progress.count { it.bestStars >= 2 }
            val allLevels = Subject.entries.size * DifficultyTier.MAX_LEVEL
            val gamesPlayed = games.sumOf { it.playCount }
            val totalCorrectAll = progress.sumOf { it.totalCorrect }
            val mathCorrect = progress.filter { it.subjectName == Subject.MATH.name }.sumOf { it.totalCorrect }
            val indoCorrect = progress.filter { it.subjectName == Subject.INDONESIAN.name }.sumOf { it.totalCorrect }
            val engCorrect = progress.filter { it.subjectName == Subject.ENGLISH.name }.sumOf { it.totalCorrect }
            val arabCorrect = progress.filter { it.subjectName == Subject.ARABIC.name }.sumOf { it.totalCorrect }
            val pknCorrect = progress.filter { it.subjectName == Subject.PKN.name }.sumOf { it.totalCorrect }
            val hasThreeStars = progress.any { it.bestStars >= 3 }
            val completedSubjects = Subject.entries.count { sub ->
                progress.any { it.subjectName == sub.name && it.attemptsCount > 0 }
            }

            listOf(
                BadgeItem(
                    id = "first_step",
                    title = "Langkah Pertama",
                    description = "Selesaikan 1 sesi kuis belajar",
                    emoji = "🌟",
                    unlocked = sessions.isNotEmpty(),
                    progressText = if (sessions.isNotEmpty()) "Tercapai!" else "0/1 sesi"
                ),
                BadgeItem(
                    id = "math_whiz",
                    title = "Penghitung Hebat",
                    description = "Jawab benar 10 soal Matematika",
                    emoji = "🧮",
                    unlocked = mathCorrect >= 10,
                    progressText = "${mathCorrect.coerceAtMost(10)}/10 benar"
                ),
                BadgeItem(
                    id = "indo_reader",
                    title = "Pembaca Ceria",
                    description = "Jawab benar 10 soal B. Indonesia",
                    emoji = "📖",
                    unlocked = indoCorrect >= 10,
                    progressText = "${indoCorrect.coerceAtMost(10)}/10 benar"
                ),
                BadgeItem(
                    id = "eng_star",
                    title = "English Explorer",
                    description = "Jawab benar 10 soal B. Inggris",
                    emoji = "🌍",
                    unlocked = engCorrect >= 10,
                    progressText = "${engCorrect.coerceAtMost(10)}/10 benar"
                ),
                BadgeItem(
                    id = "arab_star",
                    title = "Sahabat Hijaiyah",
                    description = "Jawab benar 10 soal B. Arab",
                    emoji = "🌙",
                    unlocked = arabCorrect >= 10,
                    progressText = "${arabCorrect.coerceAtMost(10)}/10 benar"
                ),
                BadgeItem(
                    id = "pkn_hero",
                    title = "Tunas Pancasila",
                    description = "Jawab benar 10 soal PKN",
                    emoji = "🇮🇩",
                    unlocked = pknCorrect >= 10,
                    progressText = "${pknCorrect.coerceAtMost(10)}/10 benar"
                ),
                BadgeItem(
                    id = "perfect_stars",
                    title = "Bintang Sempurna",
                    description = "Raih 3 bintang di salah satu jenjang",
                    emoji = "🏆",
                    unlocked = hasThreeStars,
                    progressText = if (hasThreeStars) "Tercapai!" else "Raih akurasi >= 83%"
                ),
                BadgeItem(
                    id = "all_rounder",
                    title = "Juara 5 Pelajaran",
                    description = "Coba semua 5 mata pelajaran",
                    emoji = "🎓",
                    unlocked = completedSubjects >= 5,
                    progressText = "$completedSubjects/5 mapel"
                ),
                BadgeItem(
                    id = "point_collector",
                    title = "Kolektor 200 Poin",
                    description = "Kumpulkan total 200 Poin Bintang",
                    emoji = "💎",
                    unlocked = profile.totalPoints >= 200,
                    progressText = "${profile.totalPoints.coerceAtMost(200)}/200 poin"
                ),
                BadgeItem(
                    id = "super_learner",
                    title = "Rajin Berlatih",
                    description = "Jawab benar 30 soal secara keseluruhan",
                    emoji = "🚀",
                    unlocked = totalCorrectAll >= 30,
                    progressText = "${totalCorrectAll.coerceAtMost(30)}/30 benar"
                ),
                BadgeItem(
                    id = "level_10",
                    title = "Pendaki Jenjang",
                    description = "Lulus 10 jenjang (min. 2 bintang)",
                    emoji = "🧗",
                    unlocked = levelsCleared >= 10,
                    progressText = "${levelsCleared.coerceAtMost(10)}/10 jenjang"
                ),
                BadgeItem(
                    id = "level_50",
                    title = "Penjelajah Ilmu",
                    description = "Lulus 50 jenjang dari semua mapel",
                    emoji = "🗺️",
                    unlocked = levelsCleared >= 50,
                    progressText = "${levelsCleared.coerceAtMost(50)}/50 jenjang"
                ),
                BadgeItem(
                    id = "level_125",
                    title = "Juara Farenscha Smart",
                    description = "Lulus seluruh ${allLevels} jenjang",
                    emoji = "👑",
                    unlocked = levelsCleared >= allLevels,
                    progressText = "${levelsCleared.coerceAtMost(allLevels)}/${allLevels} jenjang"
                ),
                BadgeItem(
                    id = "gamer_10",
                    title = "Pemain Cerdas",
                    description = "Mainkan game edukasi 10 kali",
                    emoji = "🎮",
                    unlocked = gamesPlayed >= 10,
                    progressText = "${gamesPlayed.coerceAtMost(10)}/10 main"
                ),
                BadgeItem(
                    id = "point_1000",
                    title = "Sultan Poin",
                    description = "Kumpulkan 1.000 Poin Bintang",
                    emoji = "💰",
                    unlocked = profile.totalPoints >= 1000,
                    progressText = "${profile.totalPoints.coerceAtMost(1000)}/1000 poin"
                )
            )
        }

    val parentReportFlow: Flow<ParentReportSummary> =
        combine(
            profileFlow,
            allProgressFlow,
            dao.observeRecentSessions()
        ) { profile, progress, sessions ->
            val today = currentEpochDay()
            val totalQuestions = progress.sumOf { it.totalAnswered }
            val totalCorrect = progress.sumOf { it.totalCorrect }
            val overallAccuracy = if (totalQuestions > 0) {
                ((totalCorrect * 100f) / totalQuestions).roundToInt()
            } else 0
            val totalSeconds = sessions.sumOf { it.durationSeconds }
            val totalMinutes = (totalSeconds / 60).coerceAtLeast(if (sessions.isNotEmpty()) 1 else 0)

            val dayLabels = buildLast7Days(today, sessions)
            val subjectReports = Subject.entries.map { subject ->
                val rows = progress.filter { it.subjectName == subject.name }
                val subCorrect = rows.sumOf { it.totalCorrect }
                val subAnswered = rows.sumOf { it.totalAnswered }
                val acc = if (subAnswered > 0) ((subCorrect * 100f) / subAnswered).roundToInt() else 0
                val stars = rows.sumOf { it.bestStars }
                val highestUnlocked = rows
                    .filter { it.unlocked || profile.unlockAllLevels }
                    .maxOfOrNull { it.tierLevel } ?: 1
                SubjectMasteryReport(
                    subject = subject,
                    totalCorrect = subCorrect,
                    totalAnswered = subAnswered,
                    accuracyPercent = acc,
                    starsEarned = stars,
                    maxStars = DifficultyTier.entries.size * 3,
                    highestTierUnlocked = DifficultyTier.fromLevel(highestUnlocked)
                )
            }

            val practiced = subjectReports.filter { it.totalAnswered > 0 }
            val strongest = practiced.maxByOrNull { it.accuracyPercent }?.subject
            val focus = practiced.minByOrNull { it.accuracyPercent }?.subject
                ?.takeIf { practiced.size > 1 && it != strongest }

            val narrative = buildPeriodicNarrative(
                childName = profile.childName,
                sessionsCount = sessions.size,
                overallAccuracy = overallAccuracy,
                streak = profile.currentStreak,
                strongest = strongest,
                focus = focus
            )

            ParentReportSummary(
                profile = profile,
                totalSessions = sessions.size,
                totalQuestionsAnswered = totalQuestions,
                overallAccuracyPercent = overallAccuracy,
                totalMinutesStudied = totalMinutes,
                weeklyBars = dayLabels,
                subjectReports = subjectReports,
                recentSessions = sessions,
                periodicNarrative = narrative,
                strongestSubject = strongest,
                focusSubject = focus
            )
        }

    suspend fun recordQuizCompletion(
        subject: Subject,
        tier: DifficultyTier,
        correctCount: Int,
        totalCount: Int,
        pointsEarned: Int,
        durationSeconds: Int
    ): QuizCompletionOutcome {
        ensureInitialized()
        val ratio = if (totalCount > 0) correctCount.toFloat() / totalCount else 0f
        val earnedStars = when {
            ratio >= 0.83f -> 3
            ratio >= 0.50f -> 2
            correctCount > 0 -> 1
            else -> 0
        }

        val currentId = progressId(subject, tier)
        val existing = dao.getProgressOnce(currentId) ?: SubjectProgressEntity(
            id = currentId,
            subjectName = subject.name,
            tierLevel = tier.level,
            unlocked = true
        )
        val firstClear = existing.bestStars < 2 && earnedStars >= 2
        val bonus = if (firstClear) Rewards.firstClearBonus(tier.level) else 0

        val today = currentEpochDay()
        val profile = dao.getProfileOnce() ?: ChildProfileEntity()
        val newStreak = when {
            profile.lastPlayedEpochDay == today -> profile.currentStreak.coerceAtLeast(1)
            profile.lastPlayedEpochDay == today - 1L -> profile.currentStreak + 1
            else -> 1
        }
        dao.upsertProfile(
            profile.copy(
                totalPoints = profile.totalPoints + pointsEarned + bonus,
                currentStreak = newStreak,
                lastPlayedEpochDay = today
            )
        )
        dao.upsertProgress(
            existing.copy(
                bestStars = maxOf(existing.bestStars, earnedStars),
                bestScore = maxOf(existing.bestScore, pointsEarned),
                attemptsCount = existing.attemptsCount + 1,
                totalCorrect = existing.totalCorrect + correctCount,
                totalAnswered = existing.totalAnswered + totalCount,
                unlocked = true
            )
        )

        var unlockedNextTier = false
        if (earnedStars >= 2 && tier.level < DifficultyTier.MAX_LEVEL) {
            val nextTier = DifficultyTier.fromLevel(tier.level + 1)
            val nextId = progressId(subject, nextTier)
            val nextExisting = dao.getProgressOnce(nextId) ?: SubjectProgressEntity(
                id = nextId,
                subjectName = subject.name,
                tierLevel = nextTier.level,
                unlocked = false
            )
            if (!nextExisting.unlocked) {
                dao.upsertProgress(nextExisting.copy(unlocked = true))
                unlockedNextTier = true
            }
        }

        dao.insertSession(
            QuizSessionEntity(
                subjectName = subject.name,
                tierLevel = tier.level,
                correctCount = correctCount,
                totalCount = totalCount,
                pointsEarned = pointsEarned,
                durationSeconds = durationSeconds.coerceAtLeast(1),
                timestampMillis = System.currentTimeMillis(),
                epochDay = today
            )
        )

        return QuizCompletionOutcome(
            unlockedNextTier = unlockedNextTier,
            firstClear = firstClear,
            bonusPoints = bonus
        )
    }

    val gameScoresFlow: Flow<List<GameScoreEntity>> = dao.observeGameScores()

    /** Mencatat hasil game dan menambah poin ke profil anak. */
    suspend fun recordGameResult(gameId: String, score: Int, stars: Int, pointsEarned: Int) {
        ensureInitialized()
        val existing = dao.getGameScoreOnce(gameId) ?: GameScoreEntity(gameId = gameId)
        dao.upsertGameScore(
            existing.copy(
                bestScore = maxOf(existing.bestScore, score),
                playCount = existing.playCount + 1,
                totalStars = existing.totalStars + stars
            )
        )
        if (pointsEarned > 0) {
            val p = dao.getProfileOnce() ?: ChildProfileEntity()
            dao.upsertProfile(p.copy(totalPoints = p.totalPoints + pointsEarned))
        }
    }

    suspend fun toggleAutoRead() {
        ensureInitialized()
        val p = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(p.copy(autoReadEnabled = !p.autoReadEnabled))
    }

    suspend fun toggleSoundEffects() {
        ensureInitialized()
        val p = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(p.copy(soundEffectsEnabled = !p.soundEffectsEnabled))
    }

    suspend fun updateChildName(name: String) {
        ensureInitialized()
        val trimmed = name.trim().take(24)
        if (trimmed.isNotEmpty()) {
            val p = dao.getProfileOnce() ?: ChildProfileEntity()
            dao.upsertProfile(p.copy(childName = trimmed))
        }
    }

    suspend fun updateDailyGoal(goal: Int) {
        ensureInitialized()
        val p = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(p.copy(dailyGoalQuestions = goal))
    }

    suspend fun toggleUnlockAllLevels(unlock: Boolean) {
        ensureInitialized()
        val p = dao.getProfileOnce() ?: ChildProfileEntity()
        dao.upsertProfile(p.copy(unlockAllLevels = unlock))
    }

    suspend fun resetAllProgress() {
        dao.clearSessions()
        dao.clearProgress()
        dao.clearProfile()
        dao.clearGameScores()
        ensureInitialized()
    }

    private fun progressId(subject: Subject, tier: DifficultyTier): String =
        "${subject.name}_${tier.level}"

    private fun buildLast7Days(todayEpoch: Long, sessions: List<QuizSessionEntity>): List<DailyBarStat> {
        val shortDays = listOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
        val result = mutableListOf<DailyBarStat>()
        for (offset in 6 downTo 0) {
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, -offset)
            val targetEpoch = (cal.get(Calendar.YEAR) * 366L) + cal.get(Calendar.DAY_OF_YEAR)
            val dayOfWeekIdx = (cal.get(Calendar.DAY_OF_WEEK) - 1).coerceIn(0, 6)
            val daySessions = sessions.filter { it.epochDay == targetEpoch }
            result.add(
                DailyBarStat(
                    dayLabel = if (offset == 0) "Hari Ini" else shortDays[dayOfWeekIdx],
                    questionsCount = daySessions.sumOf { it.totalCount },
                    pointsEarned = daySessions.sumOf { it.pointsEarned },
                    isToday = offset == 0 || targetEpoch == todayEpoch
                )
            )
        }
        return result
    }

    private fun buildPeriodicNarrative(
        childName: String,
        sessionsCount: Int,
        overallAccuracy: Int,
        streak: Int,
        strongest: Subject?,
        focus: Subject?
    ): String {
        if (sessionsCount == 0) {
            return "Laporan otomatis akan terisi setelah $childName menyelesaikan kuis pertamanya. Ajak anak mencoba salah satu dari 5 mata pelajaran di layar Belajar!"
        }
        val base = "$childName telah menyelesaikan $sessionsCount sesi belajar dengan tingkat ketepatan rata-rata $overallAccuracy% dan beruntun $streak hari."
        val strengthPart = strongest?.let { " Kemampuan paling menonjol saat ini ada di ${it.title}." } ?: ""
        val focusPart = focus?.let { " Disarankan berlatih santai bersama pada ${it.title} menggunakan fitur suara." } ?: " Terus pertahankan semangat belajarnya!"
        return base + strengthPart + focusPart
    }
}
