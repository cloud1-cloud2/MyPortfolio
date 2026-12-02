
package com.example.myportfolio.service

import com.example.myportfolio.model.ArticleCreateRequest
import com.example.myportfolio.model.ArticleDetail
import com.example.myportfolio.model.ArticleSummary
import com.example.myportfolio.model.ArticleUpdateRequest
import com.example.myportfolio.repository.ArticleRepository

class ArticleService(
    private val articleRepository: ArticleRepository
) {

    // Public queries

    suspend fun getPublishedArticles(): List<ArticleSummary> {
        return articleRepository.getPublishedArticles()
    }

    suspend fun getPublishedArticle(slug: String): ArticleDetail? {
        return articleRepository.getPublishedArticle(slug)
    }

    // Admin queries

    suspend fun getAllArticles(): List<ArticleSummary> {
        return articleRepository.getAllArticles()
    }

    suspend fun getArticle(id: Long): ArticleDetail? {
        return articleRepository.getArticle(id)
    }

    // Article mutations

    suspend fun createArticle(
        request: ArticleCreateRequest
    ): ArticleDetail {
        return articleRepository.createArticle(request)
    }

    suspend fun updateArticle(
        id: Long,
        request: ArticleUpdateRequest
    ): ArticleDetail? {
        return articleRepository.updateArticle(id, request)
    }

    suspend fun deleteArticle(id: Long): Boolean {
        return articleRepository.deleteArticle(id)
    }

    suspend fun publishArticle(id: Long): ArticleDetail? {
        return articleRepository.publishArticle(id)
    }

    suspend fun unpublishArticle(id: Long): ArticleDetail? {
        return articleRepository.unpublishArticle(id)
    }
}
