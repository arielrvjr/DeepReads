package com.arielrjvr.deepreads.features.exercises.presentation.guided.config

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
import deepreads.composeapp.generated.resources.close
import deepreads.composeapp.generated.resources.guided_config_subtitle
import deepreads.composeapp.generated.resources.guided_reading
import deepreads.composeapp.generated.resources.guided_reading_desc
import deepreads.composeapp.generated.resources.milliseconds_per_block
import deepreads.composeapp.generated.resources.start
import deepreads.composeapp.generated.resources.words_per_block_label
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.roundToInt

@Composable
@Preview
fun GuidedReadingConfigScreen(
    onBack: () -> Unit = {},
    onStartSession: (TrainingConfig) -> Unit = {},
    viewModel: GuidedConfigViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    GuidedConfigContent(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
            if (event is GuidedConfigEvent.OnStartSession) {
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
private fun GuidedConfigContent(
    state: GuidedConfigState,
    onEvent: (GuidedConfigEvent) -> Unit,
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
                title = stringResource(Res.string.guided_reading),
                subtitle = stringResource(Res.string.guided_config_subtitle),
                description = stringResource(Res.string.guided_reading_desc)
            )

            ConfigSliderSection(
                value = state.wordsPerBlock,
                onValueChange = { onEvent(GuidedConfigEvent.OnWordsPerBlockChange(it)) },
                label = stringResource(Res.string.words_per_block_label),
                valueRange = 2f..8f,
                steps = 5
            )

            Spacer(modifier = Modifier.height(24.dp))

            ConfigSliderSection(
                value = state.displaySpeed,
                onValueChange = { onEvent(GuidedConfigEvent.OnDisplaySpeedChange(it)) },
                label = stringResource(Res.string.milliseconds_per_block),
                valueRange = 400f..2000f,
                steps = 15
            )
        }

        // Start button
        StartButtonSection(
            label = stringResource(Res.string.start),
            onClick = { onEvent(GuidedConfigEvent.OnStartSession) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        )
    }
}
