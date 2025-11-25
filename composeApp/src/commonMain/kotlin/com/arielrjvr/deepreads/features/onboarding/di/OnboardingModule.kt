package com.arielrjvr.deepreads.features.onboarding.di

import com.arielrjvr.deepreads.features.onboarding.data.repository.OnboardingRepositoryImpl
import com.arielrjvr.deepreads.features.onboarding.domain.repository.OnboardingRepository
import com.arielrjvr.deepreads.features.onboarding.domain.usecase.CheckOnboardingStatusUseCase
import com.arielrjvr.deepreads.features.onboarding.domain.usecase.CompleteOnboardingUseCase
import com.arielrjvr.deepreads.features.onboarding.presentation.screens.level.LevelViewModel
import com.arielrjvr.deepreads.features.onboarding.presentation.screens.welcome.WelcomeViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val onboardingModule = module {
    // Repository
    singleOf(::OnboardingRepositoryImpl) bind OnboardingRepository::class

    // Use Cases
    factoryOf(::CompleteOnboardingUseCase)
    factoryOf(::CheckOnboardingStatusUseCase)

    // ViewModels
    viewModelOf(::WelcomeViewModel)
    viewModelOf(::LevelViewModel)
}
