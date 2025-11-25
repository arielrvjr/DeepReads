package com.arielrjvr.deepreads.features.stats.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.average_wpm
import deepreads.composeapp.generated.resources.back
import deepreads.composeapp.generated.resources.best_wpm
import deepreads.composeapp.generated.resources.complete_first_test
import deepreads.composeapp.generated.resources.current_level
import deepreads.composeapp.generated.resources.general_stats
import deepreads.composeapp.generated.resources.improvement
import deepreads.composeapp.generated.resources.level_advanced
import deepreads.composeapp.generated.resources.level_advanced_desc
import deepreads.composeapp.generated.resources.level_beginner
import deepreads.composeapp.generated.resources.level_beginner_desc
import deepreads.composeapp.generated.resources.level_expert
import deepreads.composeapp.generated.resources.level_expert_desc
import deepreads.composeapp.generated.resources.level_intermediate
import deepreads.composeapp.generated.resources.level_intermediate_desc
import deepreads.composeapp.generated.resources.no_stats_yet
import deepreads.composeapp.generated.resources.reading_speed_stats
import deepreads.composeapp.generated.resources.stats_title
import deepreads.composeapp.generated.resources.tests_completed
import deepreads.composeapp.generated.resources.total_time
import deepreads.composeapp.generated.resources.total_words_read
import deepreads.composeapp.generated.resources.your_progress
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun StatsScreen(
    onBack: () -> Unit = {},
    viewModel: StatsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(Res.string.stats_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (state.speedHistory.isEmpty()) {
            // Show empty state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = stringResource(Res.string.no_stats_yet),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                    Text(
                        text = stringResource(Res.string.complete_first_test),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(Res.string.your_progress),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Current level
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(Res.string.current_level),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = stringResource(getLevelTitleResource(state.currentLevel)),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = stringResource(getLevelDescResource(state.currentLevel)),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Overall stats
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(Res.string.general_stats),
                            style = MaterialTheme.typography.titleMedium
                        )
                        StatRow(
                            label = stringResource(Res.string.tests_completed),
                            value = "${state.totalSessions}"
                        )
                        StatRow(
                            label = stringResource(Res.string.total_words_read),
                            value = formatNumber(state.totalWords)
                        )
                        StatRow(
                            label = stringResource(Res.string.total_time),
                            value = formatTotalTime(state.totalTimeSeconds)
                        )
                    }
                }

                // Speed stats
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(Res.string.reading_speed_stats),
                            style = MaterialTheme.typography.titleMedium
                        )
                        StatRow(
                            label = stringResource(Res.string.average_wpm),
                            value = "${state.averageWPM}"
                        )
                        StatRow(
                            label = stringResource(Res.string.best_wpm),
                            value = "${state.bestWPM}"
                        )
                        if (state.speedHistory.size > 1) {
                            val improvementSign = if (state.improvement >= 0) "+" else ""
                            StatRow(
                                label = stringResource(Res.string.improvement),
                                value = "$improvementSign${state.improvement}%"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

private fun getLevelTitleResource(level: com.arielrjvr.deepreads.shared.domain.model.ReadingLevel) = when (level) {
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.BEGINNER -> Res.string.level_beginner
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.INTERMEDIATE -> Res.string.level_intermediate
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.ADVANCED -> Res.string.level_advanced
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.EXPERT -> Res.string.level_expert
}

private fun getLevelDescResource(level: com.arielrjvr.deepreads.shared.domain.model.ReadingLevel) = when (level) {
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.BEGINNER -> Res.string.level_beginner_desc
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.INTERMEDIATE -> Res.string.level_intermediate_desc
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.ADVANCED -> Res.string.level_advanced_desc
    com.arielrjvr.deepreads.shared.domain.model.ReadingLevel.EXPERT -> Res.string.level_expert_desc
}

private fun formatNumber(number: Int): String {
    return number.toString().reversed().chunked(3).joinToString(",").reversed()
}

private fun formatTotalTime(seconds: Int): String {
    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    return when {
        hours > 0 -> "${hours}h ${minutes}m"
        minutes > 0 -> "${minutes}m"
        else -> "${seconds}s"
    }
}
