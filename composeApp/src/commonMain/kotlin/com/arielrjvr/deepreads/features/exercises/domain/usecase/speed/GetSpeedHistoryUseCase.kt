package com.arielrjvr.deepreads.features.exercises.domain.usecase.speed

import com.arielrjvr.deepreads.features.exercises.domain.repository.SpeedHistoryRepository
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult
import kotlinx.coroutines.flow.Flow

class GetSpeedHistoryUseCase(
    private val repository: SpeedHistoryRepository
) {
    operator fun invoke(): Flow<List<SpeedTestResult>> {
        return repository.getSpeedHistory()
    }
}
