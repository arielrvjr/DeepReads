package com.arielrjvr.deepreads.features.stats.presentation

import com.arielrjvr.deepreads.shared.domain.model.ReadingLevel
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult

data class StatsState(
    val speedHistory: List<SpeedTestResult> = emptyList(),
    val bestWPM: Int = 0,
    val currentLevel: ReadingLevel = ReadingLevel.BEGINNER,
    val totalSessions: Int = 0,
    val totalWords: Int = 0,
    val totalTimeSeconds: Int = 0,
    val averageWPM: Int = 0,
    val improvement: Int = 0
)
