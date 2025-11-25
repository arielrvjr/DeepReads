package com.arielrjvr.deepreads.shared.domain.model

sealed class SessionState {
    data object NotStarted : SessionState()
    data object Running : SessionState()
    data object Paused : SessionState()
    data class Completed(
        val wordsRead: Int,
        val timeSpentSeconds: Int,
        val accuracy: Float? = null,
        val wpm: Int? = null
    ) : SessionState()
}
