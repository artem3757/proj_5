package com.example.studytracker.data


import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.example.studytracker.model.AppUiState
import com.example.studytracker.model.studyActions

private val Context.dataStore by preferencesDataStore(
    name = "study_settings"
)

class StudyRepository(
    private val context: Context
) {

    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val DAILY_GOAL = intPreferencesKey("daily_goal")
        val PROGRESS = floatPreferencesKey("progress")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
    }

    val data: Flow<AppUiState> =
        context.dataStore.data.map { preferences ->

            AppUiState(
                userName = preferences[Keys.USER_NAME] ?: "Студент",
                dailyGoal = preferences[Keys.DAILY_GOAL] ?: 6,
                progress = preferences[Keys.PROGRESS] ?: 0f,
                isDarkTheme = preferences[Keys.DARK_THEME] ?: true,
                notes = studyActions.associate { action ->
                    action.id to (
                            preferences[stringPreferencesKey("note_${action.id}")] ?: ""
                            )
                },
                        descriptions = studyActions.associate { action ->
                    action.id to (
                            preferences[stringPreferencesKey("description_${action.id}")]
                                ?: action.description
                            )
                }
            )
        }

    suspend fun addHours(hours: Float) {
        context.dataStore.edit { preferences ->

            val current = preferences[Keys.PROGRESS] ?: 0f

            preferences[Keys.PROGRESS] = current + hours
        }
    }

    suspend fun resetProgress() {
        context.dataStore.edit { preferences ->
            preferences[Keys.PROGRESS] = 0f
        }
    }

    suspend fun saveSettings(
        name: String,
        goal: Int,
        darkTheme: Boolean
    ) {
        context.dataStore.edit { preferences ->

            preferences[Keys.USER_NAME] = name
            preferences[Keys.DAILY_GOAL] = goal
            preferences[Keys.DARK_THEME] = darkTheme
        }
    }

    suspend fun saveNote(actionId: Int, note: String) {
        context.dataStore.edit { preferences ->
            preferences[stringPreferencesKey("note_$actionId")] = note
        }
    }

    suspend fun saveDescription(actionId: Int, description: String) {
        context.dataStore.edit { preferences ->
            preferences[stringPreferencesKey("description_$actionId")] = description
        }
    }
}