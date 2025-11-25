package com.arielrjvr.deepreads.features.exercises.presentation.guided.session

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arielrjvr.deepreads.features.exercises.presentation.training.session.TrainingSessionEvent
import com.arielrjvr.deepreads.features.exercises.presentation.training.session.TrainingSessionViewModel
import com.arielrjvr.deepreads.shared.domain.model.SessionState
import com.arielrjvr.deepreads.shared.domain.model.TrainingConfig
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.close
import deepreads.composeapp.generated.resources.get_ready
import deepreads.composeapp.generated.resources.pause
import deepreads.composeapp.generated.resources.paused_label
import deepreads.composeapp.generated.resources.resume
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun GuidedReadingSessionScreen(
    config: TrainingConfig = TrainingConfig(),
    onBack: () -> Unit = {},
    onFinish: (wordsRead: Int, timeSpent: Int, accuracy: Float) -> Unit = { _, _, _ -> },
    viewModel: TrainingSessionViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(TrainingSessionEvent.StartSession(config))
    }

    LaunchedEffect(state.sessionState) {
        if (state.sessionState is SessionState.Completed) {
            val completed = state.sessionState as SessionState.Completed
            onFinish(
                completed.wordsRead,
                completed.timeSpentSeconds,
                completed.accuracy ?: 0f
            )
        }
    }

    GuidedReadingSessionContent(
        state = state,
        allBlocks = viewModel.getAllBlocks(),
        onEvent = viewModel::onEvent,
        onBack = onBack
    )
}

@Composable
private fun GuidedReadingSessionContent(
    state: com.arielrjvr.deepreads.features.exercises.presentation.training.session.TrainingSessionState,
    allBlocks: List<List<String>>,
    onEvent: (TrainingSessionEvent) -> Unit,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Close button - top left, minimal
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .alpha(0.6f)
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = stringResource(Res.string.close),
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
        }

        // Progress bar - subtle, at top
        LinearProgressIndicator(
            progress = { if (state.isCountingDown) 0f else state.progress },
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(top = 8.dp)
                .alpha(0.3f),
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )

        // Main content - centered
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Countdown or guided reading
            AnimatedContent(
                targetState = when {
                    state.isCountingDown -> "countdown"
                    state.sessionState is SessionState.Paused -> "paused"
                    else -> "reading"
                },
                transitionSpec = {
                    fadeIn(animationSpec = tween(400)) togetherWith
                            fadeOut(animationSpec = tween(400))
                }
            ) { animState ->
                when (animState) {
                    "countdown" -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = stringResource(Res.string.get_ready),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.height(32.dp))
                            Text(
                                text = "${state.countdownSeconds}",
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontSize = 120.sp
                                ),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    "paused" -> {
                        Text(
                            text = stringResource(Res.string.paused_label),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            letterSpacing = 3.sp
                        )
                    }
                    else -> {
                        // Guided reading with full text
                        GuidedReadingText(
                            currentBlockIndex = state.currentBlockIndex,
                            allBlocks = allBlocks
                        )
                    }
                }
            }
        }

        // Bottom controls - minimal and subtle
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Stats - minimal
            if (!state.isCountingDown) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${state.currentBlockIndex + 1} / ${state.totalBlocks}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                    Text(
                        text = formatTime(state.elapsedSeconds),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Pause/Resume button - circular, centered
                FilledIconButton(
                    onClick = {
                        if (state.sessionState is SessionState.Running) {
                            onEvent(TrainingSessionEvent.PauseSession)
                        } else if (state.sessionState is SessionState.Paused) {
                            onEvent(TrainingSessionEvent.ResumeSession)
                        }
                    },
                    modifier = Modifier.size(56.dp),
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Icon(
                        if (state.sessionState is SessionState.Running) Icons.Default.Pause
                        else Icons.Default.PlayArrow,
                        contentDescription = if (state.sessionState is SessionState.Running) {
                            stringResource(Res.string.pause)
                        } else {
                            stringResource(Res.string.resume)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun GuidedReadingText(
    currentBlockIndex: Int,
    allBlocks: List<List<String>>
) {
    if (allBlocks.isEmpty()) return

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Build text with highlighted current block
        val annotatedText = buildAnnotatedString {
            allBlocks.forEachIndexed { blockIndex, block ->
                val isCurrentBlock = blockIndex == currentBlockIndex

                block.forEachIndexed { wordIndex, word ->
                    // Determine if this is the focus word
                    val isFocusWord = if (block.size % 2 == 0) {
                        // Even: focus is between words, so we mark the word before the middle
                        wordIndex == (block.size / 2) - 1
                    } else {
                        // Odd: focus is the middle word
                        wordIndex == block.size / 2
                    }

                    withStyle(
                        style = SpanStyle(
                            color = when {
                                isCurrentBlock -> MaterialTheme.colorScheme.onBackground
                                else -> MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
                            },
                            fontWeight = if (isCurrentBlock) FontWeight.SemiBold else FontWeight.Normal,
                            fontSize = 18.sp,
                            background = if (isCurrentBlock && isFocusWord) {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                            } else {
                                androidx.compose.ui.graphics.Color.Transparent
                            }
                        )
                    ) {
                        append(word)
                    }

                    // Add space after word unless it's the last word
                    if (wordIndex < block.size - 1 || blockIndex < allBlocks.size - 1) {
                        append(" ")
                    }
                }
            }
        }

        Text(
            text = annotatedText,
            style = MaterialTheme.typography.bodyLarge.copy(
                lineHeight = 32.sp
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "$mins:${secs.toString().padStart(2, '0')}"
}
