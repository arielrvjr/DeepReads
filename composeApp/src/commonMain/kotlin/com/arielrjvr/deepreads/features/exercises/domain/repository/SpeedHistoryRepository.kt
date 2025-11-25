package com.arielrjvr.deepreads.features.exercises.domain.repository

import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult
import kotlinx.coroutines.flow.Flow

interface SpeedHistoryRepository {
    suspend fun saveSpeedTest(result: SpeedTestResult)
    fun getSpeedHistory(): Flow<List<SpeedTestResult>>
    fun getBestWPM(): Flow<Int>
    fun getLatestWPM(): Flow<Int?>
}
