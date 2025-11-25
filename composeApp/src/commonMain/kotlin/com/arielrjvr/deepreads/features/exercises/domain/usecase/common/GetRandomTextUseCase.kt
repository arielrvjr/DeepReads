package com.arielrjvr.deepreads.features.exercises.domain.usecase.common

import com.arielrjvr.deepreads.shared.domain.repository.TextRepository

class GetRandomTextUseCase(
    private val repository: TextRepository
) {
    suspend operator fun invoke(): String {
        return repository.getRandomText()
    }
}
