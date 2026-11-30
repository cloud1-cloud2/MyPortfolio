
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.remote.ApiClient

class ArticleRepository(
    private val apiClient: ApiClient
) {
    suspend fun getArticles(): List<Article> {
        return apiClient.getArticles()
    }
}
