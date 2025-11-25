package com.arielrjvr.deepreads.features.exercises.domain.usecase.training

import kotlin.random.Random

class CalculateAccuracyUseCase {
    operator fun invoke(): Float {
        // Simulate accuracy between 85% and 100%
        // TODO: Implement real accuracy tracking when comprehension questions are added
        return Random.nextFloat() * 0.15f + 0.85f
    }
}
