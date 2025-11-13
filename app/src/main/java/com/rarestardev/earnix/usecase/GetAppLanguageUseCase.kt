package com.rarestardev.earnix.usecase

import com.rarestardev.earnix.storage.LanguagePreferences
import kotlinx.coroutines.flow.Flow

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
class GetAppLanguageUseCase(private val languagePreferences: LanguagePreferences) {
    operator fun invoke(): Flow<String> = languagePreferences.languageFlow
}