
package com.example.myportfolio.data

import com.example.myportfolio.config.ApiConfig
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.AuthEventManager
import com.example.myportfolio.data.remote.SessionTokenStorage
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.data.repository.AuthRepository
import com.example.myportfolio.data.repository.ProjectRepository

class AppContainer(
    tokenStorage: SessionTokenStorage
) {

    // Shared authentication event manager.
    val authEventManager = AuthEventManager()

    // One shared HTTP client for the entire application.
    private val apiClient = ApiClient(
        baseUrl = ApiConfig.BASE_URL,
        tokenStorage = tokenStorage,
        authEventManager = authEventManager
    )

    // Repositories share the same ApiClient.
    val articleRepository = ArticleRepository(apiClient)

    val projectRepository = ProjectRepository(apiClient)

    val authRepository = AuthRepository(
        apiClient = apiClient,
        tokenStorage = tokenStorage
    )

    fun close() {
        apiClient.close()
    }
}
