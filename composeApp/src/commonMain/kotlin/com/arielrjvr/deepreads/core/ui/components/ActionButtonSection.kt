package com.arielrjvr.deepreads.core.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Reusable circular action button with label
 * Used for Start buttons in config screens and Home buttons in results screens
 */
@Composable
fun ActionButtonSection(
    label: String,
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        FilledIconButton(
            onClick = onClick,
            modifier = Modifier.size(64.dp),
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

/**
 * Convenience composable for Start button
 */
@Composable
fun StartButtonSection(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ActionButtonSection(
        label = label,
        icon = Icons.Default.PlayArrow,
        contentDescription = label,
        onClick = onClick,
        modifier = modifier
    )
}

/**
 * Convenience composable for Home button
 */
@Composable
fun HomeButtonSection(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ActionButtonSection(
        label = label,
        icon = Icons.Default.Home,
        contentDescription = label,
        onClick = onClick,
        modifier = modifier
    )
}
