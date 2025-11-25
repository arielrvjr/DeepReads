package com.arielrjvr.deepreads.features.exercises.presentation.training.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arielrjvr.deepreads.features.exercises.domain.usecase.common.GetRandomTextUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.common.GetWordBlocksUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.training.CalculateAccuracyUseCase
import com.arielrjvr.deepreads.shared.domain.model.SessionState
import com.arielrjvr.deepreads.shared.domain.model.TrainingConfig
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TrainingSessionViewModel(
    private val getRandomTextUseCase: GetRandomTextUseCase,
    private val getWordBlocksUseCase: GetWordBlocksUseCase,
    private val calculateAccuracyUseCase: CalculateAccuracyUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TrainingSessionState())
    val state: StateFlow<TrainingSessionState> = _state.asStateFlow()

    private var sessionJob: Job? = null
    private var countdownJob: Job? = null
    private var timerJob: Job? = null
    private var blocks: List<List<String>> = emptyList()
    private var config: TrainingConfig = TrainingConfig()
    private var startTime: Long = 0L
    private var totalWordsRead = 0

    fun onEvent(event: TrainingSessionEvent) {
        when (event) {
            is TrainingSessionEvent.StartSession -> startSession(event.config)
            is TrainingSessionEvent.PauseSession -> pauseSession()
            is TrainingSessionEvent.ResumeSession -> resumeSession()
            is TrainingSessionEvent.FinishSession -> finishSession()
        }
    }

    private fun startSession(configuration: TrainingConfig) {
        config = configuration

        viewModelScope.launch {
            val text = getRandomTextUseCase()
            blocks = getWordBlocksUseCase(text, configuration.wordsPerBlock)

            _state.update {
                it.copy(
                    totalBlocks = blocks.size,
                    currentBlockIndex = 0
                )
            }

            startCountdown()
        }
    }

    private fun startCountdown() {
        _state.update { it.copy(isCountingDown = true, countdownSeconds = 3) }

        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            for (i in 3 downTo 1) {
                _state.update { it.copy(countdownSeconds = i) }
                delay(1000)
            }
            _state.update { it.copy(isCountingDown = false) }

            // Start actual session after countdown
            _state.update { it.copy(sessionState = SessionState.Running) }
            startTime = System.currentTimeMillis()
            startBlockDisplay()
            startTimer()
        }
    }

    private fun startBlockDisplay() {
        sessionJob?.cancel()
        sessionJob = viewModelScope.launch {
            for (i in blocks.indices) {
                if (_state.value.sessionState != SessionState.Running) break

                _state.update {
                    it.copy(
                        currentBlockIndex = i,
                        currentBlock = blocks[i],
                        progress = (i + 1).toFloat() / blocks.size
                    )
                }

                totalWordsRead += blocks[i].size

                delay(config.displaySpeed.toLong())
            }

            if (_state.value.sessionState == SessionState.Running) {
                completeSession()
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_state.value.sessionState == SessionState.Running) {
                delay(1000)
                _state.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
            }
        }
    }

    private fun pauseSession() {
        if (_state.value.sessionState == SessionState.Running) {
            _state.update { it.copy(sessionState = SessionState.Paused) }
            sessionJob?.cancel()
            timerJob?.cancel()
        }
    }

    private fun resumeSession() {
        if (_state.value.sessionState == SessionState.Paused) {
            _state.update { it.copy(sessionState = SessionState.Running) }
            // Resume from current block
            val remainingBlocks = blocks.subList(_state.value.currentBlockIndex, blocks.size)
            blocks = remainingBlocks
            _state.update {
                it.copy(
                    totalBlocks = remainingBlocks.size,
                    currentBlockIndex = 0
                )
            }
            startBlockDisplay()
            startTimer()
        }
    }

    private fun completeSession() {
        val elapsedTime = ((System.currentTimeMillis() - startTime) / 1000).toInt()
        val accuracy = calculateAccuracyUseCase()

        _state.update {
            it.copy(
                sessionState = SessionState.Completed(
                    wordsRead = totalWordsRead,
                    timeSpentSeconds = elapsedTime,
                    accuracy = accuracy
                )
            )
        }
    }

    private fun finishSession() {
        if (_state.value.sessionState == SessionState.Running) {
            completeSession()
        }
    }

    fun getAllBlocks(): List<List<String>> = blocks

    override fun onCleared() {
        super.onCleared()
        sessionJob?.cancel()
        countdownJob?.cancel()
        timerJob?.cancel()
    }
}
