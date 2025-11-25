package com.arielrjvr.deepreads.features.onboarding.presentation.screens.welcome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import deepreads.composeapp.generated.resources.continue_button
import deepreads.composeapp.generated.resources.welcome_subtitle
import deepreads.composeapp.generated.resources.welcome_title
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun WelcomeScreen(
    onContinue: () -> Unit = {},
    viewModel: WelcomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    WelcomeContent(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
            if (event is WelcomeEvent.OnContinueClick) {
                onContinue()
            }
        }
    )
}

@Composable
private fun WelcomeContent(
    state: WelcomeState,
    onEvent: (WelcomeEvent) -> Unit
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
                style = MaterialTheme.typography.displayMedium,
                text = stringResource(Res.string.welcome_title)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                text = stringResource(Res.string.welcome_subtitle)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { onEvent(WelcomeEvent.OnContinueClick) },
                enabled = !state.isLoading
            ) {
                Text(text = stringResource(Res.string.continue_button))
            }
        }
    }
}

@Preview
@Composable
private fun WelcomeScreenPreview() {
    WelcomeContent(
        state = WelcomeState(),
        onEvent = {}
    )
}
