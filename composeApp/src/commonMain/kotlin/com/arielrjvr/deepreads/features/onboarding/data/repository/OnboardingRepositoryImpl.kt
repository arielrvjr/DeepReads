package com.arielrjvr.deepreads.features.onboarding.data.repository

import com.arielrjvr.deepreads.core.domain.repository.PreferencesRepository
import com.arielrjvr.deepreads.features.onboarding.domain.repository.OnboardingRepository
import kotlinx.coroutines.flow.Flow

class OnboardingRepositoryImpl(
    private val preferencesRepository: PreferencesRepository
) : OnboardingRepository {

    override val isOnboardingCompleted: Flow<Boolean>
        get() = preferencesRepository.isOnboardingCompleted

    override suspend fun completeOnboarding() {
        preferencesRepository.setOnboardingCompleted(true)
    }
}
