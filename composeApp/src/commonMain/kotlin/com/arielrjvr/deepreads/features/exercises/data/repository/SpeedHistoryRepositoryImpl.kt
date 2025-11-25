package com.arielrjvr.deepreads.features.exercises.data.repository

import com.arielrjvr.deepreads.features.exercises.data.local.SpeedHistoryLocalDataSource
import com.arielrjvr.deepreads.features.exercises.domain.repository.SpeedHistoryRepository
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult
import kotlinx.coroutines.flow.Flow

class SpeedHistoryRepositoryImpl(
    private val localDataSource: SpeedHistoryLocalDataSource
) : SpeedHistoryRepository {

    override suspend fun saveSpeedTest(result: SpeedTestResult) {
        localDataSource.saveSpeedTest(result)
    }

    override fun getSpeedHistory(): Flow<List<SpeedTestResult>> {
        return localDataSource.getSpeedHistory()
    }

    override fun getBestWPM(): Flow<Int> {
        return localDataSource.getBestWPM()
    }

    override fun getLatestWPM(): Flow<Int?> {
        return localDataSource.getLatestWPM()
    }
}
