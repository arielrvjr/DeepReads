package com.arielrjvr.deepreads.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import deepreads.composeapp.generated.resources.Res
import deepreads.composeapp.generated.resources.app_name
import deepreads.composeapp.generated.resources.app_tagline
import deepreads.composeapp.generated.resources.guided_reading
import deepreads.composeapp.generated.resources.guided_reading_short
import deepreads.composeapp.generated.resources.settings_title
import deepreads.composeapp.generated.resources.speed_test
import deepreads.composeapp.generated.resources.speed_test_short
import deepreads.composeapp.generated.resources.stats_title
import deepreads.composeapp.generated.resources.word_blocks
import deepreads.composeapp.generated.resources.word_blocks_short
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun HomeScreen(
    onNavigateToSpeedTest: () -> Unit = {},
    onNavigateToWordBlocks: () -> Unit = {},
    onNavigateToGuidedReading: () -> Unit = {},
    onNavigateToStats: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top icons - minimal
        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onNavigateToStats,
                modifier = Modifier.alpha(0.6f)
            ) {
                Icon(
                    Icons.Default.BarChart,
                    contentDescription = stringResource(Res.string.stats_title),
                    tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
            IconButton(
                onClick = onNavigateToSettings,
                modifier = Modifier.alpha(0.6f)
            ) {
                Icon(
                    Icons.Default.Settings,
                    contentDescription = stringResource(Res.string.settings_title),
                    tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        }

        // Main content - centered
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // App title - elegant and minimal
            Text(
                text = stringResource(Res.string.app_name),
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.Light,
                    letterSpacing = 1.sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(Res.string.app_tagline),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(64.dp))

            // Speed Test card
            MinimalModeCard(
                title = stringResource(Res.string.speed_test),
                description = stringResource(Res.string.speed_test_short),
                onClick = onNavigateToSpeedTest
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Word Blocks mode card
            MinimalModeCard(
                title = stringResource(Res.string.word_blocks),
                description = stringResource(Res.string.word_blocks_short),
                onClick = onNavigateToWordBlocks
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Guided Reading mode card
            MinimalModeCard(
                title = stringResource(Res.string.guided_reading),
                description = stringResource(Res.string.guided_reading_short),
                onClick = onNavigateToGuidedReading
            )
        }
    }
}

@Composable
private fun MinimalModeCard(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                letterSpacing = 0.5.sp
            )
        }
    }
}
