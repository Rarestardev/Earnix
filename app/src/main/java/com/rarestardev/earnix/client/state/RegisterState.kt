package com.rarestardev.earnix.client.state

import com.rarestardev.earnix.model.User

sealed class RegisterState {
    object Idle : RegisterState()
    object Loading : RegisterState()
    data class Success(val user: User) : RegisterState()
    data class Error(val message: String) : RegisterState()
}