package com.example.oauthdemo.core

import android.content.SharedPreferences
import javax.inject.Inject
import androidx.core.content.edit

class TokenStorage @Inject constructor(
    private val prefs: SharedPreferences
) {
    fun saveAccessToken(token: String) {
        prefs.edit { putString("access_token", token) }
    }

    fun saveRefreshToken(token: String) {
        prefs.edit { putString("refresh_token", token) }
    }

    fun getAccessToken(): String? {
        return prefs.getString("access_token", null)
    }

    fun getRefreshToken(): String? {
        return prefs.getString("refresh_token", null)
    }

    fun clearTokens() {
        prefs.edit { clear() }
    }
}