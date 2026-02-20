package com.example.oauthdemo.core.auth

sealed class AuthState {

    object Authenticated : AuthState()

    object Unauthenticated : AuthState()
}