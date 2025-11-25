package com.arielrjvr.deepreads.features.onboarding.presentation.screens.welcome

sealed interface WelcomeEvent {
    data object OnContinueClick : WelcomeEvent
}
