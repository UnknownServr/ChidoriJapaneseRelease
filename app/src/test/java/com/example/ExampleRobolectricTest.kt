package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.ai.AiRepository
import com.example.data.ai.DailyWordDto
import com.example.data.ai.PlacementDiagnosisResult
import com.example.data.ai.QuizMode
import com.example.data.ai.QuizQuestion
import com.example.data.local.AppDatabase
import com.example.data.local.WeaknessWithTag
import com.example.data.repository.LearningRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    private lateinit var db: AppDatabase
    private lateinit var repository: LearningRepository

    private val sampleQuiz = List(8) { idx ->
        QuizQuestion(
            id = idx + 1,
            type = "Multiple Choices",
            question = "Sample Question ${idx + 1}",
            passage = null,
            options = listOf("A", "B", "C", "D"),
            correctIndex = 1,
            explanation = "Sample Explanation",
            weaknessTag = "N5_KANA"
        )
    }

    private val fakeAi = object : AiRepository {
        override suspend fun diagnosePlacementWeakness(
            scorePercent: Int,
            wrongTags: List<String>,
            wrongDetails: List<String>
        ) = PlacementDiagnosisResult(
            problems = listOf("Recognize certain Katakana"),
            tagNames = listOf("N5_KANA"),
            recommendedLevelId = 1
        )

        override suspend fun generateMilestoneQuiz(
            topicTitle: String,
            levelName: String,
            lessonSummary: String,
            activeWeaknessTags: List<String>,
            dailyVocabulary: List<String>
        ): List<QuizQuestion> = sampleQuiz

        override suspend fun generateRemedialQuiz(
            levelName: String,
            activeWeaknesses: List<WeaknessWithTag>
        ): List<QuizQuestion> = sampleQuiz

        override suspend fun generateDailyWords(
            topicTitle: String,
            levelName: String,
            existingWords: Set<String>
        ): List<DailyWordDto> = listOf(
            DailyWordDto(
                dictionaryForm = "食べる",
                translation = "to eat",
                meaning = "to eat",
                romanized = "taberu",
                partOfSpeech = "Verb",
                politeForm = "食べます",
                teForm = "食べて",
                potentialForm = "食べられる",
                negationForm = "食べない",
                potentialNegationForm = "食べられない",
                pastTense = "食べた",
                negationPt = "食べなかった",
                adverbial = "None",
                example = "りんごを食べる。\nI eat an apple."
            )
        )

        override suspend fun respondUserPrompt(
            prompt: String,
            currentTopicTitle: String?,
            userLevelName: String,
            activeWeaknesses: List<String>,
            chatHistory: List<com.example.data.local.ChatMessageEntity>
        ): String = "Explanation for $prompt"

        override suspend fun checkWritingFeedback(
            userText: String,
            userLevelName: String
        ): String = "Feedback for $userText"

        override suspend fun generateWritingTopic(
            userLevelName: String
        ): String = "Write about your daily routine."

        override suspend fun generateReadingPassageQuiz(
            userLevelName: String
        ): com.example.data.ai.ReadingPassageQuiz = com.example.data.ai.ReadingPassageQuiz(
            title = "私の一日",
            passage = "わたしは毎日 七時におきます。朝ごはんに パンとたまごを食べます。それから、コーヒーを飲みます。",
            questions = sampleQuiz
        )

        override suspend fun generateWordBankQuiz(
            wordsSummary: String,
            userLevelName: String
        ): List<QuizQuestion> = sampleQuiz
    }

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = LearningRepository(db, fakeAi)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Chidori Japanese", appName)
    }

    @Test
    fun `database seeds complete N5 N4 N3 curriculum and enforces 80 percent mastery gate`() = runBlocking {
        repository.registerUser("Jack_User1", 2005, 5, 12, "College Student")

        val n5Topics = db.topicDao().getTopicsByLevel(1)
        val n4Topics = db.topicDao().getTopicsByLevel(2)
        val n3Topics = db.topicDao().getTopicsByLevel(3)

        assertEquals(46, n5Topics.size)
        assertEquals(46, n4Topics.size)
        assertEquals(53, n3Topics.size)
        assertTrue(n5Topics[0].isUnlocked)
        assertFalse(n5Topics[1].isUnlocked)

        // Fail topic 1 with 50% (4/8) -> topic 2 remains locked
        val questions = repository.generateMilestoneQuiz(topicId = 1)
        val halfAnswers = questions.mapIndexed { idx, q ->
            idx to if (idx < 4) q.correctIndex else (q.correctIndex + 1) % 4
        }.toMap()
        val failResult = repository.submitQuizAttempt(
            mode = QuizMode.MILESTONE,
            topicId = 1,
            topicTitle = n5Topics[0].topicTitle,
            levId = 1,
            questions = questions,
            selectedAnswers = halfAnswers
        )
        assertEquals(50, failResult.scorePercent)
        assertFalse(failResult.passed)
        assertFalse(db.topicDao().getTopicById(2)!!.isUnlocked)

        // Pass topic 1 with 88% (7/8) -> topic 2 unlocks
        val passAnswers = questions.mapIndexed { idx, q ->
            idx to if (idx < 7) q.correctIndex else (q.correctIndex + 1) % 4
        }.toMap()
        val passResult = repository.submitQuizAttempt(
            mode = QuizMode.MILESTONE,
            topicId = 1,
            topicTitle = n5Topics[0].topicTitle,
            levId = 1,
            questions = questions,
            selectedAnswers = passAnswers
        )
        assertTrue(passResult.scorePercent >= 80)
        assertTrue(passResult.passed)
        assertTrue(db.topicDao().getTopicById(1)!!.isCompleted)
        assertTrue(db.topicDao().getTopicById(2)!!.isUnlocked)
    }
}
