package com.arielrjvr.deepreads.features.onboarding.presentation.screens.level

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.level_help_1
import deepreads.composeapp.generated.resources.level_help_2
import deepreads.composeapp.generated.resources.level_help_3
import deepreads.composeapp.generated.resources.level_help_title
import deepreads.composeapp.generated.resources.level_subtitle
import deepreads.composeapp.generated.resources.level_title
import deepreads.composeapp.generated.resources.start_test
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LevelScreen(
    onContinue: () -> Unit = {},
    viewModel: LevelViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LevelContent(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
            if (event is LevelEvent.OnStartTestClick) {
                onContinue()
            }
        }
    )
}

@Composable
private fun LevelContent(
    state: LevelState,
    onEvent: (LevelEvent) -> Unit
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                style = MaterialTheme.typography.titleLarge,
                text = stringResource(Res.string.level_title)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                text = stringResource(Res.string.level_subtitle)
            )
            Spacer(modifier = Modifier.height(48.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = stringResource(Res.string.level_help_title)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = stringResource(Res.string.level_help_1)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = stringResource(Res.string.level_help_2)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = stringResource(Res.string.level_help_3)
                )
            }
            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { onEvent(LevelEvent.OnStartTestClick) },
                enabled = !state.isLoading
            ) {
                Text(text = stringResource(Res.string.start_test))
            }
        }
    }
}

@Preview
@Composable
private fun LevelScreenPreview() {
    LevelContent(
        state = LevelState(),
        onEvent = {}
    )
}
