
package com.example.myportfolio.repository

import com.example.myportfolio.model.ArticleCreateRequest
import com.example.myportfolio.model.ArticleDetail
import com.example.myportfolio.model.ArticleSummary
import com.example.myportfolio.model.ArticleUpdateRequest

interface ArticleRepository {

    // Public article queries

    suspend fun getPublishedArticles(): List<ArticleSummary>

    suspend fun getPublishedArticle(
        slug: String
    ): ArticleDetail?

    // Admin article queries

    suspend fun getAllArticles(): List<ArticleSummary>

    suspend fun getArticle(
        id: Long
    ): ArticleDetail?

    // Article mutations

    suspend fun createArticle(
        article: ArticleCreateRequest
    ): ArticleDetail

    suspend fun updateArticle(
        id: Long,
        article: ArticleUpdateRequest
    ): ArticleDetail?

    suspend fun deleteArticle(
        id: Long
    ): Boolean

    suspend fun publishArticle(
        id: Long
    ): ArticleDetail?

    suspend fun unpublishArticle(
        id: Long
    ): ArticleDetail?
}
