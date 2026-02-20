package com.example.oauthdemo.core.network

import com.example.oauthdemo.core.TokenStorage
import com.example.oauthdemo.core.auth.TokenRefresher
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

class AuthAuthenticator @Inject constructor(
    private val tokenStorage: TokenStorage,
    private val tokenRefresher: TokenRefresher
): Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        // Prevent infinite retry loop
        if (responseCount(response) >= 2) {
            return null
        }


        val authHeader =
            response.request.header("Authorization")

        val failedToken =
            authHeader?.removePrefix("Bearer ")

        val newToken = runBlocking {
            tokenRefresher.refreshTokenIfNeeded(
                failedToken
            )
        } ?: return null

        return response.request
            .newBuilder()
            .header(
                "Authorization",
                "Bearer $newToken"
            )
            .build()
    }



    private fun responseCount(
        response: Response
    ): Int {

        var result = 1
        var prior = response.priorResponse

        while (prior != null) {
            result++
            prior = prior.priorResponse
        }

        return result
    }

}