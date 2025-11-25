package com.arielrjvr.deepreads.core.domain.repository

import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    val isOnboardingCompleted: Flow<Boolean>
    val isDarkModeEnabled: Flow<Boolean>

    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun setDarkModeEnabled(enabled: Boolean)
}
