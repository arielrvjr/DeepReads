package com.arielrjvr.deepreads.features.exercises.presentation.speed.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arielrjvr.deepreads.features.exercises.domain.usecase.common.GetRandomTextUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.CalculateWPMUseCase
import com.arielrjvr.deepreads.shared.domain.model.SessionState
import com.arielrjvr.deepreads.shared.domain.model.SpeedConfig
import com.arielrjvr.deepreads.shared.domain.repository.TextRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SpeedSessionViewModel(
    private val getRandomTextUseCase: GetRandomTextUseCase,
    private val calculateWPMUseCase: CalculateWPMUseCase,
    private val textRepository: TextRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SpeedSessionState())
    val state: StateFlow<SpeedSessionState> = _state.asStateFlow()

    private var timerJob: Job? = null
    private var config: SpeedConfig = SpeedConfig()

    fun onEvent(event: SpeedSessionEvent) {
        when (event) {
            is SpeedSessionEvent.StartSession -> startSession(event.config)
            is SpeedSessionEvent.PauseSession -> pauseSession()
            is SpeedSessionEvent.ResumeSession -> resumeSession()
            is SpeedSessionEvent.FinishSession -> finishSession()
        }
    }

    private fun startSession(configuration: SpeedConfig) {
        config = configuration

        viewModelScope.launch {
            val text = getRandomTextUseCase()
            val words = textRepository.getWordList(text)
            val totalWords = words.size

            _state.update {
                it.copy(
                    currentText = text,
                    sessionState = SessionState.Running,
                    remainingSeconds = configuration.sessionDurationMinutes * 60,
                    totalWords = totalWords,
                    elapsedSeconds = 0,
                    progress = 0f
                )
            }

            startTimer()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            val totalSeconds = config.sessionDurationMinutes * 60

            while (_state.value.elapsedSeconds < totalSeconds &&
                   _state.value.sessionState == SessionState.Running) {
                delay(1000)

                val newElapsed = _state.value.elapsedSeconds + 1
                _state.update { currentState ->
                    currentState.copy(
                        elapsedSeconds = newElapsed,
                        remainingSeconds = totalSeconds - newElapsed,
                        progress = newElapsed.toFloat() / totalSeconds
                    )
                }

                if (newElapsed >= totalSeconds) {
                    completeSession()
                }
            }
        }
    }

    private fun pauseSession() {
        if (_state.value.sessionState == SessionState.Running) {
            _state.update { it.copy(sessionState = SessionState.Paused) }
            timerJob?.cancel()
        }
    }

    private fun resumeSession() {
        if (_state.value.sessionState == SessionState.Paused) {
            _state.update { it.copy(sessionState = SessionState.Running) }
            startTimer()
        }
    }

    private fun completeSession() {
        val currentState = _state.value
        val wpm = calculateWPMUseCase(currentState.totalWords, currentState.elapsedSeconds)

        _state.update {
            it.copy(
                sessionState = SessionState.Completed(
                    wordsRead = currentState.totalWords,
                    timeSpentSeconds = currentState.elapsedSeconds,
                    wpm = wpm
                )
            )
        }
    }

    private fun finishSession() {
        if (_state.value.sessionState == SessionState.Running) {
            val currentState = _state.value
            val wpm = calculateWPMUseCase(currentState.totalWords, currentState.elapsedSeconds)

            _state.update {
                it.copy(
                    sessionState = SessionState.Completed(
                        wordsRead = currentState.totalWords,
                        timeSpentSeconds = currentState.elapsedSeconds,
                        wpm = wpm
                    )
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
