package com.rarestardev.earnix.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import androidx.core.content.edit

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
class SecurePreferences (context: Context) {

    companion object {
        private const val SECURE_PREF_NAME = "User Data"
        private const val SECURE_PREF_KEY_USERNAME = "User Token"
        private const val SECURE_PREF_KEY_TOKEN = "User Token"
    }

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        SECURE_PREF_NAME,
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveToken(token: String) {
        sharedPreferences.edit { putString(SECURE_PREF_KEY_TOKEN, token) }
    }

    fun getToken(): String? {
        return sharedPreferences.getString(SECURE_PREF_KEY_TOKEN, null)
    }

    fun clearToken() {
        sharedPreferences.edit { remove(SECURE_PREF_KEY_TOKEN) }
    }

    fun saveUsername(username: String) {
        sharedPreferences.edit { putString(SECURE_PREF_KEY_USERNAME, username) }
    }

    fun getUsername(): String? {
        return sharedPreferences.getString(SECURE_PREF_KEY_USERNAME, null)
    }

    fun clearAll() {
        sharedPreferences.edit { clear() }
    }
}