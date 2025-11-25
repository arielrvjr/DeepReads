package com.arielrjvr.deepreads.features.onboarding.domain.usecase

import com.arielrjvr.deepreads.features.onboarding.domain.repository.OnboardingRepository

class CompleteOnboardingUseCase(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke() {
        repository.completeOnboarding()
    }
}
