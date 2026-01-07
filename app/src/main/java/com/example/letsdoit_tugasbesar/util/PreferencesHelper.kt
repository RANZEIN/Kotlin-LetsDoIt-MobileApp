package com.example.letsdoit_tugasbesar.util

import android.content.Context
import android.content.SharedPreferences

class PreferencesHelper(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        Constants.PREFS_NAME,
        Context.MODE_PRIVATE
    )
    
    fun saveLoginStatus(isLoggedIn: Boolean) {
        prefs.edit().putBoolean(Constants.KEY_IS_LOGGED_IN, isLoggedIn).apply()
    }
    
    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false)
    }
    
    fun saveUsername(username: String) {
        prefs.edit().putString(Constants.KEY_USERNAME, username).apply()
    }
    
    fun getUsername(): String? {
        return prefs.getString(Constants.KEY_USERNAME, null)
    }
    
    fun saveUserName(name: String) {
        prefs.edit().putString(Constants.KEY_USER_NAME, name).apply()
    }
    
    fun getUserName(): String? {
        return prefs.getString(Constants.KEY_USER_NAME, null)
    }
    
    fun clearAll() {
        prefs.edit().clear().apply()
    }
}

