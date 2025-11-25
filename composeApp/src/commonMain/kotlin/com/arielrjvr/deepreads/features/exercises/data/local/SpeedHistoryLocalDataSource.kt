package com.arielrjvr.deepreads.features.exercises.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.arielrjvr.deepreads.shared.domain.model.SpeedTestResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class SpeedHistoryLocalDataSource(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private val SPEED_HISTORY_KEY = stringPreferencesKey("speed_history")
        private val BEST_WPM_KEY = stringPreferencesKey("best_wpm")
    }

    suspend fun saveSpeedTest(result: SpeedTestResult) {
        dataStore.edit { preferences ->
            // Get existing history
            val existingJson = preferences[SPEED_HISTORY_KEY] ?: "[]"
            val existingHistory = try {
                Json.decodeFromString<List<SpeedTestResult>>(existingJson)
            } catch (e: Exception) {
                emptyList()
            }

            // Add new result and keep last 50 entries
            val updatedHistory = (existingHistory + result).takeLast(50)
            preferences[SPEED_HISTORY_KEY] = Json.encodeToString(updatedHistory)

            // Update best WPM if needed
            val currentBest = preferences[BEST_WPM_KEY]?.toIntOrNull() ?: 0
            if (result.wpm > currentBest) {
                preferences[BEST_WPM_KEY] = result.wpm.toString()
            }
        }
    }

    fun getSpeedHistory(): Flow<List<SpeedTestResult>> {
        return dataStore.data.map { preferences ->
            val json = preferences[SPEED_HISTORY_KEY] ?: "[]"
            try {
                Json.decodeFromString<List<SpeedTestResult>>(json)
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    fun getBestWPM(): Flow<Int> {
        return dataStore.data.map { preferences ->
            preferences[BEST_WPM_KEY]?.toIntOrNull() ?: 0
        }
    }

    fun getLatestWPM(): Flow<Int?> {
        return dataStore.data.map { preferences ->
            val json = preferences[SPEED_HISTORY_KEY] ?: "[]"
            try {
                val history = Json.decodeFromString<List<SpeedTestResult>>(json)
                history.lastOrNull()?.wpm
            } catch (e: Exception) {
                null
            }
        }
    }
}
