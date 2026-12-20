package com.example.data.repository

import com.example.data.ai.AiRepository
import com.example.data.ai.DailyWordDto
import com.example.data.ai.QuizMode
import com.example.data.ai.QuizQuestion
import com.example.data.ai.QuizResultSummary
import com.example.data.ai.QuizWrongReview
import com.example.data.local.AppDatabase
import com.example.data.local.AttemptEntity
import com.example.data.local.ChatMessageEntity
import com.example.data.local.CurriculumTaxonomy
import com.example.data.local.LevelEntity
import com.example.data.local.PlacementQuestionItem
import com.example.data.local.ProgressEntity
import com.example.data.local.TopicContentEntity
import com.example.data.local.TopicEntity
import com.example.data.local.UserEntity
import com.example.data.local.WeaknessEntity
import com.example.data.local.WeaknessWithTag
import com.example.data.local.WordBankEntity
import com.example.data.local.WordBankSeedData
import com.example.util.DeveloperConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

data class PerformanceAnalytics(
    val masteryRatePercent: Double,
    val previousMasteryPercent: Double,
    val improvementDelta: Double,
    val intervalDays: Int,
    val encouragingMessage: String,
    val beforeDateLabel: String,
    val nowDateLabel: String
)

class LearningRepository(
    private val db: AppDatabase,
    private val aiRepository: AiRepository
) {
    companion object {
        const val MASTERY_GATE_THRESHOLD = 80.0

        fun evaluateMasteryGate(scorePercent: Double): Boolean = scorePercent >= MASTERY_GATE_THRESHOLD

        fun calculateMasteryRate(totalCorrect: Int, totalAttempts: Int): Double {
            if (totalAttempts <= 0) return 0.0
            return ((totalCorrect.toDouble() / totalAttempts.toDouble()) * 100.0).coerceIn(0.0, 100.0)
        }

        fun calculateImprovementDelta(masteryNow: Double, masteryBefore: Double): Double =
            masteryNow - masteryBefore

        fun calculateIntervalDays(lastAssessedAt: Long?, currentAt: Long): Int {
            if (lastAssessedAt == null || currentAt <= lastAssessedAt) return 0
            val diffMs = currentAt - lastAssessedAt
            return (diffMs / (1000L * 60L * 60L * 24L)).toInt()
        }
    }

    suspend fun initializeDatabase() {
        AppDatabase.ensureSeeded(db)
    }

    fun observeUser(): Flow<UserEntity?> = db.userDao().observeUser()

    fun observeLevels(): Flow<List<LevelEntity>> = db.levelDao().observeAllLevels()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun observeProgressForActiveUser(): Flow<List<ProgressEntity>> =
        db.userDao().observeUser().flatMapLatest { user ->
            if (user == null) emptyFlow() else db.progressDao().observeProgress(user.userId)
        }.map { list ->
            if (!DeveloperConfig.alllock) list.map { it.copy(isUnlocked = true) } else list
        }

    fun observeTopicsByLevel(levId: Int): Flow<List<TopicEntity>> =
        db.topicDao().observeTopicsByLevel(levId).map { list ->
            if (!DeveloperConfig.alllock) list.map { it.copy(isUnlocked = true) } else list
        }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun observeWeaknessesForActiveUser(): Flow<List<WeaknessWithTag>> =
        db.userDao().observeUser().flatMapLatest { user ->
            if (user == null) emptyFlow() else db.weaknessDao().observeWeaknessesWithTag(user.userId)
        }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun observeAttemptsForActiveUser(): Flow<List<AttemptEntity>> =
        db.userDao().observeUser().flatMapLatest { user ->
            if (user == null) emptyFlow() else db.attemptDao().observeAttempts(user.userId)
        }

    fun observeAllWords(): Flow<List<WordBankEntity>> = db.wordBankDao().observeAllWords()

    fun observeChatMessages(): Flow<List<ChatMessageEntity>> = db.chatMessageDao().observeAllMessages()

    suspend fun clearChatMessages() = db.chatMessageDao().clearAll()

    suspend fun getTopicWithContent(topicId: Int): Pair<TopicEntity?, List<TopicContentEntity>> {
        val topic = db.topicDao().getTopicById(topicId)
        val unlockedTopic = if (!DeveloperConfig.alllock) topic?.copy(isUnlocked = true) else topic
        val contents = db.topicContentDao().getContentsForTopic(topicId)
        return unlockedTopic to contents
    }

    suspend fun getWordById(wordId: Int): WordBankEntity? = db.wordBankDao().getWordById(wordId)

    suspend fun deleteWord(wordId: Int) = db.wordBankDao().deleteWord(wordId)

    suspend fun registerUser(
        username: String,
        birthYear: Int,
        birthMonth: Int,
        birthDay: Int,
        eduLev: String
    ): UserEntity {
        initializeDatabase()
        val existing = db.userDao().getUser()
        val user = UserEntity(
            userId = existing?.userId ?: 0,
            username = username.trim(),
            birthYear = birthYear,
            birthMonth = birthMonth,
            birthDay = birthDay,
            eduLev = eduLev,
            placementQuizScore = existing?.placementQuizScore ?: 0,
            role = "student",
            previousMastery = existing?.previousMastery,
            lastAssessedAt = existing?.lastAssessedAt,
            levId = existing?.levId ?: 1
        )
        val insertedId = db.userDao().insertUser(user).toInt()
        val saved = db.userDao().getUser() ?: user.copy(userId = insertedId)

        if (db.progressDao().getProgressForUser(saved.userId).isEmpty()) {
            db.progressDao().insertAll(
                listOf(
                    ProgressEntity(userId = saved.userId, levId = 1, progressPercentage = 0.0, isUnlocked = true),
                    ProgressEntity(userId = saved.userId, levId = 2, progressPercentage = 0.0, isUnlocked = false),
                    ProgressEntity(userId = saved.userId, levId = 3, progressPercentage = 0.0, isUnlocked = false)
                )
            )
        }
        return saved
    }

    suspend fun updateEducationLevel(newEduLev: String) {
        val user = db.userDao().getUser() ?: return
        db.userDao().updateUser(user.copy(eduLev = newEduLev))
    }

    suspend fun updateUserProfile(newUsername: String, newEduLev: String) {
        val user = db.userDao().getUser() ?: return
        val trimmed = newUsername.trim()
        val validName = if (trimmed.isNotEmpty()) trimmed else user.username
        db.userDao().updateUser(user.copy(username = validName, eduLev = newEduLev))
    }

    suspend fun completePlacementQuiz(
        questions: List<PlacementQuestionItem>,
        selectedAnswers: Map<Int, Int>
    ): QuizResultSummary {
        val user = db.userDao().getUser() ?: error("User must be registered before placement quiz")
        val now = System.currentTimeMillis()

        var correct = 0
        var skipped = 0
        val wrongTags = mutableListOf<String>()
        val wrongDetails = mutableListOf<String>()
        val wrongReviews = mutableListOf<QuizWrongReview>()

        questions.forEachIndexed { idx, q ->
            val ans = selectedAnswers[idx]
            if (ans == null) {
                skipped++
                wrongTags += q.weaknessTag
                wrongDetails += "Skipped Q${idx + 1} (${q.levelLabel}): ${q.question}"
                wrongReviews += QuizWrongReview(
                    questionNumber = idx + 1,
                    question = q.question,
                    selectedOption = "Skipped (I'm Not Sure)",
                    correctOption = q.options[q.correctIndex],
                    explanation = q.explanation
                )
            } else if (ans == q.correctIndex) {
                correct++
            } else {
                wrongTags += q.weaknessTag
                wrongDetails += "Wrong Q${idx + 1} (${q.levelLabel}): Chose '${q.options[ans]}' instead of '${q.options[q.correctIndex]}'"
                wrongReviews += QuizWrongReview(
                    questionNumber = idx + 1,
                    question = q.question,
                    selectedOption = q.options[ans],
                    correctOption = q.options[q.correctIndex],
                    explanation = q.explanation
                )
            }
        }

        val scorePercent = ((correct.toDouble() / questions.size.toDouble()) * 100.0).roundToInt()
        val diagnosis = aiRepository.diagnosePlacementWeakness(scorePercent, wrongTags, wrongDetails)

        db.userDao().updateUser(
            user.copy(
                placementQuizScore = scorePercent,
                previousMastery = scorePercent.toDouble(),
                lastAssessedAt = now,
                levId = 1
            )
        )

        db.attemptDao().insertAttempt(
            AttemptEntity(
                userId = user.userId,
                topicId = null,
                quizType = QuizMode.PLACEMENT.name,
                score = scorePercent,
                totalQuestions = questions.size,
                skippedCount = skipped,
                status = true,
                attemptedAt = now
            )
        )

        // Persist initial weaknesses identified from Placement Quiz
        val allTags = db.weaknessTagDao().getAllTags().associateBy { it.tagName }
        val problemsToSave = if (wrongDetails.isNotEmpty()) diagnosis.problems else emptyList()
        problemsToSave.forEachIndexed { idx, problemText ->
            val tagName = diagnosis.tagNames.getOrNull(idx) ?: wrongTags.getOrNull(idx) ?: "VOCABULARY"
            val tagEntity = allTags[tagName] ?: allTags["VOCABULARY"]
            if (tagEntity != null) {
                val existing = db.weaknessDao().findMatching(user.userId, tagEntity.tagId, problemText)
                if (existing == null) {
                    db.weaknessDao().insertWeakness(
                        WeaknessEntity(
                            userId = user.userId,
                            tagId = tagEntity.tagId,
                            weaknessContent = problemText,
                            isMastered = false,
                            wrongAttempt = 1,
                            correctAttempt = 0
                        )
                    )
                }
            }
        }

        return QuizResultSummary(
            mode = QuizMode.PLACEMENT,
            topicId = null,
            topicTitle = "Placement Diagnostic",
            levId = 1,
            scorePercent = scorePercent,
            correctCount = correct,
            totalCount = questions.size,
            skippedCount = skipped,
            passed = true,
            problems = diagnosis.problems,
            wrongReviews = wrongReviews
        )
    }

    suspend fun generateMilestoneQuiz(topicId: Int): List<QuizQuestion> {
        val user = db.userDao().getUser()
        val topic = db.topicDao().getTopicById(topicId) ?: error("Topic not found")
        val levels = db.levelDao().getAllLevels().associateBy { it.levId }
        val levelName = levels[topic.levId]?.levName ?: "JLPT N5"
        val contents = db.topicContentDao().getContentsForTopic(topicId)
        val isFinalExam = topic.topicTitle.contains("Final Examination", ignoreCase = true)
        val summary = if (isFinalExam) {
            val allTopics = db.topicDao().getTopicsByLevel(topic.levId)
                .filter { !it.topicTitle.contains("Final Examination", ignoreCase = true) }
                .joinToString(", ") { it.topicTitle }
            "Comprehensive Level $levelName Topics Coverage: $allTopics"
        } else {
            val lessonText = contents.joinToString("\n\n") { "[${it.contentType}] ${it.textContent}" }
            if (lessonText.isNotBlank()) lessonText else "Topic Title: ${topic.topicTitle}"
        }
        val activeTags = if (user != null) {
            db.weaknessDao().getWeaknessesWithTag(user.userId)
                .filter { !it.isMastered }
                .map { it.tagName }
                .distinct()
        } else emptyList()

        val dailyWords = db.wordBankDao().getWordsForTopic(topicId).map { it.dictionaryForm }

        return aiRepository.generateMilestoneQuiz(
            topicTitle = topic.topicTitle,
            levelName = levelName,
            lessonSummary = summary,
            activeWeaknessTags = activeTags,
            dailyVocabulary = dailyWords
        )
    }

    suspend fun generateRemedialQuiz(): Pair<Int, List<QuizQuestion>> {
        val user = db.userDao().getUser() ?: error("User not found")
        val levels = db.levelDao().getAllLevels().associateBy { it.levId }
        val levelName = levels[user.levId]?.levName ?: "JLPT N5"
        val activeWeaknesses = db.weaknessDao().getWeaknessesWithTag(user.userId)
            .filter { !it.isMastered }
        val questions = aiRepository.generateRemedialQuiz(levelName, activeWeaknesses)
        return user.levId to questions
    }

    suspend fun generateReadingPassageQuiz(): com.example.data.ai.ReadingPassageQuiz {
        val user = db.userDao().getUser()
        val levels = db.levelDao().getAllLevels().associateBy { it.levId }
        val levelName = levels[user?.levId ?: 1]?.levName ?: "JLPT N5"
        return try {
            aiRepository.generateReadingPassageQuiz(levelName)
        } catch (_: Exception) {
            getFallbackReadingQuiz(levelName)
        }
    }

    private fun getFallbackReadingQuiz(levelName: String): com.example.data.ai.ReadingPassageQuiz {
        val fallbacks = listOf(
            com.example.data.ai.ReadingPassageQuiz(
                title = "私の一日",
                passage = "わたしは毎日 七時におきます。朝ごはんに パンとたまごを食べます。それから、コーヒーを飲みます。八時にうちを出て、電車で会社へ行きます。仕事は九時から五時までです。夜はうちで本を読んだり、テレビを見たりします。とても たのしいです。",
                questions = listOf(
                    QuizQuestion(1, "Reading", "What time does the speaker wake up every morning?", null, listOf("6:00 AM", "7:00 AM", "8:00 AM", "9:00 AM"), 1, "The text states わたしは毎日 七時におきます (I wake up at 7:00 every morning).", "READING_COMPREHENSION"),
                    QuizQuestion(2, "Reading", "What does the speaker have for breakfast?", null, listOf("Bread & Egg", "Rice & Fish", "Coffee & Toast", "Apple & Milk"), 0, "The speaker said 朝ごはんに パンと たまごを 食べます, while パン and たまご is bread and egg.", "READING_COMPREHENSION"),
                    QuizQuestion(3, "Reading", "How does the speaker commute to the office?", null, listOf("On foot", "By bus", "By train", "By bicycle"), 2, "The text mentions 電車で会社へ行きます (I go to the company by train).", "READING_COMPREHENSION"),
                    QuizQuestion(4, "Reading", "What time does the speaker leave home?", null, listOf("7:00 AM", "8:00 AM", "8:30 AM", "9:00 AM"), 1, "The text says 八時にうちを出て (leaves home at 8:00).", "READING_COMPREHENSION"),
                    QuizQuestion(5, "Reading", "What are the speaker's work hours?", null, listOf("8:00 to 4:00", "9:00 to 5:00", "9:00 to 6:00", "10:00 to 6:00"), 1, "The passage specifies 仕事は九時から五時までです (Work is from 9:00 to 5:00).", "READING_COMPREHENSION"),
                    QuizQuestion(6, "Reading", "What does the speaker drink after breakfast?", null, listOf("Green tea", "Milk", "Coffee", "Water"), 2, "The text says コーヒーを飲みます (drinks coffee).", "READING_COMPREHENSION"),
                    QuizQuestion(7, "Reading", "What does the speaker do at home at night?", null, listOf("Reads books & watches TV", "Studies Japanese & cooks", "Plays games & listens to music", "Sleeps early"), 0, "The text states 本を読んだり、テレビを見たりします (reads books and watches TV).", "READING_COMPREHENSION"),
                    QuizQuestion(8, "Reading", "How does the speaker feel about their daily life?", null, listOf("Bored", "Tired", "Very fun / enjoyable", "Busy"), 2, "The final sentence says とても たのしいです (It is very fun/enjoyable).", "READING_COMPREHENSION")
                )
            ),
            com.example.data.ai.ReadingPassageQuiz(
                title = "日本の旅行",
                passage = "先週、友達と京都へ行きました。新幹線で行きました。京都には古いお寺やきれいな庭がたくさんありました。昼ごはんに美味しい抹茶アイスを食べました。写真をたくさん撮りました。とても素晴らしい旅行でした。",
                questions = listOf(
                    QuizQuestion(1, "Reading", "Where did the speaker go last week?", null, listOf("Tokyo", "Kyoto", "Osaka", "Hokkaido"), 1, "The text says 友達と京都へ行きました (went to Kyoto with a friend).", "READING_COMPREHENSION"),
                    QuizQuestion(2, "Reading", "How did they travel to Kyoto?", null, listOf("By airplane", "By bus", "By Shinkansen (Bullet train)", "By car"), 2, "The text states 新幹線で行きました (went by Shinkansen).", "READING_COMPREHENSION"),
                    QuizQuestion(3, "Reading", "What did they see in Kyoto?", null, listOf("Skyscrapers & malls", "Old temples & beautiful gardens", "Beaches & mountains", "Amusement parks"), 1, "The text mentions 古いお寺やきれいな庭 (old temples and beautiful gardens).", "READING_COMPREHENSION"),
                    QuizQuestion(4, "Reading", "What did they eat for lunch?", null, listOf("Ramen", "Matcha ice cream", "Sushi", "Tempura"), 1, "The text states 抹茶アイスを食べました (ate matcha ice cream).", "READING_COMPREHENSION"),
                    QuizQuestion(5, "Reading", "Who did the speaker go with?", null, listOf("Family", "Teacher", "Friend", "Alone"), 2, "The text says 友達と (with a friend).", "READING_COMPREHENSION"),
                    QuizQuestion(6, "Reading", "What activity did they do a lot?", null, listOf("Shopped", "Took photos", "Swam", "Rode bicycles"), 1, "The text says 写真をたくさん撮りました (took many photos).", "READING_COMPREHENSION"),
                    QuizQuestion(7, "Reading", "When did this trip happen?", null, listOf("Yesterday", "Last week", "Last month", "Last year"), 1, "The first word is 先週 (last week).", "READING_COMPREHENSION"),
                    QuizQuestion(8, "Reading", "What was the overall impression of the trip?", null, listOf("Wonderful", "Exhausting", "Expensive", "Short"), 0, "The sentence ends with とても素晴らしい旅行でした (It was a wonderful trip).", "READING_COMPREHENSION")
                )
            )
        )
        return fallbacks.random()
    }

    suspend fun generateWordBankQuiz(): List<QuizQuestion> {
        val user = db.userDao().getUser()
        val levels = db.levelDao().getAllLevels().associateBy { it.levId }
        val levelName = levels[user?.levId ?: 1]?.levName ?: "JLPT N5"
        val words = db.wordBankDao().getAllWords()
        val wordsSummary = if (words.isNotEmpty()) {
            words.joinToString("\n") { "- ${it.dictionaryForm} (${it.romanized}): ${it.translation} [POS: ${it.partOfSpeech}, Te: ${it.teForm}, PastNeg: ${it.negationPt}]" }
        } else {
            "- 食べる (taberu): to eat [Verb, Te: 食べて, PastNeg: 食べなかった]\n- 飲む (nomu): to drink [Verb, Te: 飲んで, PastNeg: 飲まなかった]"
        }

        return try {
            aiRepository.generateWordBankQuiz(wordsSummary, levelName)
        } catch (_: Exception) {
            getFallbackWordBankQuiz()
        }
    }

    private fun getFallbackWordBankQuiz(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(1, "Multiple Choices", "What is the correct te-form of 食べる (taberu)?", null, listOf("食べなくて", "食べて", "食べた", "食べられる"), 1, "The te-form of Ichidan verb 食べる is 食べて (tabete).", "N5_VERB_TE_FORM"),
            QuizQuestion(2, "Multiple Choices", "What is the past negation (past negative) form of 飲む (nomu)?", null, listOf("飲まない", "飲まなかった", "飲んで", "飲める"), 1, "The past negative form of 飲む is 飲まなかった (nomanakatta).", "N5_VERB_CONJUGATION"),
            QuizQuestion(3, "Multiple Choices", "What does 友達 (tomodachi) mean?", null, listOf("Family", "Teacher", "Friend", "Student"), 2, "友達 (tomodachi) means friend.", "VOCABULARY"),
            QuizQuestion(4, "Multiple Choices", "What is the polite form (masu-form) of 行く (iku)?", null, listOf("行きます", "行かない", "行った", "行って"), 0, "The polite form of 行く is 行きます (ikimasu).", "N5_VERB_CONJUGATION"),
            QuizQuestion(5, "Multiple Choices", "What does 読む (yomu) mean?", null, listOf("To write", "To read", "To listen", "To speak"), 1, "読む (yomu) means to read.", "VOCABULARY"),
            QuizQuestion(6, "Multiple Choices", "What is the potential form of 話す (hanasu)?", null, listOf("話せる", "話せない", "話して", "話された"), 0, "The potential form of Godan verb 話す is 話せる (hanaseru - can speak).", "N4_POTENTIAL_FORM"),
            QuizQuestion(7, "Multiple Choices", "What is the polite negative form of 買う (kau)?", null, listOf("買います", "買いません", "買った", "買わない"), 1, "The polite negative form of 買う is 買いません (kaimasen).", "N5_VERB_CONJUGATION"),
            QuizQuestion(8, "Multiple Choices", "What does 勉強 (benkyou) mean?", null, listOf("Rest", "Study", "Exercise", "Work"), 1, "勉強 (benkyou) means study.", "VOCABULARY"),
            QuizQuestion(9, "Multiple Choices", "What is the te-form of する (suru)?", null, listOf("して", "しない", "した", "できる"), 0, "する is an irregular verb whose te-form is して (shite).", "N5_VERB_TE_FORM"),
            QuizQuestion(10, "Multiple Choices", "What is the past tense of あつい (atsui - hot)?", null, listOf("あついくない", "あつかった", "あつくて", "あつくない"), 1, "The past tense of い-adjective あつい is あつかった (atsukatta).", "N5_ADJECTIVES")
        )
    }

    suspend fun submitQuizAttempt(
        mode: QuizMode,
        topicId: Int?,
        topicTitle: String,
        levId: Int,
        questions: List<QuizQuestion>,
        selectedAnswers: Map<Int, Int>
    ): QuizResultSummary {
        val user = db.userDao().getUser() ?: error("User not found")
        val now = System.currentTimeMillis()
        val allTags = db.weaknessTagDao().getAllTags().associateBy { it.tagName }

        var correct = 0
        var skipped = 0
        val wrongReviews = mutableListOf<QuizWrongReview>()
        val spottedProblems = mutableListOf<String>()

        questions.forEachIndexed { idx, q ->
            val ans = selectedAnswers[idx]
            val tagEntity = allTags[q.weaknessTag] ?: allTags["VOCABULARY"]

            if (ans == q.correctIndex) {
                correct++
                // Increment correctAttempt for matching active weakness
                if (tagEntity != null) {
                    val existing = db.weaknessDao().findByTag(user.userId, tagEntity.tagId)
                    if (existing != null && !existing.isMastered) {
                        val nextCorrect = existing.correctAttempt + 1
                        val rate = calculateMasteryRate(nextCorrect, nextCorrect + existing.wrongAttempt)
                        db.weaknessDao().updateWeakness(
                            existing.copy(
                                correctAttempt = nextCorrect,
                                isMastered = rate >= 70.0 && nextCorrect >= 2
                            )
                        )
                    }
                }
            } else {
                if (ans == null) skipped++
                wrongReviews += QuizWrongReview(
                    questionNumber = idx + 1,
                    question = q.question,
                    selectedOption = ans?.let { q.options.getOrNull(it) } ?: "Skipped",
                    correctOption = q.options[q.correctIndex],
                    explanation = q.explanation
                )
                val problemLine = "${q.type}: ${q.explanation.take(90)}"
                spottedProblems += problemLine

                if (tagEntity != null) {
                    val existing = db.weaknessDao().findByTag(user.userId, tagEntity.tagId)
                    if (existing != null) {
                        db.weaknessDao().updateWeakness(
                            existing.copy(
                                wrongAttempt = existing.wrongAttempt + 1,
                                isMastered = false
                            )
                        )
                    } else {
                        db.weaknessDao().insertWeakness(
                            WeaknessEntity(
                                userId = user.userId,
                                tagId = tagEntity.tagId,
                                weaknessContent = tagFriendlyLabel(q.weaknessTag, topicTitle),
                                isMastered = false,
                                wrongAttempt = 1,
                                correctAttempt = 0
                            )
                        )
                    }
                }
            }
        }

        val scorePercent = ((correct.toDouble() / questions.size.toDouble()) * 100.0).roundToInt()
        val passed = evaluateMasteryGate(scorePercent.toDouble())

        db.attemptDao().insertAttempt(
            AttemptEntity(
                userId = user.userId,
                topicId = topicId,
                quizType = mode.name,
                score = scorePercent,
                totalQuestions = questions.size,
                skippedCount = skipped,
                status = passed,
                attemptedAt = now
            )
        )

        // Update longitudinal previous_mastery snapshot if needed
        val currentMastery = computeOverallMasteryNow(user.userId, user.placementQuizScore)
        if (user.previousMastery == null) {
            db.userDao().updateUser(user.copy(previousMastery = currentMastery, lastAssessedAt = now))
        }

        // Apply 80% Mastery Gate progression for Milestone quizzes
        if (mode == QuizMode.MILESTONE && passed && topicId != null) {
            val levelTopics = db.topicDao().getTopicsByLevel(levId)
            val currentIdx = levelTopics.indexOfFirst { it.topicId == topicId }
            if (currentIdx != -1) {
                val currentTopic = levelTopics[currentIdx]
                db.topicDao().updateTopic(currentTopic.copy(isCompleted = true, isUnlocked = true))

                val nextTopic = levelTopics.getOrNull(currentIdx + 1)
                if (nextTopic != null) {
                    db.topicDao().updateTopic(nextTopic.copy(isUnlocked = true))
                } else {
                    // Final Examination passed -> unlock next JLPT level!
                    val nextLevId = (levId + 1).coerceAtMost(3)
                    if (nextLevId > levId) {
                        val nextProgress = db.progressDao().getProgressForLevel(user.userId, nextLevId)
                        if (nextProgress != null && !nextProgress.isUnlocked) {
                            db.progressDao().updateProgress(nextProgress.copy(isUnlocked = true))
                        }
                        val nextLevelTopics = db.topicDao().getTopicsByLevel(nextLevId)
                        nextLevelTopics.firstOrNull()?.let { first ->
                            db.topicDao().updateTopic(first.copy(isUnlocked = true))
                        }
                        if (user.levId < nextLevId) {
                            db.userDao().updateUser(db.userDao().getUser()!!.copy(levId = nextLevId))
                        }
                    }
                }

                // Recompute level progress percentage
                val refreshedTopics = db.topicDao().getTopicsByLevel(levId)
                val completedCount = refreshedTopics.count { it.isCompleted }
                val pct = if (refreshedTopics.isEmpty()) 0.0 else (completedCount.toDouble() / refreshedTopics.size.toDouble()) * 100.0
                val progress = db.progressDao().getProgressForLevel(user.userId, levId)
                if (progress != null) {
                    db.progressDao().updateProgress(progress.copy(progressPercentage = pct))
                }
            }
        }

        val summaryProblems = if (spottedProblems.isNotEmpty()) {
            spottedProblems.distinct().take(3)
        } else {
            listOf("Great mastery! No critical gaps detected in this assessment.")
        }

        return QuizResultSummary(
            mode = mode,
            topicId = topicId,
            topicTitle = topicTitle,
            levId = levId,
            scorePercent = scorePercent,
            correctCount = correct,
            totalCount = questions.size,
            skippedCount = skipped,
            passed = passed,
            problems = summaryProblems,
            wrongReviews = wrongReviews
        )
    }

    suspend fun getDailyWordsForTopic(topicId: Int, forceRefresh: Boolean = false): List<WordBankEntity> {
        val topic = db.topicDao().getTopicById(topicId) ?: return emptyList()
        if (!topic.hasDailyWords) return emptyList()

        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        if (!forceRefresh) {
            val cachedToday = db.wordBankDao().getDailyWordsForTopicAndDate(topicId, today)
            if (cachedToday.isNotEmpty()) return cachedToday.take(5)
        }

        val existingForms = db.wordBankDao().getWordsByLevel(topic.levId).map { it.dictionaryForm }.toSet()
        val levelName = db.levelDao().getAllLevels().find { it.levId == topic.levId }?.levName ?: "JLPT N5"
        val generated = try {
            aiRepository.generateDailyWords(topic.topicTitle, levelName, existingForms)
        } catch (_: Exception) {
            emptyList()
        }

        val savedEntities = mutableListOf<WordBankEntity>()
        generated.forEach { dto ->
            val existing = db.wordBankDao().findByDictionaryForm(dto.dictionaryForm)
            if (existing != null) {
                val updated = existing.copy(topicId = topicId, savedDate = today)
                db.wordBankDao().insertWord(updated)
                savedEntities += updated
            } else {
                val entity = WordBankEntity(
                    levId = topic.levId,
                    topicId = topicId,
                    savedDate = today,
                    dictionaryForm = dto.dictionaryForm,
                    translation = dto.translation,
                    meaning = dto.meaning,
                    romanized = dto.romanized,
                    partOfSpeech = dto.partOfSpeech,
                    politeForm = dto.politeForm,
                    teForm = dto.teForm,
                    potentialForm = dto.potentialForm,
                    negationForm = dto.negationForm,
                    potentialNegationForm = dto.potentialNegationForm,
                    pastTense = dto.pastTense,
                    negationPt = dto.negationPt,
                    adverbial = dto.adverbial,
                    example = dto.example
                )
                val id = db.wordBankDao().insertWord(entity).toInt()
                savedEntities += entity.copy(wordId = id)
            }
        }
        return savedEntities.take(5)
    }

    suspend fun sendAiTutorPrompt(
        prompt: String,
        currentTopicTitle: String?,
        saveToChatHistory: Boolean = true
    ): String {
        val user = db.userDao().getUser()
        val levelName = if (user != null) {
            db.levelDao().getAllLevels().find { it.levId == user.levId }?.levName ?: "JLPT N5"
        } else "JLPT N5"

        val activeWeaknesses = if (user != null) {
            db.weaknessDao().getWeaknessesWithTag(user.userId)
                .filter { !it.isMastered }
                .map { it.weaknessContent }
        } else emptyList()

        if (saveToChatHistory) {
            db.chatMessageDao().insertMessage(
                ChatMessageEntity(isUser = true, content = prompt, createdAt = System.currentTimeMillis())
            )
        }

        val reply = aiRepository.respondUserPrompt(
            prompt = prompt,
            currentTopicTitle = currentTopicTitle,
            userLevelName = levelName,
            activeWeaknesses = activeWeaknesses
        )

        if (saveToChatHistory) {
            db.chatMessageDao().insertMessage(
                ChatMessageEntity(isUser = false, content = reply, createdAt = System.currentTimeMillis() + 1)
            )
        }
        return reply
    }

    suspend fun computeAnalytics(user: UserEntity): PerformanceAnalytics {
        val masteryNow = computeOverallMasteryNow(user.userId, user.placementQuizScore)
        val masteryBefore = user.previousMastery ?: user.placementQuizScore.toDouble()
        val delta = calculateImprovementDelta(masteryNow, masteryBefore)
        val attempts = db.attemptDao().getAttempts(user.userId)
        val now = attempts.firstOrNull()?.attemptedAt ?: System.currentTimeMillis()
        val beforeTs = user.lastAssessedAt ?: attempts.lastOrNull()?.attemptedAt ?: now
        val interval = calculateIntervalDays(beforeTs, now)

        val fmt = SimpleDateFormat("dd MMM yy", Locale.US)
        val beforeLabel = fmt.format(Date(beforeTs))
        val nowLabel = fmt.format(Date(now))

        val message = when {
            delta >= 15.0 -> "Great job!! You improved by ${delta.roundToInt()}% since your baseline. Keep this momentum going!"
            delta > 0.0 -> "Nice progress! You improved by ${delta.roundToInt()}%. Try a Remedial Quiz to unlock +15% mastery!"
            masteryNow >= 80.0 -> "Strong consistency! Maintain your ${masteryNow.roundToInt()}% mastery as you advance levels."
            else -> "Keep practicing! Review your spotted weaknesses and tap TEST ME to boost your mastery."
        }

        return PerformanceAnalytics(
            masteryRatePercent = masteryNow,
            previousMasteryPercent = masteryBefore,
            improvementDelta = delta,
            intervalDays = interval,
            encouragingMessage = message,
            beforeDateLabel = beforeLabel,
            nowDateLabel = nowLabel
        )
    }

    private suspend fun computeOverallMasteryNow(userId: Int, placementScore: Int): Double {
        val attempts = db.attemptDao().getAttempts(userId).filter { it.quizType != QuizMode.PLACEMENT.name }
        if (attempts.isEmpty()) return placementScore.toDouble()
        val totalCorrect = attempts.sumOf { (it.score * it.totalQuestions) / 100 }
        val totalQuestions = attempts.sumOf { it.totalQuestions }
        return calculateMasteryRate(totalCorrect, totalQuestions)
    }

    private fun tagFriendlyLabel(tagName: String, topicTitle: String): String = when (tagName) {
        "N5_KANA" -> "Recognize Hiragana & Katakana accurately ($topicTitle)"
        "N5_KANJI" -> "Understand Onyomi and Kunyomi readings ($topicTitle)"
        "N5_PARTICLES" -> "Differentiate particles in $topicTitle"
        "N5_VERB_TE_FORM" -> "Conjugate て-form accurately ($topicTitle)"
        "N5_VERB_CONJUGATION" -> "Master verb conjugation rules in $topicTitle"
        "N5_ADJECTIVES" -> "Conjugate い/な adjectives in $topicTitle"
        "N4_POTENTIAL_FORM" -> "Understand Potential Form patterns"
        "N4_PASSIVE_CAUSATIVE" -> "Distinguish Passive & Causative verb forms"
        "N4_CONDITIONALS" -> "Apply N4 conditional clauses accurately"
        "N4_GIVING_RECEIVING" -> "Differentiate あげる, くれる, and もらう"
        "N3_KEIGO" -> "Apply Sonkeigo & Kenjougo honorifics"
        "N3_MODAL_AUXILIARIES" -> "Distinguish N3 modality expressions"
        "N3_CONNECTORS" -> "Apply formal N3 discourse connectors"
        "READING_COMPREHENSION" -> "Comprehend passage details in $topicTitle"
        else -> "Strengthen vocabulary recall in $topicTitle"
    }
}
