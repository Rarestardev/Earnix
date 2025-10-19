package com.rarestardev.earnix.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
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
        private const val SECURE_PREF_KEY_USERNAME = "User Name"
        private const val SECURE_PREF_KEY_EMAIL = "User Email"
        private const val SECURE_PREF_KEY_INVITATION = "User Invitation"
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

    fun saveEmail(email: String) {
        sharedPreferences.edit { putString(SECURE_PREF_KEY_EMAIL, email) }
    }

    fun getEmail(): String? {
        return sharedPreferences.getString(SECURE_PREF_KEY_EMAIL, null)
    }

    fun saveInvitation(code: String) {
        sharedPreferences.edit { putString(SECURE_PREF_KEY_INVITATION, code) }
    }

    fun getInvitation() : String? {
        return sharedPreferences.getString(SECURE_PREF_KEY_INVITATION, null)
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