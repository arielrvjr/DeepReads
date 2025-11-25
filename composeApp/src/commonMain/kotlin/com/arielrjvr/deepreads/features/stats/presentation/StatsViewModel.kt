package com.arielrjvr.deepreads.features.stats.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.GetSpeedHistoryUseCase
import com.arielrjvr.deepreads.features.exercises.domain.usecase.speed.GetSpeedWPMUseCase
import com.arielrjvr.deepreads.shared.domain.model.ReadingLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class StatsViewModel(
    private val getSpeedHistoryUseCase: GetSpeedHistoryUseCase,
    private val getSpeedWPMUseCase: GetSpeedWPMUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(StatsState())
    val state: StateFlow<StatsState> = _state.asStateFlow()

    init {
        loadStats()
    }

    private fun loadStats() {
        viewModelScope.launch {
            combine(
                getSpeedHistoryUseCase(),
                getSpeedWPMUseCase()
            ) { history, bestWPM ->
                if (history.isEmpty()) {
                    StatsState()
                } else {
                    val totalSessions = history.size
                    val totalWords = history.sumOf { it.wordsRead }
                    val totalTimeSeconds = history.sumOf { it.timeSpentSeconds }
                    val averageWPM = history.map { it.wpm }.average().roundToInt()

                    val firstWPM = history.firstOrNull()?.wpm ?: 0
                    val latestWPM = history.lastOrNull()?.wpm ?: 0
                    val improvement = if (firstWPM > 0) {
                        ((latestWPM - firstWPM).toFloat() / firstWPM * 100).roundToInt()
                    } else 0

                    val currentLevel = ReadingLevel.fromWPM(latestWPM)

                    StatsState(
                        speedHistory = history,
                        bestWPM = bestWPM,
                        currentLevel = currentLevel,
                        totalSessions = totalSessions,
                        totalWords = totalWords,
                        totalTimeSeconds = totalTimeSeconds,
                        averageWPM = averageWPM,
                        improvement = improvement
                    )
                }
            }.collect { newState ->
                _state.value = newState
            }
        }
    }
}
