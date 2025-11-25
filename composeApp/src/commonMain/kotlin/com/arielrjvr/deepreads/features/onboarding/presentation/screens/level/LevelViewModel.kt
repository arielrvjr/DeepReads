package com.arielrjvr.deepreads.features.onboarding.presentation.screens.level

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LevelViewModel : ViewModel() {

    private val _state = MutableStateFlow(LevelState())
    val state: StateFlow<LevelState> = _state.asStateFlow()

    fun onEvent(event: LevelEvent) {
        when (event) {
            is LevelEvent.OnStartTestClick -> {
                // No business logic needed, just navigation
                // Navigation will be handled by the screen
            }
        }
    }
}
