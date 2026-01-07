package com.example.letsdoit_tugasbesar.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.letsdoit_tugasbesar.util.Constants
import com.example.letsdoit_tugasbesar.util.PreferencesHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val preferencesHelper: PreferencesHelper) : ViewModel() {
    
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()
    
    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            
            // Dummy login validation
            if (username == Constants.DUMMY_USERNAME && password == Constants.DUMMY_PASSWORD) {
                preferencesHelper.saveLoginStatus(true)
                preferencesHelper.saveUsername(username)
                preferencesHelper.saveUserName(Constants.DUMMY_NAME)
                _loginState.value = LoginState.Success
            } else {
                _loginState.value = LoginState.Error("Username atau password salah!")
            }
        }
    }
    
    fun checkLoginStatus() {
        if (preferencesHelper.isLoggedIn()) {
            _loginState.value = LoginState.Success
        }
    }
    
    fun logout() {
        preferencesHelper.clearAll()
        _loginState.value = LoginState.Idle
    }
}

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}

