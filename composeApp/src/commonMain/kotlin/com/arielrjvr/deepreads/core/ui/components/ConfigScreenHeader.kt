package com.arielrjvr.deepreads.core.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Reusable header section for config screens
 * Displays title, subtitle, and description with consistent styling
 */
@Composable
fun ConfigScreenHeader(
    title: String,
    subtitle: String,
    description: String,
    modifier: Modifier = Modifier
) {
    // Title
    Text(
        text = title,
        style = MaterialTheme.typography.headlineLarge.copy(
            fontWeight = FontWeight.Light,
            letterSpacing = 1.sp
        ),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )

    Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
        letterSpacing = 2.sp
    )

    // Description
    Text(
        text = description,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
        modifier = Modifier.padding(vertical = 12.dp)
    )

    Spacer(modifier = Modifier.height(16.dp))
}
