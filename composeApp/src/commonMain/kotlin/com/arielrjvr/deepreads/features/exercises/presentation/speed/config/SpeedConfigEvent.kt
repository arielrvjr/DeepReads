package com.arielrjvr.deepreads.features.exercises.presentation.speed.config

sealed interface SpeedConfigEvent {
    data class OnTargetWPMChange(val wpm: Float) : SpeedConfigEvent
    data class OnSessionDurationChange(val duration: Float) : SpeedConfigEvent
    data object OnStartSession : SpeedConfigEvent
}
