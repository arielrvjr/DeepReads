package com.arielrjvr.deepreads.shared.domain.model

data class TrainingConfig(
    val wordsPerBlock: Int = 3,
    val displaySpeed: Int = 500, // milliseconds
    val totalBlocks: Int = 50
)

data class SpeedConfig(
    val targetWPM: Int = 250,
    val sessionDurationMinutes: Int = 5
)
