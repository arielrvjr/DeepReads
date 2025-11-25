package com.arielrjvr.deepreads.features.exercises.presentation.guided.config

sealed interface GuidedConfigEvent {
    data class OnWordsPerBlockChange(val words: Float) : GuidedConfigEvent
    data class OnDisplaySpeedChange(val speed: Float) : GuidedConfigEvent
    data object OnStartSession : GuidedConfigEvent
}
