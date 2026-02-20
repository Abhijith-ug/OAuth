package com.example.oauthdemo.core.network

import com.example.oauthdemo.core.auth.model.RefreshRequest
import com.example.oauthdemo.core.auth.model.RefreshResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/refresh")
    suspend fun refreshToken(
        @Body request: RefreshRequest
    ): RefreshResponse
}