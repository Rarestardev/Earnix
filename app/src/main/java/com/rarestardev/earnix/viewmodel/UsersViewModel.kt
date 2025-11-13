package com.rarestardev.earnix.viewmodel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rarestardev.earnix.client.state.LoginState
import com.rarestardev.earnix.client.state.RegisterState
import com.rarestardev.earnix.model.User
import com.rarestardev.earnix.model.UserDto
import com.rarestardev.earnix.repositories.UserRepository
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.utilities.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix  | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */
class UsersViewModel() : ViewModel() {

    val repo = UserRepository()

    var emailState by mutableStateOf("")
    fun onEmailChange(value: String) {
        emailState = value
    }

    var passwordState by mutableStateOf("")
    fun onPasswordChange(value: String) {
        passwordState = value
    }

    var inviteCodeState by mutableStateOf("")
    fun onInvitedCodeChange(value: String) {
        inviteCodeState = value
    }

    var registerState by mutableStateOf<RegisterState>(RegisterState.Idle)
        private set

    fun registerUsers(user: UserDto) {
        viewModelScope.launch {
            registerState = RegisterState.Loading
            val result = repo.registerUser(user)
            registerState = result
        }
    }


    var loginResult by mutableStateOf(LoginState.NONE)
        private set

    fun loginUsers(email: String, password: String) {
        viewModelScope.launch {
            loginResult = LoginState.LOADING
            val exists = repo.loginUser()
            exists?.let { users ->
                users.forEach { user ->
                    if (user.email == email && user.password == password) {
                        Log.d(Constants.EARNIX_LOG, "Success signing this user : ${user.email}")
                        loginResult = LoginState.SUCCESS
                    } else {
                        loginResult = LoginState.FAILED
                    }
                }
            }
        }
    }

    private val _usersData = MutableStateFlow<User?>(null)
    val usersData: StateFlow<User?> = _usersData
    fun userData(context: Context) {
        viewModelScope.launch {
            val securePreferences = SecurePreferences(context)
            val exists = repo.userData()
            exists?.let { users ->
                securePreferences.getEmail()?.let { email ->
                    exists.forEach { userList ->
                        if (userList.email == email){
                            _usersData.value = userList
                        }
                    }
                }
            }
        }
    }

    var enableMiner by mutableStateOf(false)
    fun updateActiveMiner(value : Boolean){
        enableMiner = value
    }
}