
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.ApiResult

class ArticleRepository(
    private val apiClient: ApiClient
) {
    suspend fun getArticles(): ApiResult<List<Article>> {
        return apiClient.getArticles()
    }

}
