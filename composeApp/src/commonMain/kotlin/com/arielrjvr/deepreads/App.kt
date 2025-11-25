package com.arielrjvr.deepreads

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.arielrjvr.deepreads.core.presentation.viewmodel.AppViewModel
import com.arielrjvr.deepreads.navigation.NavGraph
import com.arielrjvr.deepreads.navigation.Screen
import com.arielrjvr.deepreads.ui.theme.DeepReadTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(
    appViewModel: AppViewModel = koinViewModel()
) {
    // Use AppViewModel for onboarding and dark mode state
    val isOnboardingCompleted by appViewModel.isOnboardingCompleted.collectAsStateWithLifecycle()
    val isDarkModeEnabled by appViewModel.isDarkModeEnabled.collectAsStateWithLifecycle()

    DeepReadTheme(darkTheme = isDarkModeEnabled) {

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding()
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (isOnboardingCompleted) {
                null -> {
                    // Loading state
                    CircularProgressIndicator()
                }
                true -> {
                    // Show main app
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        startDestination = Screen.Home
                    )
                }
                false -> {
                    // Show onboarding
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        startDestination = Screen.Welcome,
                        onOnboardingCompleted = {
                            appViewModel.completeOnboarding()
                        }
                    )
                }
            }
        }
    }
}