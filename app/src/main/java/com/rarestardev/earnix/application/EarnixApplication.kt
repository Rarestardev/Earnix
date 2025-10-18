package com.rarestardev.earnix.application

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.util.Log
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.rarestardev.earnix.data.local.LanguagePreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.util.Locale

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
@Suppress("DEPRECATION")
class EarnixApplication : Application() {

    override fun attachBaseContext(newBase: Context) {
//        val dataStore = PreferenceDataStoreFactory.create {
//            newBase.applicationContext.dataStoreFile("settings_language")
//        }
//
//        val languagePreferences = LanguagePreferences(dataStore)
//
//        val lang = runBlocking {
//            languagePreferences.languageFlow.first()
//        }
//
//        val context = newBase.updateLocale(lang)
        super.attachBaseContext(newBase)
    }

    fun Context.updateLocale(language: String): Context {
        val locale = Locale(language)
        Locale.setDefault(locale)
        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        Log.d("Earnix Language", "Language  : $language")
        return createConfigurationContext(config)
    }

}