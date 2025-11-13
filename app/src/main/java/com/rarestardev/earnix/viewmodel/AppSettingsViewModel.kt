package com.rarestardev.earnix.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rarestardev.earnix.usecase.GetAppLanguageUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */


class AppSettingsViewModel (
    private val getAppLanguageUseCase: GetAppLanguageUseCase
) : ViewModel() {

    private val _language = MutableStateFlow("en")
    val language: StateFlow<String> = _language.asStateFlow()

    init {
        viewModelScope.launch {
            getAppLanguageUseCase().collect { lang ->
                _language.value = lang
            }
        }
    }
}
