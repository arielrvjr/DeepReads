package com.arielrjvr.deepreads.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import androidx.compose.runtime.rememberCoroutineScope
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.SaveSpeedTestUseCase
import org.koin.compose.koinInject
import com.arielrjvr.deepreads.features.exercises.presentation.guided.config.GuidedReadingConfigScreen
import com.arielrjvr.deepreads.features.exercises.presentation.guided.session.GuidedReadingSessionScreen
import com.arielrjvr.deepreads.features.home.presentation.HomeScreen
import com.arielrjvr.deepreads.features.onboarding.presentation.screens.level.LevelScreen
import com.arielrjvr.deepreads.features.onboarding.presentation.screens.welcome.WelcomeScreen
import com.arielrjvr.deepreads.features.exercises.presentation.speed.config.SpeedConfigScreen
import com.arielrjvr.deepreads.features.exercises.presentation.speed.results.SpeedResultsScreen
import com.arielrjvr.deepreads.features.exercises.presentation.speed.session.SpeedSessionScreen
import com.arielrjvr.deepreads.features.exercises.presentation.training.config.TrainingConfigScreen
import com.arielrjvr.deepreads.features.exercises.presentation.training.results.TrainingResultsScreen
import com.arielrjvr.deepreads.features.exercises.presentation.training.session.TrainingSessionScreen
import com.arielrjvr.deepreads.features.settings.presentation.SettingsScreen
import com.arielrjvr.deepreads.features.stats.presentation.StatsScreen
import kotlinx.coroutines.launch

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: Screen,
    onOnboardingCompleted: suspend () -> Unit = {}
) {
    val scope = rememberCoroutineScope()
    val saveSpeedTestUseCase: SaveSpeedTestUseCase = koinInject()
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Onboarding Flow
        composable<Screen.Welcome> {
            WelcomeScreen(
                onContinue = {
                    navController.navigate(Screen.Level)
                }
            )
        }

        composable<Screen.Level> {
            LevelScreen(
                onContinue = {
                    // Go directly to speed test with default config for first test
                    navController.navigate(
                        Screen.SpeedSession(
                            targetWPM = 200,
                            sessionDurationMinutes = 2
                        )
                    )
                }
            )
        }

        // Home
        composable<Screen.Home> {
            HomeScreen(
                onNavigateToSpeedTest = {
                    navController.navigate(Screen.SpeedConfig)
                },
                onNavigateToWordBlocks = {
                    navController.navigate(Screen.TrainingConfig)
                },
                onNavigateToGuidedReading = {
                    navController.navigate(Screen.GuidedReadingConfig)
                },
                onNavigateToStats = {
                    navController.navigate(Screen.Stats)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings)
                }
            )
        }

        // Training Flow
        composable<Screen.TrainingConfig> {
            TrainingConfigScreen(
                onBack = { navController.navigateUp() },
                onStartSession = { config ->
                    navController.navigate(
                        Screen.TrainingSession(
                            wordsPerBlock = config.wordsPerBlock,
                            displaySpeed = config.displaySpeed
                        )
                    )
                }
            )
        }

        composable<Screen.TrainingSession> {
            val args = it.toRoute<Screen.TrainingSession>()
            val config = com.arielrjvr.deepreads.shared.domain.model.TrainingConfig(
                wordsPerBlock = args.wordsPerBlock,
                displaySpeed = args.displaySpeed
            )
            TrainingSessionScreen(
                config = config,
                onBack = { navController.navigateUp() },
                onFinish = { wordsRead, timeSpent, accuracy ->
                    navController.navigate(
                        Screen.TrainingResults(
                            wordsRead = wordsRead,
                            timeSpent = timeSpent,
                            accuracy = accuracy
                        )
                    ) {
                        popUpTo(Screen.TrainingConfig) { inclusive = true }
                    }
                }
            )
        }

        composable<Screen.TrainingResults> {
            val args = it.toRoute<Screen.TrainingResults>()
            TrainingResultsScreen(
                wordsRead = args.wordsRead,
                timeSpent = args.timeSpent,
                accuracy = args.accuracy,
                onBackToHome = {
                    navController.navigate(Screen.Home) {
                        popUpTo(Screen.Home) { inclusive = true }
                    }
                }
            )
        }

        // Speed Flow
        composable<Screen.SpeedConfig> {
            SpeedConfigScreen(
                onBack = { navController.navigateUp() },
                onStartSession = { config ->
                    navController.navigate(
                        Screen.SpeedSession(
                            targetWPM = config.targetWPM,
                            sessionDurationMinutes = config.sessionDurationMinutes
                        )
                    )
                }
            )
        }

        composable<Screen.SpeedSession> {
            val args = it.toRoute<Screen.SpeedSession>()
            val config = com.arielrjvr.deepreads.shared.domain.model.SpeedConfig(
                targetWPM = args.targetWPM,
                sessionDurationMinutes = args.sessionDurationMinutes
            )

            // Check if coming from onboarding by looking at backstack
            val isFirstTest = navController.previousBackStackEntry?.destination?.route?.contains("Level") == true

            SpeedSessionScreen(
                config = config,
                onBack = { navController.navigateUp() },
                onFinish = { wordsRead, timeSpent, wpm ->
                    // Save speed test result
                    scope.launch {
                        saveSpeedTestUseCase(
                            SpeedTestResult(
                                wpm = wpm,
                                wordsRead = wordsRead,
                                timeSpentSeconds = timeSpent
                            )
                        )
                    }

                    navController.navigate(
                        Screen.SpeedResults(
                            wordsRead = wordsRead,
                            timeSpent = timeSpent,
                            wpm = wpm,
                            isFirstTest = isFirstTest
                        )
                    ) {
                        if (isFirstTest) {
                            // Clear onboarding stack
                            popUpTo(Screen.Welcome) { inclusive = true }
                        } else {
                            popUpTo(Screen.SpeedConfig) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable<Screen.SpeedResults> {
            val args = it.toRoute<Screen.SpeedResults>()
            SpeedResultsScreen(
                wordsRead = args.wordsRead,
                timeSpent = args.timeSpent,
                wpm = args.wpm,
                isFirstTest = args.isFirstTest,
                onBackToHome = {
                    // Mark onboarding as completed if this is the first test
                    if (args.isFirstTest) {
                        scope.launch {
                            onOnboardingCompleted()
                        }
                    }

                    navController.navigate(Screen.Home) {
                        popUpTo(Screen.Home) { inclusive = true }
                    }
                }
            )
        }

        // Guided Reading Flow
        composable<Screen.GuidedReadingConfig> {
            GuidedReadingConfigScreen(
                onBack = { navController.navigateUp() },
                onStartSession = { config ->
                    navController.navigate(
                        Screen.GuidedReadingSession(
                            wordsPerBlock = config.wordsPerBlock,
                            displaySpeed = config.displaySpeed
                        )
                    )
                }
            )
        }

        composable<Screen.GuidedReadingSession> {
            val args = it.toRoute<Screen.GuidedReadingSession>()
            val config = com.arielrjvr.deepreads.shared.domain.model.TrainingConfig(
                wordsPerBlock = args.wordsPerBlock,
                displaySpeed = args.displaySpeed
            )
            GuidedReadingSessionScreen(
                config = config,
                onBack = { navController.navigateUp() },
                onFinish = { wordsRead, timeSpent, accuracy ->
                    navController.navigate(
                        Screen.GuidedReadingResults(
                            wordsRead = wordsRead,
                            timeSpent = timeSpent,
                            accuracy = accuracy
                        )
                    ) {
                        popUpTo(Screen.GuidedReadingConfig) { inclusive = true }
                    }
                }
            )
        }

        composable<Screen.GuidedReadingResults> {
            val args = it.toRoute<Screen.GuidedReadingResults>()
            TrainingResultsScreen(
                wordsRead = args.wordsRead,
                timeSpent = args.timeSpent,
                accuracy = args.accuracy,
                onBackToHome = {
                    navController.navigate(Screen.Home) {
                        popUpTo(Screen.Home) { inclusive = true }
                    }
                }
            )
        }

        // Stats
        composable<Screen.Stats> {
            StatsScreen(
                onBack = { navController.navigateUp() }
            )
        }

        // Settings
        composable<Screen.Settings> {
            SettingsScreen(
                onBack = { navController.navigateUp() }
            )
        }
    }
}