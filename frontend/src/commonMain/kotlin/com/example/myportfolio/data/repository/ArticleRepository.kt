
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.ArticleDetail
import com.example.myportfolio.data.model.AdminArticle
import com.example.myportfolio.data.model.AdminArticleSummary
import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.model.ArticleCreateRequest
import com.example.myportfolio.data.model.ArticleUpdateRequest
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.ApiResult
import io.ktor.client.call.body

class ArticleRepository(
    private val apiClient: ApiClient
) {
    suspend fun getArticles(): ApiResult<List<Article>> =
        apiClient.getArticles()

    suspend fun getArticle(
        slug: String
    ): ApiResult<ArticleDetail> =
        apiClient.getArticle(slug)

    suspend fun getAdminArticles(): ApiResult<List<AdminArticleSummary>> =
        apiClient.getAuthenticated(
            path = "/api/admin/articles",
            decode = { body<List<AdminArticleSummary>>() }
        )

    suspend fun getAdminArticle(id: Long): ApiResult<AdminArticle> =
        apiClient.getAuthenticated(
            path = "/api/admin/articles/$id",
            decode = { body<AdminArticle>() }
        )

    suspend fun createAdminArticle(
        request: ArticleCreateRequest
    ): ApiResult<AdminArticle> =
        apiClient.createAdminArticle(request)

    suspend fun updateAdminArticle(
        id: Long,
        request: ArticleUpdateRequest
    ): ApiResult<AdminArticle> =
        apiClient.updateAdminArticle(id, request)

    suspend fun deleteAdminArticle(
        id: Long
    ): ApiResult<Unit> =
        apiClient.deleteAdminArticle(id)

    suspend fun publishAdminArticle(
        id: Long
    ): ApiResult<Unit> =
        apiClient.publishAdminArticle(id)

    suspend fun unpublishAdminArticle(
        id: Long
    ): ApiResult<Unit> =
        apiClient.unpublishAdminArticle(id)
}
