package com.arielrjvr.deepreads.features.onboarding.presentation.screens.level

sealed interface LevelEvent {
    data object OnStartTestClick : LevelEvent
}
