package com.arielrjvr.deepreads.features.exercises.domain.usecase.speed

class CalculateWPMUseCase {
    operator fun invoke(wordsRead: Int, timeSpentSeconds: Int): Int {
        if (timeSpentSeconds == 0) return 0
        return ((wordsRead.toFloat() / timeSpentSeconds) * 60).toInt()
    }
}
