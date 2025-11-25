package com.arielrjvr.deepreads.features.exercises.presentation.guided.config

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GuidedConfigViewModel : ViewModel() {

    private val _state = MutableStateFlow(GuidedConfigState())
    val state: StateFlow<GuidedConfigState> = _state.asStateFlow()

    fun onEvent(event: GuidedConfigEvent) {
        when (event) {
            is GuidedConfigEvent.OnWordsPerBlockChange -> {
                _state.update { it.copy(wordsPerBlock = event.words) }
            }
            is GuidedConfigEvent.OnDisplaySpeedChange -> {
                _state.update { it.copy(displaySpeed = event.speed) }
            }
            is GuidedConfigEvent.OnStartSession -> {
                // Handled by screen navigation
            }
        }
    }
}
