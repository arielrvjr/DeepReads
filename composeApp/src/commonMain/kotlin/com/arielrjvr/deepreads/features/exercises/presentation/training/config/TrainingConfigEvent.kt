package com.arielrjvr.deepreads.features.exercises.presentation.training.config

sealed interface TrainingConfigEvent {
    data class OnWordsPerBlockChange(val words: Float) : TrainingConfigEvent
    data class OnDisplaySpeedChange(val speed: Float) : TrainingConfigEvent
    data object OnStartSession : TrainingConfigEvent
}
