package com.example.oauthdemo.core.auth

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthStateManager @Inject constructor(
) {

    private val _authState =
        MutableStateFlow<AuthState>(
            AuthState.Authenticated
        )

    val authState: StateFlow<AuthState> =
        _authState.asStateFlow()

    fun setAuthenticated() {
        _authState.value =
            AuthState.Authenticated
    }

    fun setUnauthenticated() {
        _authState.value =
            AuthState.Unauthenticated
    }
}