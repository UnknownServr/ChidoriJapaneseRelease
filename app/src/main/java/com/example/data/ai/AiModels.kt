package com.example.data.ai

enum class QuizMode {
    PLACEMENT,
    MILESTONE,
    REMEDIAL
}

data class QuizQuestion(
    val id: Int,
    val type: String, // "Multiple Choices", "Fill in the Blanks", "Grammar Checking", "Reading"
    val question: String,
    val passage: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val weaknessTag: String
)

data class PlacementDiagnosisResult(
    val problems: List<String>,
    val tagNames: List<String>,
    val recommendedLevelId: Int
)

data class DailyWordDto(
    val dictionaryForm: String,
    val translation: String,
    val meaning: String,
    val romanized: String,
    val partOfSpeech: String,
    val politeForm: String = "None",
    val teForm: String = "None",
    val potentialForm: String = "None",
    val negationForm: String = "None",
    val potentialNegationForm: String = "None",
    val pastTense: String = "None",
    val negationPt: String = "None",
    val adverbial: String = "None",
    val example: String
)

data class QuizWrongReview(
    val questionNumber: Int,
    val question: String,
    val selectedOption: String?,
    val correctOption: String,
    val explanation: String
)

data class QuizResultSummary(
    val mode: QuizMode,
    val topicId: Int?,
    val topicTitle: String,
    val levId: Int,
    val scorePercent: Int,
    val correctCount: Int,
    val totalCount: Int,
    val skippedCount: Int,
    val passed: Boolean,
    val problems: List<String>,
    val wrongReviews: List<QuizWrongReview>
)

data class ReadingPassageQuiz(
    val title: String,
    val passage: String,
    val questions: List<QuizQuestion>
)
