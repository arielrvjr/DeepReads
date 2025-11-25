package com.arielrjvr.deepreads.features.exercises.presentation.speed.session

import com.arielrjvr.deepreads.shared.domain.model.SessionState

data class SpeedSessionState(
    val currentText: String = "",
    val sessionState: SessionState = SessionState.NotStarted,
    val progress: Float = 0f,
    val elapsedSeconds: Int = 0,
    val remainingSeconds: Int = 0,
    val totalWords: Int = 0
)
