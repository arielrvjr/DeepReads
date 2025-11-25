package com.arielrjvr.deepreads.features.exercises.presentation.training.results

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arielrjvr.deepreads.core.ui.components.HomeButtonSection
import com.arielrjvr.deepreads.core.ui.components.ResultItemValue
import com.arielrjvr.deepreads.core.ui.utils.formatTime
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.accuracy
import deepreads.composeapp.generated.resources.home
import deepreads.composeapp.generated.resources.time_spent
import deepreads.composeapp.generated.resources.training_results_title
import deepreads.composeapp.generated.resources.training_session_subtitle
import deepreads.composeapp.generated.resources.words_read
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun TrainingResultsScreen(
    wordsRead: Int = 150,
    timeSpent: Int = 120,
    accuracy: Float = 0.95f,
    onBackToHome: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Main content - scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp)
                .padding(top = 48.dp, bottom = 160.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Success message
            Text(
                text = stringResource(Res.string.training_results_title),
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Light,
                    letterSpacing = 1.sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = stringResource(Res.string.training_session_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Stats - minimal and centered
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                ResultItemValue(
                    label = stringResource(Res.string.words_read),
                    value = "$wordsRead"
                )

                ResultItemValue(
                    label = stringResource(Res.string.time_spent),
                    value = formatTime(timeSpent)
                )

                ResultItemValue(
                    label = stringResource(Res.string.accuracy),
                    value = "${(accuracy * 100).toInt()}%"
                )
            }
        }

        // Home button - bottom center, circular
        HomeButtonSection(
            label = stringResource(Res.string.home),
            onClick = onBackToHome,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        )
    }
}

