package com.example.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.domain.DifficultyTier
import com.example.domain.Subject
import com.example.ui.chat.AiSettingsCard
import com.example.ui.chat.KidChatScreen
import com.example.ui.games.GameCatalog
import com.example.ui.reading.ReadingScreen
import com.example.ui.video.VideoPlayerScreen
import com.example.ui.games.GameHostScreen
import com.example.ui.games.GamesHubScreen
import com.example.ui.screens.AwardsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SubjectLevelsScreen

const val ROUTE_HOME = "home"
const val ROUTE_AWARDS = "awards"
const val ROUTE_PARENT = "parent"
const val ROUTE_SUBJECT_LEVELS = "subject/{subjectName}"
const val ROUTE_QUIZ = "quiz/{subjectName}/{tierLevel}"
const val ROUTE_GAMES = "games"
const val ROUTE_CHAT = "chat"
const val ROUTE_VIDEO = "video/{lessonId}"
const val ROUTE_GAME_PLAY = "game/{gameId}"
const val ROUTE_READING = "reading"

private data class BottomTabItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun PintarSdApp(
    mainViewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val profile by mainViewModel.profile.collectAsStateWithLifecycle()
    val allProgress by mainViewModel.allProgress.collectAsStateWithLifecycle()
    val todayQuestions by mainViewModel.todayQuestions.collectAsStateWithLifecycle()
    val badges by mainViewModel.badges.collectAsStateWithLifecycle()
    val parentReport by mainViewModel.parentReport.collectAsStateWithLifecycle()
    val quizState by mainViewModel.quizState.collectAsStateWithLifecycle()
    val isSpeaking by mainViewModel.isSpeaking.collectAsStateWithLifecycle()
    val parentGate by mainViewModel.parentGate.collectAsStateWithLifecycle()
    val gameScores by mainViewModel.gameScores.collectAsStateWithLifecycle()
    val chatMessages by mainViewModel.chat.collectAsStateWithLifecycle()
    val aiThinking by mainViewModel.aiThinking.collectAsStateWithLifecycle()
    val aiConfig by mainViewModel.aiConfig.collectAsStateWithLifecycle()
    val chatAutoRead by mainViewModel.chatAutoRead.collectAsStateWithLifecycle()
    val goToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(ROUTE_HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    val tabs = listOf(
        BottomTabItem(
            route = ROUTE_HOME,
            label = "Belajar",
            selectedIcon = Icons.Rounded.School,
            unselectedIcon = Icons.Outlined.School,
            testTag = "nav_tab_learn"
        ),
        BottomTabItem(
            route = ROUTE_GAMES,
            label = "Main",
            selectedIcon = Icons.Rounded.SportsEsports,
            unselectedIcon = Icons.Outlined.SportsEsports,
            testTag = "nav_tab_games"
        ),
        BottomTabItem(
            route = ROUTE_CHAT,
            label = "Tanya AI",
            selectedIcon = Icons.Rounded.Forum,
            unselectedIcon = Icons.Outlined.Forum,
            testTag = "nav_tab_chat"
        ),
        BottomTabItem(
            route = ROUTE_AWARDS,
            label = "Lencana",
            selectedIcon = Icons.Rounded.EmojiEvents,
            unselectedIcon = Icons.Outlined.EmojiEvents,
            testTag = "nav_tab_awards"
        ),
        BottomTabItem(
            route = ROUTE_PARENT,
            label = "Orang Tua",
            selectedIcon = Icons.Rounded.Assessment,
            unselectedIcon = Icons.Outlined.Assessment,
            testTag = "nav_tab_parent"
        )
    )

    val showBottomBar = currentRoute in setOf(ROUTE_HOME, ROUTE_GAMES, ROUTE_CHAT, ROUTE_AWARDS, ROUTE_PARENT)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    windowInsets = WindowInsets.navigationBars,
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    tabs.forEach { tab ->
                        val selected = currentRoute == tab.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (currentRoute != tab.route) {
                                    navController.navigate(tab.route) {
                                        popUpTo(ROUTE_HOME) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.label
                                )
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ROUTE_HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(ROUTE_HOME) {
                HomeScreen(
                    onOpenVideos = { goToTab(ROUTE_GAMES) },
                    onOpenChat = { goToTab(ROUTE_CHAT) },
                    onOpenReading = { navController.navigate(ROUTE_READING) },
                    profile = profile,
                    allProgress = allProgress,
                    todayQuestions = todayQuestions,
                    onSubjectClick = { subject ->
                        mainViewModel.stopAudio()
                        navController.navigate("subject/${subject.name}")
                    },
                    onToggleAutoRead = { mainViewModel.toggleAutoRead() }
                )
            }

            composable(ROUTE_READING) {
                ReadingScreen(
                    isSpeaking = isSpeaking,
                    onSpeak = { mainViewModel.speakSegments(it) },
                    onStop = { mainViewModel.stopAudio() }
                )
            }

            composable(ROUTE_AWARDS) {
                AwardsScreen(
                    profile = profile,
                    badges = badges,
                    allProgress = allProgress
                )
            }

            composable(ROUTE_GAMES) {
                GamesHubScreen(
                    scores = gameScores,
                    onOpenGame = { game ->
                        mainViewModel.stopAudio()
                        navController.navigate("game/${game.id}")
                    },
                    onOpenVideo = { lesson ->
                        mainViewModel.stopAudio()
                        navController.navigate("video/${lesson.id}")
                    }
                )
            }

            composable(
                route = ROUTE_VIDEO,
                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
            ) { entry ->
                VideoPlayerScreen(
                    lessonId = entry.arguments?.getString("lessonId").orEmpty(),
                    isSpeaking = mainViewModel.isSpeaking,
                    onSpeak = { mainViewModel.speakSegments(it) },
                    onStop = { mainViewModel.stopAudio() },
                    onFinished = { mainViewModel.playCorrect() },
                    onExit = { navController.popBackStack() }
                )
            }

            composable(ROUTE_CHAT) {
                KidChatScreen(
                    messages = chatMessages,
                    isThinking = aiThinking,
                    isConfigured = aiConfig.isReady,
                    autoRead = chatAutoRead,
                    usedToday = aiConfig.usedToday,
                    dailyLimit = aiConfig.dailyLimit,
                    onSend = { mainViewModel.sendChat(it) },
                    onSpeak = { mainViewModel.speak(it, "id-ID") },
                    onToggleAutoRead = { mainViewModel.toggleChatAutoRead() },
                    onClear = { mainViewModel.clearChat() },
                    onOpenParent = { goToTab(ROUTE_PARENT) }
                )
            }

            composable(
                route = ROUTE_GAME_PLAY,
                arguments = listOf(navArgument("gameId") { type = NavType.StringType })
            ) { entry ->
                val gameId = entry.arguments?.getString("gameId") ?: GameCatalog.all.first().id
                GameHostScreen(
                    gameId = gameId,
                    bestScore = gameScores[gameId]?.bestScore ?: 0,
                    onCorrect = { mainViewModel.playCorrect() },
                    onWrong = { mainViewModel.playWrong() },
                    onTap = { mainViewModel.playPop() },
                    onSpeak = { text, locale -> mainViewModel.speak(text, locale) },
                    onFinish = { id, score, stars -> mainViewModel.recordGameResult(id, score, stars) },
                    onStopAudio = { mainViewModel.stopAudio() },
                    onExit = { navController.popBackStack() }
                )
            }

            composable(ROUTE_PARENT) {
                ParentDashboardScreen(
                    gateState = parentGate,
                    report = parentReport,
                    onAnswerGate = { mainViewModel.answerParentGate(it) },
                    onLockGate = { mainViewModel.lockParentGate() },
                    onUpdateChildName = { mainViewModel.updateChildName(it) },
                    onUpdateDailyGoal = { mainViewModel.updateDailyGoal(it) },
                    onToggleUnlockAll = { mainViewModel.toggleUnlockAllLevels(it) },
                    onToggleSoundEffects = { mainViewModel.toggleSoundEffects() },
                    extraSection = {
                        AiSettingsCard(
                            apiKey = aiConfig.apiKey,
                            model = aiConfig.model,
                            dailyLimit = aiConfig.dailyLimit,
                            enabled = aiConfig.enabled,
                            testStatus = aiConfig.testStatus,
                            onSave = { k, m, l, e -> mainViewModel.saveAiSettings(k, m, l, e) },
                            onTest = { mainViewModel.testAiConnection() }
                        )
                    },
                    onResetProgress = { mainViewModel.resetAllProgress() },
                    onGoToLearn = {
                        navController.navigate(ROUTE_HOME) {
                            popUpTo(ROUTE_HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(
                route = ROUTE_SUBJECT_LEVELS,
                arguments = listOf(navArgument("subjectName") { type = NavType.StringType })
            ) { entry ->
                val rawName = entry.arguments?.getString("subjectName")
                val subject = Subject.entries.firstOrNull { it.name == rawName } ?: Subject.MATH
                SubjectLevelsScreen(
                    subject = subject,
                    profile = profile,
                    progressList = allProgress,
                    flashCards = mainViewModel.getFlashCardsFor(subject),
                    onFlashCardTap = { mainViewModel.speakFlashCard(it) },
                    onStartTier = { tier ->
                        mainViewModel.startQuiz(subject, tier)
                        navController.navigate("quiz/${subject.name}/${tier.level}")
                    },
                    onBack = {
                        mainViewModel.stopAudio()
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = ROUTE_QUIZ,
                arguments = listOf(
                    navArgument("subjectName") { type = NavType.StringType },
                    navArgument("tierLevel") { type = NavType.IntType }
                )
            ) { entry ->
                val rawName = entry.arguments?.getString("subjectName")
                val subject = Subject.entries.firstOrNull { it.name == rawName } ?: Subject.MATH
                val level = entry.arguments?.getInt("tierLevel") ?: 1
                val tier = DifficultyTier.fromLevel(level)

                // Jika aplikasi dipulihkan setelah ditutup sistem, sesi kuis kosong -> mulai ulang
                LaunchedEffect(subject, tier) {
                    val s = mainViewModel.quizState.value
                    if (s.questions.isEmpty() || s.subject != subject || s.tier != tier) {
                        mainViewModel.startQuiz(subject, tier)
                    }
                }

                QuizScreen(
                    quizState = quizState,
                    autoReadEnabled = profile.autoReadEnabled,
                    isSpeaking = isSpeaking,
                    onSpeakQuestion = { mainViewModel.speakQuestion(it) },
                    onSpeakOption = { mainViewModel.speakOption(it) },
                    onToggleAutoRead = { mainViewModel.toggleAutoRead() },
                    onSelectOption = { mainViewModel.selectAnswer(it) },
                    onNextQuestion = { mainViewModel.advanceQuiz() },
                    onPlayAgain = { mainViewModel.startQuiz(subject, tier) },
                    onExitQuiz = {
                        mainViewModel.stopAudio()
                        navController.popBackStack()
                    },
                    onAskAi = { q ->
                        mainViewModel.stopAudio()
                        mainViewModel.askAboutQuestion(q)
                        navController.navigate(ROUTE_CHAT)
                    }
                )
            }
        }
    }
}
