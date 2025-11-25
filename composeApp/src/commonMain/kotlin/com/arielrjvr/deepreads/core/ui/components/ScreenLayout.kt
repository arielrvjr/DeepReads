package com.arielrjvr.deepreads.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Standard screen layout with consistent horizontal padding
 * Use this for all screens to maintain consistent spacing
 */
@Composable
fun ScreenLayout(
    modifier: Modifier = Modifier,
    horizontalPadding: Int = 8,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = horizontalPadding.dp)
    ) {
        content()
    }
}

/**
 * Standard screen layout with centered content column
 * Use this for config screens and similar centered layouts
 */
@Composable
fun CenteredScreenLayout(
    modifier: Modifier = Modifier,
    horizontalPadding: Int = 8,
    topPadding: Int = 64,
    bottomPadding: Int = 140,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPadding.dp)
                .padding(top = topPadding.dp, bottom = bottomPadding.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
            content = content
        )
    }
}
