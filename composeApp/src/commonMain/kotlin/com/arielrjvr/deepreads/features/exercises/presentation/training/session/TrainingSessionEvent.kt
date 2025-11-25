package com.arielrjvr.deepreads.features.exercises.presentation.training.session

import com.arielrjvr.deepreads.shared.domain.model.TrainingConfig

sealed interface TrainingSessionEvent {
    data class StartSession(val config: TrainingConfig) : TrainingSessionEvent
    data object PauseSession : TrainingSessionEvent
    data object ResumeSession : TrainingSessionEvent
    data object FinishSession : TrainingSessionEvent
}
