package com.example.oauthdemo.core.auth

import com.example.oauthdemo.core.TokenStorage
import com.example.oauthdemo.core.auth.model.RefreshRequest
import com.example.oauthdemo.core.network.AuthApi
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.HttpException
import javax.inject.Inject

class TokenRefresher @Inject constructor(
    private val tokenStorage : TokenStorage,
    private val authApi : AuthApi,
    private val authStateManager: AuthStateManager

) {
    private val refreshMutex = Mutex()
    suspend fun refreshTokenIfNeeded(
        failedToken: String?
    ): String? {

        return refreshMutex.withLock {

            val currentToken =
                tokenStorage.getAccessToken()

            // If token already updated by another thread
            if (currentToken != null &&
                currentToken != failedToken
            ) {
                return currentToken
            }

            val refreshToken =
                tokenStorage.getRefreshToken()

                    ?: return null

            try {

                val response =
                    authApi.refreshToken(
                        RefreshRequest(refreshToken)
                    )

                tokenStorage.saveAccessToken(
                    response.accessToken
                )

                tokenStorage.saveRefreshToken(
                    response.refreshToken
                )

                response.accessToken

            } catch (e: HttpException) {
                when(e.code()){
                    401 -> {
                        tokenStorage.clearTokens()
                        authStateManager.setUnauthenticated()
                    }
                    else -> {

                    }
                }


                null
            }
        }

    }
    }
