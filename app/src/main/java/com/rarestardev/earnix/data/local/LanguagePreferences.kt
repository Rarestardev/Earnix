package com.rarestardev.earnix.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
class LanguagePreferences(private val dataStore: DataStore<Preferences>) {

    companion object {
        private val LANGUAGE_KEY = stringPreferencesKey("settings_language")
    }

    suspend fun setLanguage(language: String) {
        dataStore.edit { prefs ->
            prefs[LANGUAGE_KEY] = language
        }
    }

    val languageFlow: Flow<String> = dataStore.data
        .map { prefs -> prefs[LANGUAGE_KEY] ?: "en" }
}