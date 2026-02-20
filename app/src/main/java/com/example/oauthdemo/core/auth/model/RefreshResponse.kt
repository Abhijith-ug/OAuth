package com.example.oauthdemo.core.auth.model

data class RefreshResponse(
    val accessToken: String,
    val refreshToken: String
)
