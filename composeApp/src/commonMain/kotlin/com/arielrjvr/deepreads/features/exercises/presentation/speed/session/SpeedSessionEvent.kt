package com.arielrjvr.deepreads.features.exercises.presentation.speed.session

import com.arielrjvr.deepreads.shared.domain.model.SpeedConfig

sealed interface SpeedSessionEvent {
    data class StartSession(val config: SpeedConfig) : SpeedSessionEvent
    data object PauseSession : SpeedSessionEvent
    data object ResumeSession : SpeedSessionEvent
    data object FinishSession : SpeedSessionEvent
}
