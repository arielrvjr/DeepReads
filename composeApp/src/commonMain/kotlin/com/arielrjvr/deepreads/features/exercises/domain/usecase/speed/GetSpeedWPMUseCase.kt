package com.arielrjvr.deepreads.features.exercises.domain.usecase.speed

import com.arielrjvr.deepreads.features.exercises.domain.repository.SpeedHistoryRepository
import kotlinx.coroutines.flow.Flow

class GetSpeedWPMUseCase (
    private val repository: SpeedHistoryRepository
) {
    operator fun invoke(): Flow<Int> {
        return repository.getBestWPM()
    }
}
