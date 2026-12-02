
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.AdminLoginResponse
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.remote.SessionTokenStorage

class AuthRepository(
    private val apiClient: ApiClient,
    private val tokenStorage: SessionTokenStorage
) {

    suspend fun login(
        username: String,
        password: String
    ): ApiResult<AdminLoginResponse> {
        return when (
            val result = apiClient.login(
                username = username,
                password = password
            )
        ) {
            is ApiResult.Success -> {
                tokenStorage.saveToken(result.data.token)
                result
            }

            is ApiResult.Failure -> {
                result
            }
        }
    }

    fun logout() {
        tokenStorage.clearToken()
    }

    fun isLoggedIn(): Boolean {
        return !tokenStorage.getToken().isNullOrBlank()
    }
}
