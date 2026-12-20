package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ai.QuizMode
import com.example.ui.components.ChidoriDrawerContent
import com.example.ui.screens.AiChatScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.PlacementIntroScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizQuestionScreen
import com.example.ui.screens.QuizResultScreen
import com.example.ui.screens.ReadingScreen
import com.example.ui.screens.SignupBirthdayScreen
import com.example.ui.screens.WordBankQuizScreen
import com.example.ui.screens.SignupEducationScreen
import com.example.ui.screens.SignupUsernameScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TopicListScreen
import com.example.ui.screens.WordBankScreen
import com.example.ui.screens.WordDetailScreen
import com.example.ui.screens.WritingScreen
import com.example.ui.viewmodel.ChidoriViewModel
import kotlinx.coroutines.launch

@Composable
fun ChidoriApp(viewModel: ChidoriViewModel) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val isDbReady by viewModel.isDbReady.collectAsStateWithLifecycle()
    val user by viewModel.user.collectAsStateWithLifecycle()
    val levels by viewModel.levels.collectAsStateWithLifecycle()
    val progressList by viewModel.progressList.collectAsStateWithLifecycle()
    val weaknesses by viewModel.weaknesses.collectAsStateWithLifecycle()
    val wordBank by viewModel.wordBank.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isSendingChat by viewModel.isSendingChat.collectAsStateWithLifecycle()
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val onboarding by viewModel.onboarding.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val lessonState by viewModel.lessonState.collectAsStateWithLifecycle()
    val writingState by viewModel.writingState.collectAsStateWithLifecycle()
    val readingState by viewModel.readingState.collectAsStateWithLifecycle()
    val selectedWord by viewModel.selectedWord.collectAsStateWithLifecycle()
    val analytics by viewModel.analytics.collectAsStateWithLifecycle()
    val wordBankQuizState by viewModel.wordBankQuizState.collectAsStateWithLifecycle()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route.orEmpty()
    val drawerRoutes = setOf("home", "word_bank", "ai_chat", "writing", "reading", "profile")

    LaunchedEffect(quizState.result) {
        if (quizState.result != null && currentRoute == "quiz") {
            navController.navigate("quiz_result") {
                popUpTo("quiz") { inclusive = true }
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = currentRoute in drawerRoutes,
        drawerContent = {
            ChidoriDrawerContent(
                username = user?.username ?: "Student",
                currentRoute = currentRoute,
                onNavigate = { target ->
                    navController.navigate(target) {
                        popUpTo("home") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onClose = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {
                    composable("splash") {
                        SplashScreen(
                            isDbReady = isDbReady,
                            hasRegisteredUser = user != null,
                            hasPlacementScore = (user?.placementQuizScore ?: 0) > 0 || (user?.lastAssessedAt != null),
                            onContinue = { target ->
                                navController.navigate(target) {
                                    popUpTo("splash") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("signup_name") {
                        SignupUsernameScreen(
                            draft = onboarding,
                            onUsernameChange = viewModel::updateUsername,
                            onNext = { navController.navigate("signup_birthday") }
                        )
                    }

                    composable("signup_birthday") {
                        SignupBirthdayScreen(
                            draft = onboarding,
                            onBirthdayChange = viewModel::updateBirthday,
                            onNext = { navController.navigate("signup_education") }
                        )
                    }

                    composable("signup_education") {
                        SignupEducationScreen(
                            draft = onboarding,
                            onSelectEdu = viewModel::updateEduLev,
                            onSubmit = {
                                viewModel.submitRegistration {
                                    navController.navigate("placement_intro") {
                                        popUpTo("signup_name") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }

                    composable("placement_intro") {
                        PlacementIntroScreen(
                            onTakeQuiz = {
                                viewModel.startPlacementQuiz()
                                navController.navigate("quiz")
                            }
                        )
                    }

                    composable("quiz") {
                        QuizQuestionScreen(
                            state = quizState,
                            onExit = { navController.popBackStack() },
                            onSelectOption = viewModel::selectQuizOption,
                            onPrevious = viewModel::previousQuizQuestion,
                            onNotSure = viewModel::skipCurrentQuestion,
                            onSubmit = viewModel::submitQuiz
                        )
                    }

                    composable("quiz_result") {
                        val result = quizState.result
                        if (result != null) {
                            val levelTopics by viewModel.observeTopics(result.levId)
                                .collectAsState(initial = emptyList())
                            val currentIdx = levelTopics.indexOfFirst { it.topicId == result.topicId }
                            val nextTopic = if (currentIdx != -1) levelTopics.getOrNull(currentIdx + 1) else null

                            QuizResultScreen(
                                result = result,
                                hasNextTopic = nextTopic != null,
                                onPrimaryAction = {
                                    when (result.mode) {
                                        QuizMode.PLACEMENT -> {
                                            navController.navigate("home") {
                                                popUpTo(0) { inclusive = true }
                                            }
                                        }
                                        QuizMode.REMEDIAL -> {
                                            navController.popBackStack("profile", inclusive = false)
                                        }
                                        QuizMode.MILESTONE -> {
                                            if (result.passed && nextTopic != null) {
                                                viewModel.openLesson(nextTopic.topicId)
                                                navController.navigate("lesson/${nextTopic.topicId}") {
                                                    popUpTo("topics/${result.levId}") { inclusive = false }
                                                }
                                            } else if (result.passed) {
                                                navController.popBackStack("home", inclusive = false)
                                            } else {
                                                val tid = result.topicId
                                                if (tid != null) {
                                                    viewModel.openLesson(tid)
                                                    navController.navigate("lesson/$tid") {
                                                        popUpTo("topics/${result.levId}") { inclusive = false }
                                                    }
                                                } else {
                                                    navController.popBackStack()
                                                }
                                            }
                                        }
                                    }
                                }
                            )
                        }
                    }

                    composable("home") {
                        HomeScreen(
                            activeLevelId = user?.levId ?: 1,
                            levels = levels,
                            progressList = progressList,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onSelectLevel = { levId -> navController.navigate("topics/$levId") }
                        )
                    }

                    composable(
                        route = "topics/{levId}",
                        arguments = listOf(navArgument("levId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val levId = backStackEntry.arguments?.getInt("levId") ?: 1
                        val topics by viewModel.observeTopics(levId).collectAsState(initial = emptyList())
                        val levelName = levels.find { it.levId == levId }?.levName ?: "JLPT N5"
                        val progressPct = progressList.find { it.levId == levId }?.progressPercentage ?: 0.0

                        TopicListScreen(
                            levId = levId,
                            levelName = levelName,
                            progressPercentage = progressPct,
                            topics = topics,
                            onBack = { navController.popBackStack() },
                            onSelectTopic = { topic ->
                                viewModel.openLesson(topic.topicId)
                                navController.navigate("lesson/${topic.topicId}")
                            }
                        )
                    }

                    composable(
                        route = "lesson/{topicId}",
                        arguments = listOf(navArgument("topicId") { type = NavType.IntType })
                    ) {
                        LessonScreen(
                            state = lessonState,
                            onBack = { navController.popBackStack() },
                            onRefreshDailyWords = viewModel::refreshDailyWords,
                            onOpenWordBank = { navController.navigate("word_bank") },
                            onSelectWord = { wordId ->
                                viewModel.selectWord(wordId)
                                navController.navigate("word_detail/$wordId")
                            },
                            onTakeQuiz = {
                                val t = lessonState.topic ?: return@LessonScreen
                                viewModel.startMilestoneQuiz(t.topicId, t.topicTitle, t.levId)
                                navController.navigate("quiz")
                            },
                            onAskAi = viewModel::askInlineAi,
                            onDismissInlineAi = viewModel::dismissInlineAi
                        )
                    }

                    composable("word_bank") {
                        WordBankScreen(
                            words = wordBank,
                            progressList = progressList,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onSelectWord = { wordId ->
                                viewModel.selectWord(wordId)
                                navController.navigate("word_detail/$wordId")
                            },
                            onTestMe = { navController.navigate("word_bank_quiz") }
                        )
                    }

                    composable("word_bank_quiz") {
                        WordBankQuizScreen(
                            state = wordBankQuizState,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onStartQuiz = viewModel::startWordBankQuiz,
                            onSelectOption = viewModel::selectWordBankOption,
                            onNextQuestion = viewModel::nextWordBankQuestion,
                            onPreviousQuestion = viewModel::previousWordBankQuestion,
                            onSubmitQuiz = viewModel::submitWordBankQuiz,
                            onResetQuiz = {
                                viewModel.resetWordBankQuiz()
                                navController.popBackStack()
                            }
                        )
                    }

                    composable(
                        route = "word_detail/{wordId}",
                        arguments = listOf(navArgument("wordId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val wordId = backStackEntry.arguments?.getInt("wordId") ?: 0
                        LaunchedEffect(wordId) {
                            viewModel.selectWord(wordId)
                        }
                        WordDetailScreen(
                            word = selectedWord,
                            onBack = { navController.popBackStack() },
                            onDelete = { id ->
                                viewModel.deleteWord(id) { navController.popBackStack() }
                            },
                            onAskAiForWord = { prompt ->
                                viewModel.sendChatMessage(prompt)
                                navController.navigate("ai_chat")
                            }
                        )
                    }

                    composable("ai_chat") {
                        AiChatScreen(
                            messages = chatMessages,
                            isSending = isSendingChat,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onSendMessage = viewModel::sendChatMessage,
                            onClearChat = viewModel::clearChatHistory
                        )
                    }

                    composable("writing") {
                        val writingState by viewModel.writingState.collectAsStateWithLifecycle()
                        WritingScreen(
                            state = writingState,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onTextChange = viewModel::updateWritingText,
                            onSubmit = viewModel::submitWriting,
                            onRefreshTopic = viewModel::refreshWritingTopic
                        )
                    }

                    composable("reading") {
                        ReadingScreen(
                            state = readingState,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onStartQuiz = viewModel::startReadingQuiz,
                            onSelectOption = viewModel::selectReadingOption,
                            onNextQuestion = viewModel::nextReadingQuestion,
                            onPreviousQuestion = viewModel::previousReadingQuestion,
                            onSubmitQuiz = viewModel::submitReadingQuiz,
                            onResetQuiz = viewModel::resetReadingQuiz
                        )
                    }

                    composable("profile") {
                        ProfileScreen(
                            user = user,
                            progressList = progressList,
                            weaknesses = weaknesses,
                            analytics = analytics,
                            preferences = preferences,
                            onMenuClick = { scope.launch { drawerState.open() } },
                            onContinueLesson = { levId -> navController.navigate("topics/$levId") },
                            onStartRemedialQuiz = {
                                viewModel.startRemedialQuiz()
                                navController.navigate("quiz")
                            },
                            onUpdateProfile = viewModel::updateUserProfile,
                            onToggleTheme = viewModel::toggleTheme,
                            onToggleNotifications = viewModel::setStudyNotifications,
                            onSelectReminderTime = viewModel::setReminderTime
                        )
                    }
                }
            }
        }
    }
}
