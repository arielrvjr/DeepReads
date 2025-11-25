package com.arielrjvr.deepreads.shared.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SpeedTestResult(
    val wpm: Int,
    val wordsRead: Int,
    val timeSpentSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)
