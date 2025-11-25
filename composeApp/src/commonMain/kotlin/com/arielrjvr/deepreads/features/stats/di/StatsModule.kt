package com.arielrjvr.deepreads.features.stats.di

import com.arielrjvr.deepreads.features.stats.presentation.StatsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val statsModule = module {
    // ViewModels
    viewModelOf(::StatsViewModel)
}
