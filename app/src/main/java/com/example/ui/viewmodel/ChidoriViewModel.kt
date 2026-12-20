package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.GeminiAPIService
import com.example.data.ai.GeminiRepository
import com.example.data.ai.QuizMode
import com.example.data.ai.QuizQuestion
import com.example.data.ai.QuizResultSummary
import com.example.data.local.AppDatabase
import com.example.data.local.ChatMessageEntity
import com.example.data.local.CurriculumTaxonomy
import com.example.data.local.LevelEntity
import com.example.data.local.ProgressEntity
import com.example.data.local.TopicContentEntity
import com.example.data.local.TopicEntity
import com.example.data.local.UserEntity
import com.example.data.local.WeaknessWithTag
import com.example.data.local.WordBankEntity
import com.example.data.preferences.UserPreferences
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.LearningRepository
import com.example.data.repository.PerformanceAnalytics
import com.example.notifications.StudyReminderScheduler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingDraft(
    val username: String = "",
    val birthYear: Int? = null,
    val birthMonth: Int? = null,
    val birthDay: Int? = null,
    val eduLev: String = "",
    val errorMessage: String? = null
)

data class QuizSessionState(
    val isLoading: Boolean = false,
    val mode: QuizMode = QuizMode.PLACEMENT,
    val topicId: Int? = null,
    val topicTitle: String = "",
    val levId: Int = 1,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val isSubmitting: Boolean = false,
    val result: QuizResultSummary? = null,
    val error: String? = null
)

data class LessonUiState(
    val isLoading: Boolean = false,
    val topic: TopicEntity? = null,
    val contents: List<TopicContentEntity> = emptyList(),
    val dailyWords: List<WordBankEntity> = emptyList(),
    val isDailyWordsLoading: Boolean = false,
    val inlineAiQuery: String? = null,
    val inlineAiResponse: String? = null,
    val isInlineAiLoading: Boolean = false
)

data class WritingSessionState(
    val text: String = "",
    val feedback: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val writingTopic: String = "Introduce yourself...",
    val isTopicLoading: Boolean = false
)

enum class ReadingStage {
    INTRO,
    QUIZ,
    RESULT
}

data class ReadingState(
    val stage: ReadingStage = ReadingStage.INTRO,
    val isLoading: Boolean = false,
    val readingQuiz: com.example.data.ai.ReadingPassageQuiz? = null,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val timerSeconds: Int = 90,
    val isSubmitting: Boolean = false,
    val resultScorePercent: Int = 0,
    val resultCorrectCount: Int = 0,
    val resultTotalCount: Int = 8,
    val resultProblems: List<String> = emptyList(),
    val error: String? = null
)

enum class WordBankQuizStage {
    INTRO,
    QUIZ,
    RESULT
}

data class WordBankQuizState(
    val stage: WordBankQuizStage = WordBankQuizStage.INTRO,
    val isLoading: Boolean = false,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val resultScorePercent: Int = 0,
    val resultCorrectCount: Int = 0,
    val resultTotalCount: Int = 10,
    val resultProblems: List<String> = emptyList(),
    val error: String? = null
)

class ChidoriViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val prefsRepo = UserPreferencesRepository(application)
    private val aiRepository = GeminiRepository(GeminiAPIService())
    private val repository = LearningRepository(db, aiRepository)

    private val _isDbReady = MutableStateFlow(false)
    val isDbReady: StateFlow<Boolean> = _isDbReady.asStateFlow()

    val user: StateFlow<UserEntity?> = repository.observeUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val levels: StateFlow<List<LevelEntity>> = repository.observeLevels()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val progressList: StateFlow<List<ProgressEntity>> = repository.observeProgressForActiveUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val weaknesses: StateFlow<List<WeaknessWithTag>> = repository.observeWeaknessesForActiveUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val wordBank: StateFlow<List<WordBankEntity>> = repository.observeAllWords()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val chatMessages: StateFlow<List<ChatMessageEntity>> = repository.observeChatMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserPreferences())

    private val _onboarding = MutableStateFlow(OnboardingDraft())
    val onboarding: StateFlow<OnboardingDraft> = _onboarding.asStateFlow()

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    private val _lessonState = MutableStateFlow(LessonUiState())
    val lessonState: StateFlow<LessonUiState> = _lessonState.asStateFlow()

    private val _selectedWord = MutableStateFlow<WordBankEntity?>(null)
    val selectedWord: StateFlow<WordBankEntity?> = _selectedWord.asStateFlow()

    private val _isSendingChat = MutableStateFlow(false)
    val isSendingChat: StateFlow<Boolean> = _isSendingChat.asStateFlow()

    private val _analytics = MutableStateFlow<PerformanceAnalytics?>(null)
    val analytics: StateFlow<PerformanceAnalytics?> = _analytics.asStateFlow()

    private val _writingState = MutableStateFlow(WritingSessionState())
    val writingState: StateFlow<WritingSessionState> = _writingState.asStateFlow()

    private val _readingState = MutableStateFlow(ReadingState())
    val readingState: StateFlow<ReadingState> = _readingState.asStateFlow()

    private val _wordBankQuizState = MutableStateFlow(WordBankQuizState())
    val wordBankQuizState: StateFlow<WordBankQuizState> = _wordBankQuizState.asStateFlow()

    private val n5Topics = listOf(
        "Introduce yourself",
        "Describe your family",
        "What is in your room?",
        "Describe your favorite food",
        "What do you do every day?"
    )
    private val n4Topics = listOf(
        "Talk about your hobby...",
        "Describe your weekend plans...",
        "Why are you studying Japanese?",
        "Describe a place you want to visit..."
    )
    private val n3Topics = listOf(
        "Discuss living in a big city...",
        "Describe a memorable experience...",
        "What are your goals for the future?"
    )

    fun refreshWritingTopic() {
        if (_writingState.value.isTopicLoading) return
        val userScore = user.value?.placementQuizScore ?: 60
        val levelName = when {
            userScore >= 85 -> "N3"
            userScore >= 60 -> "N4"
            else -> "N5"
        }
        _writingState.update { it.copy(isTopicLoading = true) }
        viewModelScope.launch {
            try {
                val aiTopic = aiRepository.generateWritingTopic(levelName)
                _writingState.update {
                    it.copy(
                        writingTopic = aiTopic,
                        isTopicLoading = false,
                        text = "",
                        feedback = null,
                        error = null
                    )
                }
            } catch (_: Exception) {
                val pool = when (levelName) {
                    "N3" -> n3Topics + n4Topics + n5Topics
                    "N4" -> n4Topics + n5Topics
                    else -> n5Topics
                }
                val current = _writingState.value.writingTopic
                val fallbackTopic = (pool - current).randomOrNull() ?: pool.random()
                _writingState.update {
                    it.copy(
                        writingTopic = fallbackTopic,
                        isTopicLoading = false,
                        text = "",
                        feedback = null,
                        error = null
                    )
                }
            }
        }
    }

    fun updateWritingText(text: String) {
        _writingState.update { it.copy(text = text, error = null) }
    }

    fun submitWriting() {
        val currentText = _writingState.value.text.trim()
        if (currentText.isEmpty() || _writingState.value.isLoading) return

        _writingState.update { it.copy(isLoading = true, error = null, feedback = null) }
        viewModelScope.launch {
            try {
                val userScore = user.value?.placementQuizScore ?: 60
                val levelName = when {
                    userScore >= 85 -> "N3"
                    userScore >= 60 -> "N4"
                    else -> "N5"
                }
                val feedbackResult = aiRepository.checkWritingFeedback(currentText, levelName)
                _writingState.update { it.copy(isLoading = false, feedback = feedbackResult) }
            } catch (e: Exception) {
                android.util.Log.e("ChidoriVM", "Writing feedback failed", e)
                _writingState.update {
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Failed to get feedback after 30 seconds. Please check your network connection."
                    )
                }
            }
        }
    }

    fun startReadingQuiz() {
        if (_readingState.value.isLoading) return
        _readingState.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            try {
                val quiz = repository.generateReadingPassageQuiz()
                _readingState.update {
                    it.copy(
                        isLoading = false,
                        readingQuiz = quiz,
                        currentIndex = 0,
                        selectedAnswers = emptyMap(),
                        timerSeconds = 90,
                        stage = ReadingStage.QUIZ
                    )
                }
            } catch (e: Exception) {
                _readingState.update {
                    it.copy(isLoading = false, error = e.localizedMessage ?: "Failed to generate reading quiz")
                }
            }
        }
    }

    fun selectReadingOption(questionIndex: Int, optionIndex: Int) {
        _readingState.update {
            it.copy(selectedAnswers = it.selectedAnswers + (questionIndex to optionIndex))
        }
    }

    fun nextReadingQuestion() {
        val quiz = _readingState.value.readingQuiz ?: return
        val total = quiz.questions.size
        _readingState.update {
            if (it.currentIndex < total - 1) {
                it.copy(currentIndex = it.currentIndex + 1)
            } else {
                it
            }
        }
    }

    fun previousReadingQuestion() {
        _readingState.update {
            if (it.currentIndex > 0) {
                it.copy(currentIndex = it.currentIndex - 1)
            } else {
                it
            }
        }
    }

    fun submitReadingQuiz() {
        val quiz = _readingState.value.readingQuiz ?: return
        val questions = quiz.questions
        val selected = _readingState.value.selectedAnswers

        val correctCount = questions.indices.count { idx ->
            selected[idx] == questions[idx].correctIndex
        }
        val total = questions.size
        val scorePercent = if (total > 0) ((correctCount.toDouble() / total) * 100).toInt() else 0

        val problems = mutableListOf<String>()
        if (scorePercent < 100) {
            problems.add("Can't understand certain kanji")
            problems.add("Grammatically confused")
        }

        _readingState.update {
            it.copy(
                stage = ReadingStage.RESULT,
                resultScorePercent = scorePercent,
                resultCorrectCount = correctCount,
                resultTotalCount = total,
                resultProblems = problems
            )
        }
    }

    fun resetReadingQuiz() {
        _readingState.update {
            ReadingState(stage = ReadingStage.INTRO)
        }
    }

    fun startWordBankQuiz() {
        if (_wordBankQuizState.value.isLoading) return
        _wordBankQuizState.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            try {
                val questions = repository.generateWordBankQuiz()
                _wordBankQuizState.update {
                    it.copy(
                        isLoading = false,
                        questions = questions,
                        currentIndex = 0,
                        selectedAnswers = emptyMap(),
                        stage = WordBankQuizStage.QUIZ
                    )
                }
            } catch (e: Exception) {
                _wordBankQuizState.update {
                    it.copy(isLoading = false, error = e.localizedMessage ?: "Failed to generate word bank quiz")
                }
            }
        }
    }

    fun selectWordBankOption(questionIndex: Int, optionIndex: Int) {
        _wordBankQuizState.update {
            it.copy(selectedAnswers = it.selectedAnswers + (questionIndex to optionIndex))
        }
    }

    fun nextWordBankQuestion() {
        val total = _wordBankQuizState.value.questions.size
        _wordBankQuizState.update {
            if (it.currentIndex < total - 1) {
                it.copy(currentIndex = it.currentIndex + 1)
            } else {
                it
            }
        }
    }

    fun previousWordBankQuestion() {
        _wordBankQuizState.update {
            if (it.currentIndex > 0) {
                it.copy(currentIndex = it.currentIndex - 1)
            } else {
                it
            }
        }
    }

    fun submitWordBankQuiz() {
        val questions = _wordBankQuizState.value.questions
        val selected = _wordBankQuizState.value.selectedAnswers

        val correctCount = questions.indices.count { idx ->
            selected[idx] == questions[idx].correctIndex
        }
        val total = questions.size
        val scorePercent = if (total > 0) ((correctCount.toDouble() / total) * 100).toInt() else 0

        val problems = mutableListOf<String>()
        if (scorePercent < 100) {
            problems.add("Need practice with verb/adjective forms (te-form, past negation)")
            problems.add("Vocabulary meaning and grammar recall")
        }

        _wordBankQuizState.update {
            it.copy(
                stage = WordBankQuizStage.RESULT,
                resultScorePercent = scorePercent,
                resultCorrectCount = correctCount,
                resultTotalCount = total,
                resultProblems = problems
            )
        }
    }

    fun resetWordBankQuiz() {
        _wordBankQuizState.update {
            WordBankQuizState(stage = WordBankQuizStage.INTRO)
        }
    }

    init {
        viewModelScope.launch {
            repository.initializeDatabase()
            _isDbReady.value = true
        }
        viewModelScope.launch {
            user.collectLatest { currentUser ->
                if (currentUser != null) {
                    _analytics.value = repository.computeAnalytics(currentUser)
                }
            }
        }
    }

    fun observeTopics(levId: Int): Flow<List<TopicEntity>> = repository.observeTopicsByLevel(levId)

    // --- Onboarding ---

    fun updateUsername(name: String) {
        _onboarding.update { it.copy(username = name, errorMessage = null) }
    }

    fun updateBirthday(year: Int?, month: Int?, day: Int?) {
        _onboarding.update {
            it.copy(birthYear = year, birthMonth = month, birthDay = day, errorMessage = null)
        }
    }

    fun updateEduLev(edu: String) {
        _onboarding.update { it.copy(eduLev = edu, errorMessage = null) }
    }

    fun submitRegistration(onRegistered: () -> Unit) {
        val draft = _onboarding.value
        if (draft.username.isBlank()) {
            _onboarding.update { it.copy(errorMessage = "Please enter a username.") }
            return
        }
        val year = draft.birthYear
        val month = draft.birthMonth
        val day = draft.birthDay
        if (year == null || month == null || day == null) {
            _onboarding.update { it.copy(errorMessage = "Please select your complete birthday.") }
            return
        }
        if (draft.eduLev.isBlank()) {
            _onboarding.update { it.copy(errorMessage = "Please select your education level.") }
            return
        }

        viewModelScope.launch {
            repository.registerUser(
                username = draft.username,
                birthYear = year,
                birthMonth = month,
                birthDay = day,
                eduLev = draft.eduLev
            )
            onRegistered()
        }
    }

    // --- Placement / Milestone / Remedial Quizzes ---

    fun startPlacementQuiz() {
        val draft = preferences.value
        val questions = CurriculumTaxonomy.placementQuestions.map { p ->
            QuizQuestion(
                id = p.index + 1,
                type = p.typeLabel,
                question = p.question,
                passage = null,
                options = p.options,
                correctIndex = p.correctIndex,
                explanation = p.explanation,
                weaknessTag = p.weaknessTag
            )
        }
        _quizState.value = QuizSessionState(
            isLoading = false,
            mode = QuizMode.PLACEMENT,
            topicId = null,
            topicTitle = "Placement Diagnostic",
            levId = 1,
            questions = questions,
            currentIndex = draft.placementDraftIndex.coerceIn(0, questions.lastIndex),
            selectedAnswers = draft.placementDraftAnswers,
            result = null
        )
    }

    fun startMilestoneQuiz(topicId: Int, topicTitle: String, levId: Int) {
        _quizState.value = QuizSessionState(
            isLoading = true,
            mode = QuizMode.MILESTONE,
            topicId = topicId,
            topicTitle = topicTitle,
            levId = levId
        )
        viewModelScope.launch {
            try {
                val questions = repository.generateMilestoneQuiz(topicId)
                _quizState.update {
                    it.copy(isLoading = false, questions = questions, currentIndex = 0, selectedAnswers = emptyMap(), error = null)
                }
            } catch (e: Exception) {
                android.util.Log.e("ChidoriVM", "Milestone quiz generation failed", e)
                _quizState.update {
                    it.copy(
                        isLoading = false,
                        questions = emptyList(),
                        currentIndex = 0,
                        selectedAnswers = emptyMap(),
                        error = e.localizedMessage ?: "Failed to generate AI quiz. Please check your network connection and GEMINI_API_KEY."
                    )
                }
            }
        }
    }

    fun startRemedialQuiz() {
        _quizState.value = QuizSessionState(
            isLoading = true,
            mode = QuizMode.REMEDIAL,
            topicId = null,
            topicTitle = "Weakness Remedial Quiz"
        )
        viewModelScope.launch {
            try {
                val (levId, questions) = repository.generateRemedialQuiz()
                _quizState.update {
                    it.copy(
                        isLoading = false,
                        levId = levId,
                        questions = questions,
                        currentIndex = 0,
                        selectedAnswers = emptyMap(),
                        error = null
                    )
                }
            } catch (e: Exception) {
                android.util.Log.e("ChidoriVM", "Remedial quiz generation failed", e)
                _quizState.update {
                    it.copy(
                        isLoading = false,
                        levId = 1,
                        questions = emptyList(),
                        currentIndex = 0,
                        selectedAnswers = emptyMap(),
                        error = e.localizedMessage ?: "Failed to generate AI quiz. Please check your network connection and GEMINI_API_KEY."
                    )
                }
            }
        }
    }

    fun selectQuizOption(optionIndex: Int) {
        val state = _quizState.value
        if (state.questions.isEmpty()) return
        val updated = state.selectedAnswers.toMutableMap().apply {
            put(state.currentIndex, optionIndex)
        }
        val nextIndex = if (state.currentIndex < state.questions.lastIndex) {
            state.currentIndex + 1
        } else {
            state.currentIndex
        }
        _quizState.update { it.copy(selectedAnswers = updated, currentIndex = nextIndex) }

        if (state.mode == QuizMode.PLACEMENT) {
            viewModelScope.launch {
                prefsRepo.savePlacementDraft(nextIndex, updated)
            }
        }
    }

    fun skipCurrentQuestion() {
        val state = _quizState.value
        if (state.questions.isEmpty()) return
        val updated = state.selectedAnswers.toMutableMap().apply {
            remove(state.currentIndex)
        }
        if (state.currentIndex < state.questions.lastIndex) {
            val nextIdx = state.currentIndex + 1
            _quizState.update { it.copy(selectedAnswers = updated, currentIndex = nextIdx) }
            if (state.mode == QuizMode.PLACEMENT) {
                viewModelScope.launch { prefsRepo.savePlacementDraft(nextIdx, updated) }
            }
        } else {
            _quizState.update { it.copy(selectedAnswers = updated) }
            submitQuiz()
        }
    }

    fun previousQuizQuestion() {
        val state = _quizState.value
        if (state.currentIndex > 0) {
            val prevIdx = state.currentIndex - 1
            _quizState.update { it.copy(currentIndex = prevIdx) }
            if (state.mode == QuizMode.PLACEMENT) {
                viewModelScope.launch { prefsRepo.savePlacementDraft(prevIdx, state.selectedAnswers) }
            }
        }
    }

    fun submitQuiz() {
        val state = _quizState.value
        if (state.isSubmitting || state.questions.isEmpty()) return
        _quizState.update { it.copy(isSubmitting = true) }

        viewModelScope.launch {
            val summary = if (state.mode == QuizMode.PLACEMENT) {
                prefsRepo.clearPlacementDraft()
                repository.completePlacementQuiz(
                    questions = CurriculumTaxonomy.placementQuestions,
                    selectedAnswers = state.selectedAnswers
                )
            } else {
                repository.submitQuizAttempt(
                    mode = state.mode,
                    topicId = state.topicId,
                    topicTitle = state.topicTitle,
                    levId = state.levId,
                    questions = state.questions,
                    selectedAnswers = state.selectedAnswers
                )
            }
            user.value?.let { _analytics.value = repository.computeAnalytics(it) }
            _quizState.update { it.copy(isSubmitting = false, result = summary) }
        }
    }

    // --- Lesson & Daily Word ---

    fun openLesson(topicId: Int) {
        _lessonState.value = LessonUiState(isLoading = true)
        viewModelScope.launch {
            val (topic, contents) = repository.getTopicWithContent(topicId)
            _lessonState.update {
                it.copy(
                    isLoading = false,
                    topic = topic,
                    contents = contents,
                    isDailyWordsLoading = topic?.hasDailyWords == true
                )
            }
            if (topic?.hasDailyWords == true) {
                val words = repository.getDailyWordsForTopic(topicId, forceRefresh = false)
                _lessonState.update { it.copy(dailyWords = words, isDailyWordsLoading = false) }
            }
        }
    }

    fun refreshDailyWords() {
        val topicId = _lessonState.value.topic?.topicId ?: return
        _lessonState.update { it.copy(isDailyWordsLoading = true) }
        viewModelScope.launch {
            try {
                val words = repository.getDailyWordsForTopic(topicId, forceRefresh = true)
                _lessonState.update { it.copy(dailyWords = words, isDailyWordsLoading = false) }
            } catch (e: Exception) {
                _lessonState.update { it.copy(isDailyWordsLoading = false) }
            }
        }
    }

    fun askInlineAi(query: String) {
        val cleaned = query.trim()
        if (cleaned.isEmpty()) return
        val topicTitle = _lessonState.value.topic?.topicTitle
        _lessonState.update {
            it.copy(inlineAiQuery = cleaned, inlineAiResponse = null, isInlineAiLoading = true)
        }
        viewModelScope.launch {
            val reply = repository.sendAiTutorPrompt(
                prompt = cleaned,
                currentTopicTitle = topicTitle,
                saveToChatHistory = true
            )
            _lessonState.update {
                it.copy(inlineAiResponse = reply, isInlineAiLoading = false)
            }
        }
    }

    fun dismissInlineAi() {
        _lessonState.update {
            it.copy(inlineAiQuery = null, inlineAiResponse = null, isInlineAiLoading = false)
        }
    }

    // --- Word Bank ---

    fun selectWord(wordId: Int) {
        viewModelScope.launch {
            _selectedWord.value = repository.getWordById(wordId)
        }
    }

    fun deleteWord(wordId: Int, onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteWord(wordId)
            _selectedWord.value = null
            onDeleted()
        }
    }

    // --- AI Chat ---

    fun sendChatMessage(prompt: String) {
        val cleaned = prompt.trim()
        if (cleaned.isEmpty() || _isSendingChat.value) return
        _isSendingChat.value = true
        viewModelScope.launch {
            repository.sendAiTutorPrompt(
                prompt = cleaned,
                currentTopicTitle = _lessonState.value.topic?.topicTitle,
                saveToChatHistory = true
            )
            _isSendingChat.value = false
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            repository.clearChatMessages()
        }
    }

    // --- Profile & Settings ---

    fun updateProfileEducation(newEdu: String) {
        viewModelScope.launch {
            repository.updateEducationLevel(newEdu)
        }
    }

    fun updateUserProfile(newUsername: String, newEduLev: String) {
        viewModelScope.launch {
            repository.updateUserProfile(newUsername, newEduLev)
        }
    }

    fun toggleTheme(isDark: Boolean) {
        viewModelScope.launch { prefsRepo.setDarkTheme(isDark) }
    }

    fun setStudyNotifications(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setNotificationsEnabled(enabled)
            val appContext = getApplication<Application>()
            if (enabled) {
                StudyReminderScheduler.scheduleDailyReminder(
                    appContext,
                    preferences.value.reminderHour,
                    preferences.value.reminderMinute
                )
                StudyReminderScheduler.showNotificationNow(
                    appContext,
                    "Study Reminder Active!",
                    "Daily Japanese study reminder enabled for ${formatReminderTimePreview(preferences.value.reminderHour, preferences.value.reminderMinute)}."
                )
            } else {
                StudyReminderScheduler.cancelReminder(appContext)
            }
        }
    }

    fun sendTestNotification() {
        viewModelScope.launch {
            val appContext = getApplication<Application>()
            StudyReminderScheduler.showNotificationNow(
                appContext,
                "Time for Chidori Japanese!",
                "Review today's Daily Words and continue your JLPT lesson."
            )
        }
    }

    fun setReminderHour(hour: Int) {
        viewModelScope.launch {
            prefsRepo.setReminderHour(hour)
            if (preferences.value.notificationsEnabled) {
                StudyReminderScheduler.scheduleDailyReminder(
                    getApplication(),
                    hour,
                    preferences.value.reminderMinute
                )
            }
        }
    }

    fun setReminderTime(hour: Int, minute: Int) {
        viewModelScope.launch {
            prefsRepo.setReminderTime(hour, minute)
            if (preferences.value.notificationsEnabled) {
                StudyReminderScheduler.scheduleDailyReminder(
                    getApplication(),
                    hour,
                    minute
                )
            }
        }
    }
}

private fun formatReminderTimePreview(hour: Int, minute: Int): String {
    val amPm = if (hour >= 12) "PM" else "AM"
    val h12 = when (val h = hour % 12) {
        0 -> 12
        else -> h
    }
    val hStr = String.format(java.util.Locale.US, "%02d", h12)
    val mStr = String.format(java.util.Locale.US, "%02d", minute.coerceIn(0, 59))
    return "$hStr:$mStr $amPm"
}
