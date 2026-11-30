package com.example.myportfolio.data

import com.example.myportfolio.config.ApiConfig
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.data.repository.ProjectRepository

class AppContainer {

    private val apiClient = ApiClient(ApiConfig.BASE_URL)

    val articleRepository = ArticleRepository(apiClient)

    val projectRepository = ProjectRepository(apiClient)

    fun close() {
        apiClient.close()
    }
}
