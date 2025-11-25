package com.arielrjvr.deepreads.features.exercises.presentation.speed.session

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arielrjvr.deepreads.shared.domain.model.SessionState
import com.arielrjvr.deepreads.shared.domain.model.SpeedConfig
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.close
import deepreads.composeapp.generated.resources.elapsed_time
import deepreads.composeapp.generated.resources.finish_session
import deepreads.composeapp.generated.resources.pause
import deepreads.composeapp.generated.resources.paused
import deepreads.composeapp.generated.resources.read_at_your_pace
import deepreads.composeapp.generated.resources.remaining_time
import deepreads.composeapp.generated.resources.resume
import deepreads.composeapp.generated.resources.session_paused
import deepreads.composeapp.generated.resources.speed_session
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun SpeedSessionScreen(
    config: SpeedConfig = SpeedConfig(),
    onBack: () -> Unit = {},
    onFinish: (wordsRead: Int, timeSpent: Int, wpm: Int) -> Unit = { _, _, _ -> },
    viewModel: SpeedSessionViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(SpeedSessionEvent.StartSession(config))
    }

    LaunchedEffect(state.sessionState) {
        if (state.sessionState is SessionState.Completed) {
            val completed = state.sessionState as SessionState.Completed
            onFinish(
                completed.wordsRead,
                completed.timeSpentSeconds,
                completed.wpm ?: 0
            )
        }
    }

    SpeedSessionContent(
        state = state,
        onEvent = viewModel::onEvent,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SpeedSessionContent(
    state: SpeedSessionState,
    onEvent: (SpeedSessionEvent) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(Res.string.speed_session)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = stringResource(Res.string.close)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                actions = {
                    when (state.sessionState) {
                        is SessionState.Running -> {
                            IconButton(
                                onClick = { onEvent(SpeedSessionEvent.PauseSession) }
                            ) {
                                Icon(
                                    Icons.Default.Pause,
                                    contentDescription = stringResource(Res.string.pause)
                                )
                            }
                        }
                        is SessionState.Paused -> {
                            IconButton(
                                onClick = { onEvent(SpeedSessionEvent.ResumeSession) }
                            ) {
                                Icon(
                                    Icons.Default.PlayArrow,
                                    contentDescription = stringResource(Res.string.resume)
                                )
                            }
                        }
                        else -> {}
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Progress indicator
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(Res.string.elapsed_time, formatTime(state.elapsedSeconds)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(Res.string.remaining_time, formatTime(state.remainingSeconds)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { state.progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Text reading area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if (state.sessionState is SessionState.Paused) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(Res.string.paused),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Text(
                        text = state.currentText,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (state.sessionState is SessionState.Paused) {
                        stringResource(Res.string.session_paused)
                    } else {
                        stringResource(Res.string.read_at_your_pace)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { onEvent(SpeedSessionEvent.FinishSession) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(Res.string.finish_session))
                }
            }
        }
    }
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "$mins:${secs.toString().padStart(2, '0')}"
}
