package com.arielrjvr.deepreads.features.exercises.domain.usecase.speed

import com.arielrjvr.deepreads.features.exercises.domain.repository.SpeedHistoryRepository
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult

class SaveSpeedTestUseCase(
    private val repository: SpeedHistoryRepository
) {
    suspend operator fun invoke(result: SpeedTestResult) {
        repository.saveSpeedTest(result)
    }
}
