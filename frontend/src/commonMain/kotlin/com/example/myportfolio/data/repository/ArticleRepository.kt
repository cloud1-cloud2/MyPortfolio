
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.remote.ApiClient

class ArticleRepository(
    baseUrl: String
) {
    private val apiClient = ApiClient(baseUrl)

    suspend fun getArticles(): List<Article> {
        return apiClient.getArticles()
    }

    fun close() {
        apiClient.close()
    }
}
