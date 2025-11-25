package com.arielrjvr.deepreads.features.exercises.presentation.training.config

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arielrjvr.deepreads.core.ui.components.CenteredScreenLayout
import com.arielrjvr.deepreads.core.ui.components.CloseIconButton
import com.arielrjvr.deepreads.core.ui.components.ConfigScreenHeader
import com.arielrjvr.deepreads.core.ui.components.ConfigSliderSection
import com.arielrjvr.deepreads.core.ui.components.StartButtonSection
import com.arielrjvr.deepreads.shared.domain.model.TrainingConfig
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.blocks
import deepreads.composeapp.generated.resources.close
import deepreads.composeapp.generated.resources.milliseconds_per_block
import deepreads.composeapp.generated.resources.start
import deepreads.composeapp.generated.resources.training_config_subtitle
import deepreads.composeapp.generated.resources.word_blocks_desc
import deepreads.composeapp.generated.resources.words_per_block_label
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.roundToInt

@Composable
@Preview
fun TrainingConfigScreen(
    onBack: () -> Unit = {},
    onStartSession: (TrainingConfig) -> Unit = {},
    viewModel: TrainingConfigViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    TrainingConfigContent(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
            if (event is TrainingConfigEvent.OnStartSession) {
                val config = TrainingConfig(
                    wordsPerBlock = state.wordsPerBlock.roundToInt(),
                    displaySpeed = state.displaySpeed.roundToInt()
                )
                onStartSession(config)
            }
        },
        onBack = onBack
    )
}

@Composable
private fun TrainingConfigContent(
    state: TrainingConfigState,
    onEvent: (TrainingConfigEvent) -> Unit,
    onBack: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Close button
        CloseIconButton(
            onClick = onBack,
            contentDescription = stringResource(Res.string.close),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        )

        // Main content
        CenteredScreenLayout(horizontalPadding = 8) {
            ConfigScreenHeader(
                title = stringResource(Res.string.blocks),
                subtitle = stringResource(Res.string.training_config_subtitle),
                description = stringResource(Res.string.word_blocks_desc)
            )

            ConfigSliderSection(
                value = state.wordsPerBlock,
                onValueChange = { onEvent(TrainingConfigEvent.OnWordsPerBlockChange(it)) },
                label = stringResource(Res.string.words_per_block_label),
                valueRange = 2f..8f,
                steps = 5
            )

            Spacer(modifier = Modifier.height(24.dp))

            ConfigSliderSection(
                value = state.displaySpeed,
                onValueChange = { onEvent(TrainingConfigEvent.OnDisplaySpeedChange(it)) },
                label = stringResource(Res.string.milliseconds_per_block),
                valueRange = 200f..2000f,
                steps = 17
            )
        }

        // Start button
        StartButtonSection(
            label = stringResource(Res.string.start),
            onClick = { onEvent(TrainingConfigEvent.OnStartSession) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        )
    }
}
