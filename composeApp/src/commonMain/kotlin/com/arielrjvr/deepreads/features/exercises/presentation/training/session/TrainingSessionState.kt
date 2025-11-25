package com.arielrjvr.deepreads.features.exercises.presentation.training.session

import com.arielrjvr.deepreads.shared.domain.model.SessionState

data class TrainingSessionState(
    val currentBlock: List<String> = emptyList(),
    val currentBlockIndex: Int = 0,
    val totalBlocks: Int = 0,
    val sessionState: SessionState = SessionState.NotStarted,
    val progress: Float = 0f,
    val elapsedSeconds: Int = 0,
    val countdownSeconds: Int = 0,
    val isCountingDown: Boolean = false
)
