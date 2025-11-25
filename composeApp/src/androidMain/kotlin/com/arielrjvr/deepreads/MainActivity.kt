package com.arielrjvr.deepreads

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.arielrjvr.deepreads.core.data.preferences.initDataStore
import com.arielrjvr.deepreads.core.di.coreModule
import com.arielrjvr.deepreads.features.exercises.di.exercisesModule
import com.arielrjvr.deepreads.features.onboarding.di.onboardingModule
import com.arielrjvr.deepreads.features.stats.di.statsModule
import com.arielrjvr.deepreads.shared.di.sharedModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class DeepReadsApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialize Koin
        startKoin {
            androidContext(this@DeepReadsApplication)
            modules(coreModule, sharedModule, onboardingModule, exercisesModule, statsModule)
        }

        // Initialize DataStore
        initDataStore(applicationContext)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}