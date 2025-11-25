package com.arielrjvr.deepreads

import androidx.compose.ui.window.ComposeUIViewController
import com.arielrjvr.deepreads.core.di.coreModule
import com.arielrjvr.deepreads.features.exercises.di.exercisesModule
import com.arielrjvr.deepreads.features.onboarding.di.onboardingModule
import com.arielrjvr.deepreads.features.stats.di.statsModule
import com.arielrjvr.deepreads.shared.di.sharedModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(coreModule, sharedModule, onboardingModule, exercisesModule, statsModule)
    }
}

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}