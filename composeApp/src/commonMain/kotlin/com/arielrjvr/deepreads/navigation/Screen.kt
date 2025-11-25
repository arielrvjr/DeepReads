package com.arielrjvr.deepreads.navigation

import kotlinx.serialization.Serializable

sealed interface Screen {
    // Onboarding
    @Serializable
    data object Welcome : Screen

    @Serializable
    data object Level : Screen

    // Main App
    @Serializable
    data object Home : Screen

    // Training Flow
    @Serializable
    data object TrainingConfig : Screen

    @Serializable
    data class TrainingSession(
        val wordsPerBlock: Int,
        val displaySpeed: Int
    ) : Screen

    @Serializable
    data class TrainingResults(
        val wordsRead: Int,
        val timeSpent: Int,
        val accuracy: Float
    ) : Screen

    // Speed Flow
    @Serializable
    data object SpeedConfig : Screen

    @Serializable
    data class SpeedSession(
        val targetWPM: Int,
        val sessionDurationMinutes: Int
    ) : Screen

    @Serializable
    data class SpeedResults(
        val wordsRead: Int,
        val timeSpent: Int,
        val wpm: Int,
        val isFirstTest: Boolean = false
    ) : Screen

    // Guided Reading Flow
    @Serializable
    data object GuidedReadingConfig : Screen

    @Serializable
    data class GuidedReadingSession(
        val wordsPerBlock: Int,
        val displaySpeed: Int
    ) : Screen

    @Serializable
    data class GuidedReadingResults(
        val wordsRead: Int,
        val timeSpent: Int,
        val accuracy: Float
    ) : Screen

    // Other
    @Serializable
    data object Stats : Screen

    @Serializable
    data object Settings : Screen
}