package com.arielrjvr.deepreads.features.exercises.presentation.training.config

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TrainingConfigViewModel : ViewModel() {

    private val _state = MutableStateFlow(TrainingConfigState())
    val state: StateFlow<TrainingConfigState> = _state.asStateFlow()

    fun onEvent(event: TrainingConfigEvent) {
        when (event) {
            is TrainingConfigEvent.OnWordsPerBlockChange -> {
                _state.update { it.copy(wordsPerBlock = event.words) }
            }
            is TrainingConfigEvent.OnDisplaySpeedChange -> {
                _state.update { it.copy(displaySpeed = event.speed) }
            }
            is TrainingConfigEvent.OnStartSession -> {
                // Handled by screen navigation
            }
        }
    }
}
