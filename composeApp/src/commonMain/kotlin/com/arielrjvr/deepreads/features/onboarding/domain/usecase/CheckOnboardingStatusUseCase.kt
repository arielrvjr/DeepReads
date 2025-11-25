package com.arielrjvr.deepreads.features.onboarding.domain.usecase

import com.arielrjvr.deepreads.features.onboarding.domain.repository.OnboardingRepository
import kotlinx.coroutines.flow.Flow

class CheckOnboardingStatusUseCase(
    private val repository: OnboardingRepository
) {
    operator fun invoke(): Flow<Boolean> {
        return repository.isOnboardingCompleted
    }
}
