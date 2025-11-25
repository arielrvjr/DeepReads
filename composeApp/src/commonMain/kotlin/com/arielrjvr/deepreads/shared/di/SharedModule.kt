package com.arielrjvr.deepreads.shared.di

import com.arielrjvr.deepreads.shared.data.repository.TextRepositoryImpl
import com.arielrjvr.deepreads.shared.domain.repository.TextRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val sharedModule = module {
    // Repositories
    singleOf(::TextRepositoryImpl) bind TextRepository::class
}
