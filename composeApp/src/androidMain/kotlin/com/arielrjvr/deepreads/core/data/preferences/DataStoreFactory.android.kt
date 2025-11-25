package com.arielrjvr.deepreads.core.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "deepreads_preferences")

private var appContext: Context? = null

fun initDataStore(context: Context) {
    appContext = context.applicationContext
}

actual fun createDataStore(): DataStore<Preferences> {
    return requireNotNull(appContext) {
        "DataStore context not initialized. Call initDataStore() first."
    }.dataStore
}
