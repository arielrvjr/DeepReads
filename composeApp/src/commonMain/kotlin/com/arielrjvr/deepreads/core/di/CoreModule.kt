package com.arielrjvr.deepreads.core.di

import com.arielrjvr.deepreads.core.data.preferences.PreferencesRepositoryImpl
import com.arielrjvr.deepreads.core.data.preferences.createDataStore
import com.arielrjvr.deepreads.core.data.resources.ResourceTextProvider
import com.arielrjvr.deepreads.core.domain.repository.PreferencesRepository
import com.arielrjvr.deepreads.core.presentation.viewmodel.AppViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreModule = module {
    // DataStore
    single { createDataStore() }

    // Resource Providers
    single { ResourceTextProvider(language = "es") }

    // Repositories
    singleOf(::PreferencesRepositoryImpl) bind PreferencesRepository::class

    // ViewModels
    viewModelOf(::AppViewModel)
}
