package com.arielrjvr.deepreads.features.exercises.presentation.speed.results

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
import com.arielrjvr.deepreads.shared.domain.model.ReadingLevel
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.average_speed
import deepreads.composeapp.generated.resources.first_test_subtitle
import deepreads.composeapp.generated.resources.home
import deepreads.composeapp.generated.resources.level_advanced
import deepreads.composeapp.generated.resources.level_advanced_desc
import deepreads.composeapp.generated.resources.level_beginner
import deepreads.composeapp.generated.resources.level_beginner_desc
import deepreads.composeapp.generated.resources.level_expert
import deepreads.composeapp.generated.resources.level_expert_desc
import deepreads.composeapp.generated.resources.level_intermediate
import deepreads.composeapp.generated.resources.level_intermediate_desc
import deepreads.composeapp.generated.resources.speed_results_title
import deepreads.composeapp.generated.resources.speed_session_subtitle
import deepreads.composeapp.generated.resources.time_spent
import deepreads.composeapp.generated.resources.words_read
import deepreads.composeapp.generated.resources.wpm_unit
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun SpeedResultsScreen(
    wordsRead: Int = 200,
    timeSpent: Int = 180,
    wpm: Int = 67,
    onBackToHome: () -> Unit = {},
    isFirstTest: Boolean = false
) {
    val level = ReadingLevel.fromWPM(wpm)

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
                text = stringResource(Res.string.speed_results_title),
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Light,
                    letterSpacing = 1.sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = if (isFirstTest) {
                    stringResource(Res.string.first_test_subtitle)
                } else {
                    stringResource(Res.string.speed_session_subtitle)
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Reading Level Badge
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val levelTitle = when (level) {
                    ReadingLevel.BEGINNER -> stringResource(Res.string.level_beginner)
                    ReadingLevel.INTERMEDIATE -> stringResource(Res.string.level_intermediate)
                    ReadingLevel.ADVANCED -> stringResource(Res.string.level_advanced)
                    ReadingLevel.EXPERT -> stringResource(Res.string.level_expert)
                }

                val levelDesc = when (level) {
                    ReadingLevel.BEGINNER -> stringResource(Res.string.level_beginner_desc)
                    ReadingLevel.INTERMEDIATE -> stringResource(Res.string.level_intermediate_desc)
                    ReadingLevel.ADVANCED -> stringResource(Res.string.level_advanced_desc)
                    ReadingLevel.EXPERT -> stringResource(Res.string.level_expert_desc)
                }

                Text(
                    text = levelTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 1.sp
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = levelDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                // Show WPM range for current level
                val rangeText = if (level.maxWPM == Int.MAX_VALUE) {
                    "${level.minWPM}+ WPM"
                } else {
                    "${level.minWPM}-${level.maxWPM} WPM"
                }
                Text(
                    text = rangeText,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                    letterSpacing = 1.sp
                )
            }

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
                    label = stringResource(Res.string.average_speed),
                    value = "$wpm ${stringResource(Res.string.wpm_unit)}"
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

