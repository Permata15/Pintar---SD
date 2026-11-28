package com.example.domain

enum class QuestionType {
    MULTIPLE_CHOICE,
    VISUAL_COUNT,
    TRUE_FALSE
}

data class QuizOption(
    val text: String,
    val secondaryText: String? = null,
    val emoji: String? = null,
    val speechText: String = text,
    val speechLocaleTag: String = "id-ID"
)

data class QuizQuestion(
    val id: String,
    val subject: Subject,
    val tier: DifficultyTier,
    val type: QuestionType = QuestionType.MULTIPLE_CHOICE,
    val prompt: String,
    val arabicDisplay: String? = null,
    val transliteration: String? = null,
    val visualGroup1Emoji: String? = null,
    val visualGroup1Count: Int = 0,
    val visualOperator: String? = null,
    val visualGroup2Emoji: String? = null,
    val visualGroup2Count: Int = 0,
    val speechText: String = prompt,
    val speechLocaleTag: String = "id-ID",
    val options: List<QuizOption>,
    val correctIndex: Int,
    val explanation: String
)

data class FlashCardItem(
    val id: String,
    val primaryText: String,
    val secondaryText: String,
    val meaning: String,
    val emoji: String,
    val speechText: String,
    val speechLocaleTag: String
)
