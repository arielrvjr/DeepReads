package com.arielrjvr.deepreads.features.exercises.di

import com.arielrjvr.deepreads.features.exercises.data.local.SpeedHistoryLocalDataSource
import com.arielrjvr.deepreads.features.exercises.data.repository.SpeedHistoryRepositoryImpl
import com.arielrjvr.deepreads.features.exercises.domain.repository.SpeedHistoryRepository
import com.arielrjvr.deepreads.features.exercises.domain.usecase.common.GetRandomTextUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.common.GetWordBlocksUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.CalculateWPMUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.GetSpeedHistoryUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.GetSpeedWPMUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.SaveSpeedTestUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.training.CalculateAccuracyUseCase
import com.arielrjvr.deepreads.features.exercises.presentation.guided.config.GuidedConfigViewModel
import com.arielrjvr.deepreads.features.exercises.presentation.speed.config.SpeedConfigViewModel
import com.arielrjvr.deepreads.features.exercises.presentation.speed.session.SpeedSessionViewModel
import com.arielrjvr.deepreads.features.exercises.presentation.training.config.TrainingConfigViewModel
import com.arielrjvr.deepreads.features.exercises.presentation.training.session.TrainingSessionViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val exercisesModule = module {
    // Data Sources
    singleOf(::SpeedHistoryLocalDataSource)

    // Repositories
    singleOf(::SpeedHistoryRepositoryImpl) bind SpeedHistoryRepository::class

    // Use Cases - Common
    factoryOf(::GetRandomTextUseCase)
    factoryOf(::GetWordBlocksUseCase)

    // Use Cases - Speed
    factoryOf(::SaveSpeedTestUseCase)
    factoryOf(::GetSpeedHistoryUseCase)
    factoryOf(::GetSpeedWPMUseCase)
    factoryOf(::CalculateWPMUseCase)

    // Use Cases - Training
    factoryOf(::CalculateAccuracyUseCase)

    // ViewModels
    viewModelOf(::SpeedConfigViewModel)
    viewModelOf(::SpeedSessionViewModel)
    viewModelOf(::TrainingConfigViewModel)
    viewModelOf(::TrainingSessionViewModel)
    viewModelOf(::GuidedConfigViewModel)
}
