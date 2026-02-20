package com.example.oauthdemo.core.network

import com.example.oauthdemo.core.TokenStorage
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenStorage: TokenStorage
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        val originalRequest = chain.request()
        val accessToken = tokenStorage.getAccessToken()


        //  Decide if we attach token
        val newRequest = if (accessToken != null) {

            originalRequest.newBuilder()
                .addHeader(
                    "Authorization",
                    "Bearer $accessToken"
                )
                .build()

        } else {
            originalRequest
        }

//         Continue request pipeline
        return chain.proceed(newRequest)
    }

}