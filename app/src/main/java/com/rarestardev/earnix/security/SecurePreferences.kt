package com.rarestardev.earnix.security

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
class SecurePreferences (context: Context) {

    companion object {
        private const val SECURE_PREF_NAME = "User Data"
        private const val SECURE_PREF_KEY_EMAIL = "User Email"
    }

    private var sharedPreferences: SharedPreferences =
        context.getSharedPreferences(SECURE_PREF_NAME, Context.MODE_PRIVATE)

    fun saveEmail(email: String) {
        sharedPreferences.edit { putString(SECURE_PREF_KEY_EMAIL, email) }
    }

    fun getEmail(): String? {
        return sharedPreferences.getString(SECURE_PREF_KEY_EMAIL, null)
    }

    fun clearAll() {
        sharedPreferences.edit { clear() }
    }
}