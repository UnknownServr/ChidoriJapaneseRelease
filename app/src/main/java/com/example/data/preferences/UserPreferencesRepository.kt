package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "chidori_prefs")

data class UserPreferences(
    val isDarkTheme: Boolean = false,
    val notificationsEnabled: Boolean = false,
    val reminderHour: Int = 8,
    val reminderMinute: Int = 0,
    val placementDraftAnswers: Map<Int, Int> = emptyMap(),
    val placementDraftIndex: Int = 0
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val PLACEMENT_DRAFT_ANSWERS = stringPreferencesKey("placement_draft_answers")
        val PLACEMENT_DRAFT_INDEX = intPreferencesKey("placement_draft_index")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val draftStr = prefs[Keys.PLACEMENT_DRAFT_ANSWERS].orEmpty()
        val parsedDraft = if (draftStr.isBlank()) {
            emptyMap()
        } else {
            draftStr.split(";").mapNotNull { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val qIdx = parts[0].toIntOrNull()
                    val aIdx = parts[1].toIntOrNull()
                    if (qIdx != null && aIdx != null) qIdx to aIdx else null
                } else null
            }.toMap()
        }

        UserPreferences(
            isDarkTheme = prefs[Keys.IS_DARK_THEME] ?: false,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 8,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 0,
            placementDraftAnswers = parsedDraft,
            placementDraftIndex = prefs[Keys.PLACEMENT_DRAFT_INDEX] ?: 0
        )
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.IS_DARK_THEME] = enabled }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIFICATIONS_ENABLED] = enabled }
    }

    suspend fun setReminderHour(hour: Int) {
        context.dataStore.edit { it[Keys.REMINDER_HOUR] = hour.coerceIn(0, 23) }
    }

    suspend fun setReminderTime(hour: Int, minute: Int) {
        context.dataStore.edit {
            it[Keys.REMINDER_HOUR] = hour.coerceIn(0, 23)
            it[Keys.REMINDER_MINUTE] = minute.coerceIn(0, 59)
        }
    }

    suspend fun savePlacementDraft(index: Int, answers: Map<Int, Int>) {
        val serialized = answers.entries.joinToString(";") { "${it.key}:${it.value}" }
        context.dataStore.edit {
            it[Keys.PLACEMENT_DRAFT_INDEX] = index
            it[Keys.PLACEMENT_DRAFT_ANSWERS] = serialized
        }
    }

    suspend fun clearPlacementDraft() {
        context.dataStore.edit {
            it.remove(Keys.PLACEMENT_DRAFT_INDEX)
            it.remove(Keys.PLACEMENT_DRAFT_ANSWERS)
        }
    }
}
