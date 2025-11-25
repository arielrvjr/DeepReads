package com.arielrjvr.deepreads.features.exercises.presentation.speed.config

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
import com.arielrjvr.deepreads.shared.domain.model.SpeedConfig
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.close
import deepreads.composeapp.generated.resources.minutes_duration
import deepreads.composeapp.generated.resources.speed
import deepreads.composeapp.generated.resources.speed_config_subtitle
import deepreads.composeapp.generated.resources.speed_test_desc
import deepreads.composeapp.generated.resources.start
import deepreads.composeapp.generated.resources.words_per_minute
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.roundToInt

@Composable
@Preview
fun SpeedConfigScreen(
    onBack: () -> Unit = {},
    onStartSession: (SpeedConfig) -> Unit = {},
    viewModel: SpeedConfigViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SpeedConfigContent(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
            if (event is SpeedConfigEvent.OnStartSession) {
                val config = SpeedConfig(
                    targetWPM = state.targetWPM.roundToInt(),
                    sessionDurationMinutes = state.sessionDuration.roundToInt()
                )
                onStartSession(config)
            }
        },
        onBack = onBack
    )
}

@Composable
private fun SpeedConfigContent(
    state: SpeedConfigState,
    onEvent: (SpeedConfigEvent) -> Unit,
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
                title = stringResource(Res.string.speed),
                subtitle = stringResource(Res.string.speed_config_subtitle),
                description = stringResource(Res.string.speed_test_desc)
            )

            ConfigSliderSection(
                value = state.targetWPM,
                onValueChange = { onEvent(SpeedConfigEvent.OnTargetWPMChange(it)) },
                label = stringResource(Res.string.words_per_minute),
                valueRange = 100f..600f,
                steps = 9
            )

            Spacer(modifier = Modifier.height(24.dp))

            ConfigSliderSection(
                value = state.sessionDuration,
                onValueChange = { onEvent(SpeedConfigEvent.OnSessionDurationChange(it)) },
                label = stringResource(Res.string.minutes_duration),
                valueRange = 1f..15f,
                steps = 13
            )
        }

        // Start button
        StartButtonSection(
            label = stringResource(Res.string.start),
            onClick = { onEvent(SpeedConfigEvent.OnStartSession) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        )
    }
}
