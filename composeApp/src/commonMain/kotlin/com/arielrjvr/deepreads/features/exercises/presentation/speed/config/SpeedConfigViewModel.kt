package com.arielrjvr.deepreads.features.exercises.presentation.speed.config

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SpeedConfigViewModel : ViewModel() {

    private val _state = MutableStateFlow(SpeedConfigState())
    val state: StateFlow<SpeedConfigState> = _state.asStateFlow()

    fun onEvent(event: SpeedConfigEvent) {
        when (event) {
            is SpeedConfigEvent.OnTargetWPMChange -> {
                _state.update { it.copy(targetWPM = event.wpm) }
            }
            is SpeedConfigEvent.OnSessionDurationChange -> {
                _state.update { it.copy(sessionDuration = event.duration) }
            }
            is SpeedConfigEvent.OnStartSession -> {
                // Handled by screen navigation
            }
        }
    }
}
