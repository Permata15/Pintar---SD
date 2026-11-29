package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.VoiceCoachManager
import com.example.data.BadgeItem
import com.example.data.ai.AiSettings
import com.example.data.ai.ChatMessage
import com.example.data.ai.KidAiClient
import com.example.data.LearningRepository
import com.example.data.ParentReportSummary
import com.example.data.local.ChildProfileEntity
import com.example.data.local.PintarDatabase
import com.example.data.local.SubjectProgressEntity
import com.example.data.local.GameScoreEntity
import com.example.domain.CurriculumRepository
import com.example.domain.MilestoneTrophy
import com.example.domain.RewardSticker
import com.example.domain.Rewards
import com.example.domain.DifficultyTier
import com.example.domain.FlashCardItem
import com.example.domain.QuizOption
import com.example.domain.QuizQuestion
import com.example.domain.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

data class QuizResultSummary(
    val subject: Subject,
    val tier: DifficultyTier,
    val correctCount: Int,
    val totalCount: Int,
    val pointsEarned: Int,
    val starsEarned: Int,
    val durationSeconds: Int,
    val unlockedNextTier: Boolean,
    val firstClear: Boolean = false,
    val bonusPoints: Int = 0,
    val sticker: RewardSticker? = null,
    val trophy: MilestoneTrophy? = null
)

data class QuizUiState(
    val subject: Subject = Subject.MATH,
    val tier: DifficultyTier = DifficultyTier.LEVEL_1,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerRevealed: Boolean = false,
    val isCorrectAnswer: Boolean = false,
    val correctCount: Int = 0,
    val sessionStreak: Int = 0,
    val earnedPoints: Int = 0,
    val confettiBurstId: Int = 0,
    val startTimeMillis: Long = 0L,
    val resultSummary: QuizResultSummary? = null
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val isLastQuestion: Boolean
        get() = currentIndex >= questions.lastIndex
}

data class ParentGateState(
    val isUnlocked: Boolean = false,
    val leftOperand: Int = 14,
    val rightOperand: Int = 18,
    val options: List<Int> = listOf(28, 32, 36, 42),
    val errorAttempt: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = PintarDatabase.getInstance(application)
    private val repository = LearningRepository(database.pintarDao())
    val voiceCoach = VoiceCoachManager(application)

    val profile: StateFlow<ChildProfileEntity> = repository.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ChildProfileEntity())

    val allProgress: StateFlow<List<SubjectProgressEntity>> = repository.allProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayQuestions: StateFlow<Int> = repository.todayQuestionsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val badges: StateFlow<List<BadgeItem>> = repository.badgesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val parentReport: StateFlow<ParentReportSummary> = repository.parentReportFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ParentReportSummary(
                profile = ChildProfileEntity(),
                totalSessions = 0,
                totalQuestionsAnswered = 0,
                overallAccuracyPercent = 0,
                totalMinutesStudied = 0,
                weeklyBars = emptyList(),
                subjectReports = emptyList(),
                recentSessions = emptyList(),
                periodicNarrative = "Memuat laporan belajar...",
                strongestSubject = null,
                focusSubject = null
            )
        )

    val isSpeaking: StateFlow<Boolean> = voiceCoach.isSpeaking

    val gameScores: StateFlow<Map<String, GameScoreEntity>> = repository.gameScoresFlow
        .map { list -> list.associateBy { it.gameId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    /** Dipanggil saat sebuah game selesai. */
    fun recordGameResult(gameId: String, score: Int, stars: Int) {
        val points = score * 2 + stars * 5
        if (stars > 0) voiceCoach.playFanfare(profile.value.soundEffectsEnabled)
        viewModelScope.launch { repository.recordGameResult(gameId, score, stars, points) }
    }

    // ---------------- Kak Pintar AI ----------------
    data class AiConfigState(
        val apiKey: String,
        val model: String,
        val dailyLimit: Int,
        val enabled: Boolean,
        val usedToday: Int,
        val testStatus: String = ""
    ) {
        val isReady: Boolean get() = enabled && apiKey.length > 20
    }

    private val aiSettings = AiSettings(application)
    private val _aiConfig = MutableStateFlow(readAiConfig())
    val aiConfig: StateFlow<AiConfigState> = _aiConfig.asStateFlow()

    private fun readAiConfig(status: String = "") = AiConfigState(
        apiKey = aiSettings.apiKey,
        model = aiSettings.model,
        dailyLimit = aiSettings.dailyLimit,
        enabled = aiSettings.enabled,
        usedToday = aiSettings.usedToday(),
        testStatus = status
    )

    private val greeting = ChatMessage(
        fromChild = false,
        text = "Halo! Aku Kak Pintar 🦉 Kamu boleh bertanya apa saja: soal latihan, hewan, planet, bahasa Inggris, bahasa Jerman, atau doa sehari-hari. Ketuk tombol mikrofon merah untuk bicara ya!"
    )
    private val _chat = MutableStateFlow(listOf(greeting))
    val chat: StateFlow<List<ChatMessage>> = _chat.asStateFlow()
    private val _aiThinking = MutableStateFlow(false)
    val aiThinking: StateFlow<Boolean> = _aiThinking.asStateFlow()
    private val _chatAutoRead = MutableStateFlow(true)
    val chatAutoRead: StateFlow<Boolean> = _chatAutoRead.asStateFlow()

    fun toggleChatAutoRead() {
        _chatAutoRead.value = !_chatAutoRead.value
        if (!_chatAutoRead.value) voiceCoach.stopSpeaking()
    }

    fun clearChat() {
        voiceCoach.stopSpeaking()
        _chat.value = listOf(greeting)
    }

    fun saveAiSettings(key: String, model: String, limit: Int, enabled: Boolean) {
        aiSettings.apiKey = key
        aiSettings.model = model
        aiSettings.dailyLimit = limit
        aiSettings.enabled = enabled
        _aiConfig.value = readAiConfig("✅ Pengaturan tersimpan.")
    }

    fun testAiConnection() {
        val key = aiSettings.apiKey
        if (key.length <= 20) {
            _aiConfig.value = readAiConfig("⚠️ Masukkan kunci API terlebih dahulu.")
            return
        }
        _aiConfig.value = readAiConfig("⏳ Menguji koneksi…")
        viewModelScope.launch {
            val status = try {
                val reply = KidAiClient.ask(listOf(ChatMessage(true, "Halo Kak Pintar, sapa aku dalam satu kalimat.")), key, aiSettings.model, profile.value.childName)
                "✅ Berhasil! Kak Pintar menjawab: \"${reply.take(80)}\""
            } catch (e: KidAiClient.AiException) {
                "❌ ${e.friendly}"
            }
            _aiConfig.value = readAiConfig(status)
        }
    }

    fun sendChat(raw: String) {
        val text = raw.trim()
        if (text.isEmpty() || _aiThinking.value) return
        voiceCoach.stopSpeaking()
        val history = _chat.value + ChatMessage(true, text)
        _chat.value = history
        val cfg = readAiConfig()
        when {
            !cfg.enabled || cfg.apiKey.length <= 20 -> {
                _chat.value = history + ChatMessage(false, "Kak Pintar belum diaktifkan. Minta ayah atau ibu memasang kunci AI di menu Orang Tua ya 🔑", isError = true)
                return
            }
            cfg.usedToday >= cfg.dailyLimit -> {
                _chat.value = history + ChatMessage(false, "Wah, hari ini kamu sudah banyak bertanya! Kak Pintar istirahat dulu ya. Besok kita ngobrol lagi 😴", isError = true)
                return
            }
        }
        _aiThinking.value = true
        viewModelScope.launch {
            try {
                val reply = KidAiClient.ask(history.drop(1), cfg.apiKey, cfg.model, profile.value.childName)
                aiSettings.countOne()
                _chat.value = _chat.value + ChatMessage(false, reply)
                if (_chatAutoRead.value) voiceCoach.speak(reply, "id-ID")
            } catch (e: KidAiClient.AiException) {
                _chat.value = _chat.value + ChatMessage(false, e.friendly, isError = true)
            } finally {
                _aiThinking.value = false
                _aiConfig.value = readAiConfig(_aiConfig.value.testStatus)
            }
        }
    }

    /** Dari layar kuis: tanyakan soal yang sedang dikerjakan ke Kak Pintar. */
    fun askAboutQuestion(question: QuizQuestion) {
        val options = question.options.joinToString(", ") { it.text }
        val correct = question.options.getOrNull(question.correctIndex)?.text.orEmpty()
        val shown = buildString {
            append(question.prompt.replace("\n", " "))
            question.arabicDisplay?.let { append(" ($it)") }
            if (question.visualGroup1Count > 0 && question.visualGroup1Emoji != null) {
                append(" [gambar: ${question.visualGroup1Count} ${question.visualGroup1Emoji}")
                if (question.visualGroup2Count > 0) append(" ${question.visualOperator ?: ""} ${question.visualGroup2Count} ${question.visualGroup2Emoji}")
                append("]")
            }
        }
        sendChat("Kak, aku mau tanya soal ${question.subject.title}: \"$shown\" Pilihannya: $options. Jawaban yang benar \"$correct\". Kenapa jawabannya itu? Tolong jelaskan dengan mudah ya.")
    }

    fun speakSegments(segments: List<VoiceCoachManager.Segment>) = voiceCoach.speakSegments(segments)
    fun playPop() = voiceCoach.playPop(profile.value.soundEffectsEnabled)

    fun playCorrect() = voiceCoach.playCorrectChime(profile.value.soundEffectsEnabled)
    fun playWrong() = voiceCoach.playWrongChime(profile.value.soundEffectsEnabled)
    fun speak(text: String, localeTag: String = "id-ID", fallback: String? = null) =
        voiceCoach.speak(text, localeTag, fallback)

    private val _quizState = MutableStateFlow(QuizUiState())
    val quizState: StateFlow<QuizUiState> = _quizState.asStateFlow()

    private val _parentGate = MutableStateFlow(createParentGateChallenge())
    val parentGate: StateFlow<ParentGateState> = _parentGate.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureInitialized()
        }
    }

    fun getFlashCardsFor(subject: Subject): List<FlashCardItem> =
        CurriculumRepository.getFlashCards(subject)

    fun startQuiz(subject: Subject, tier: DifficultyTier) {
        isFinishingQuiz = false
        val questions = CurriculumRepository.getQuizSession(subject, tier)
        _quizState.value = QuizUiState(
            subject = subject,
            tier = tier,
            questions = questions,
            currentIndex = 0,
            selectedOptionIndex = null,
            isAnswerRevealed = false,
            isCorrectAnswer = false,
            correctCount = 0,
            sessionStreak = 0,
            earnedPoints = 0,
            confettiBurstId = 0,
            startTimeMillis = System.currentTimeMillis(),
            resultSummary = null
        )
        if (profile.value.autoReadEnabled) {
            questions.firstOrNull()?.let { speakQuestion(it) }
        }
    }

    fun speakQuestion(question: QuizQuestion) {
        voiceCoach.speak(
            text = question.speechText,
            localeTag = question.speechLocaleTag,
            fallbackPhonetic = question.transliteration ?: question.prompt
        )
    }

    fun speakOption(option: QuizOption) {
        voiceCoach.speak(
            text = option.speechText,
            localeTag = option.speechLocaleTag,
            fallbackPhonetic = option.secondaryText ?: option.text
        )
    }

    fun speakFlashCard(card: FlashCardItem) {
        voiceCoach.speak(
            text = card.speechText,
            localeTag = card.speechLocaleTag,
            fallbackPhonetic = "${card.secondaryText}. ${card.meaning}"
        )
    }

    fun stopAudio() {
        voiceCoach.stopSpeaking()
    }

    fun selectAnswer(optionIndex: Int) {
        val current = _quizState.value
        val question = current.currentQuestion ?: return
        if (current.isAnswerRevealed) return

        val isCorrect = optionIndex == question.correctIndex
        val newStreak = if (isCorrect) current.sessionStreak + 1 else 0
        val streakBonus = if (isCorrect && newStreak >= 2) 5 else 0
        val deltaPoints = if (isCorrect) current.tier.pointsPerCorrect + streakBonus else 0

        if (isCorrect) {
            voiceCoach.playCorrectChime(profile.value.soundEffectsEnabled)
        } else {
            voiceCoach.playWrongChime(profile.value.soundEffectsEnabled)
        }

        _quizState.update {
            it.copy(
                selectedOptionIndex = optionIndex,
                isAnswerRevealed = true,
                isCorrectAnswer = isCorrect,
                correctCount = if (isCorrect) it.correctCount + 1 else it.correctCount,
                sessionStreak = newStreak,
                earnedPoints = it.earnedPoints + deltaPoints,
                confettiBurstId = if (isCorrect) it.confettiBurstId + 1 else it.confettiBurstId
            )
        }

        if (profile.value.autoReadEnabled) {
            val prefix = if (isCorrect) "Benar! " else "Hampir tepat! "
            voiceCoach.speak(prefix + question.explanation, "id-ID")
        }
    }

    fun advanceQuiz() {
        val current = _quizState.value
        if (!current.isAnswerRevealed) return
        voiceCoach.stopSpeaking()

        if (!current.isLastQuestion) {
            val nextIdx = current.currentIndex + 1
            val nextQuestion = current.questions.getOrNull(nextIdx)
            _quizState.update {
                it.copy(
                    currentIndex = nextIdx,
                    selectedOptionIndex = null,
                    isAnswerRevealed = false,
                    isCorrectAnswer = false
                )
            }
            if (profile.value.autoReadEnabled && nextQuestion != null) {
                speakQuestion(nextQuestion)
            }
        } else {
            finishQuiz()
        }
    }

    private var isFinishingQuiz = false

    private fun finishQuiz() {
        // Cegah nilai tercatat dua kali bila tombol "Selesai" ditekan cepat berulang
        if (isFinishingQuiz) return
        val current = _quizState.value
        if (current.resultSummary != null) return
        isFinishingQuiz = true
        val total = current.questions.size.coerceAtLeast(1)
        val durationSec = ((System.currentTimeMillis() - current.startTimeMillis) / 1000L)
            .toInt()
            .coerceAtLeast(5)
        val ratio = current.correctCount.toFloat() / total
        val stars = when {
            ratio >= 0.83f -> 3
            ratio >= 0.50f -> 2
            current.correctCount > 0 -> 1
            else -> 0
        }

        voiceCoach.playFanfare(profile.value.soundEffectsEnabled)

        viewModelScope.launch {
            val outcome = repository.recordQuizCompletion(
                subject = current.subject,
                tier = current.tier,
                correctCount = current.correctCount,
                totalCount = total,
                pointsEarned = current.earnedPoints,
                durationSeconds = durationSec
            )
            isFinishingQuiz = false
            _quizState.update {
                it.copy(
                    confettiBurstId = it.confettiBurstId + 1,
                    resultSummary = QuizResultSummary(
                        subject = current.subject,
                        tier = current.tier,
                        correctCount = current.correctCount,
                        totalCount = total,
                        pointsEarned = current.earnedPoints,
                        starsEarned = stars,
                        durationSeconds = durationSec,
                        unlockedNextTier = outcome.unlockedNextTier,
                        firstClear = outcome.firstClear,
                        bonusPoints = outcome.bonusPoints,
                        sticker = if (outcome.firstClear) Rewards.stickerFor(current.subject, current.tier.level) else null,
                        trophy = if (outcome.firstClear) Rewards.trophyFor(current.subject, current.tier.level) else null
                    )
                )
            }
        }
    }

    fun toggleAutoRead() {
        viewModelScope.launch { repository.toggleAutoRead() }
    }

    fun toggleSoundEffects() {
        viewModelScope.launch { repository.toggleSoundEffects() }
    }

    fun answerParentGate(choice: Int) {
        val gate = _parentGate.value
        if (choice == gate.leftOperand + gate.rightOperand) {
            _parentGate.value = gate.copy(isUnlocked = true, errorAttempt = false)
        } else {
            _parentGate.value = createParentGateChallenge().copy(errorAttempt = true)
        }
    }

    fun lockParentGate() {
        _parentGate.value = createParentGateChallenge()
    }

    fun updateChildName(name: String) {
        viewModelScope.launch { repository.updateChildName(name) }
    }

    fun updateDailyGoal(goal: Int) {
        viewModelScope.launch { repository.updateDailyGoal(goal) }
    }

    fun toggleUnlockAllLevels(unlock: Boolean) {
        viewModelScope.launch { repository.toggleUnlockAllLevels(unlock) }
    }

    fun resetAllProgress() {
        viewModelScope.launch { repository.resetAllProgress() }
    }

    private fun createParentGateChallenge(): ParentGateState {
        val a = Random.nextInt(13, 29)
        val b = Random.nextInt(14, 28)
        val answer = a + b
        val distractors = setOf(answer - 4, answer + 3, answer + 10)
        val options = (distractors + answer).shuffled()
        return ParentGateState(
            isUnlocked = false,
            leftOperand = a,
            rightOperand = b,
            options = options,
            errorAttempt = false
        )
    }

    override fun onCleared() {
        super.onCleared()
        voiceCoach.release()
    }
}
