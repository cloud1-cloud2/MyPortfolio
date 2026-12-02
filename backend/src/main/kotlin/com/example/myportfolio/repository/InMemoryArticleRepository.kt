
package com.example.myportfolio.repository

import com.example.myportfolio.model.ArticleCreateRequest
import com.example.myportfolio.model.ArticleDetail
import com.example.myportfolio.model.ArticleSummary
import com.example.myportfolio.model.ArticleUpdateRequest
import java.time.LocalDate
import java.time.LocalDateTime

class InMemoryArticleRepository : ArticleRepository {

    private val articles = mutableListOf(
        ArticleDetail(
            id = 1,
            title = "Welcome to MyPortfolio",
            slug = "welcome",
            summary = "The first sample article.",
            content = "Welcome to MyPortfolio!",
            status = "PUBLISHED",
            publishedAt = "2026-11-28",
            createdAt = "2026-11-28T10:00:00",
            updatedAt = "2026-11-28T10:00:00"
        )
    )

    private var nextId = 2L

    private fun ArticleDetail.toSummary() = ArticleSummary(
        id = id,
        title = title,
        slug = slug,
        summary = summary,
        status = status,
        publishedAt = publishedAt
    )

    override suspend fun getPublishedArticles(): List<ArticleSummary> {
        return articles
            .filter { it.status == "PUBLISHED" }
            .map { it.toSummary() }
    }

    override suspend fun getPublishedArticle(slug: String): ArticleDetail? {
        return articles.firstOrNull {
            it.slug == slug && it.status == "PUBLISHED"
        }
    }

    override suspend fun getAllArticles(): List<ArticleSummary> {
        return articles.map { it.toSummary() }
    }

    override suspend fun getArticle(id: Long): ArticleDetail? {
        return articles.firstOrNull { it.id == id }
    }

    override suspend fun createArticle(
        article: ArticleCreateRequest
    ): ArticleDetail {
        val now = LocalDateTime.now().toString()

        val newArticle = ArticleDetail(
            id = nextId++,
            title = article.title,
            slug = article.slug,
            summary = article.summary,
            content = article.content,
            status = "DRAFT",
            publishedAt = null,
            createdAt = now,
            updatedAt = now
        )

        articles.add(newArticle)

        return newArticle
    }

    override suspend fun updateArticle(
        id: Long,
        article: ArticleUpdateRequest
    ): ArticleDetail? {
        val index = articles.indexOfFirst { it.id == id }

        if (index == -1) {
            return null
        }

        val oldArticle = articles[index]

        val updatedArticle = oldArticle.copy(
            title = article.title,
            slug = article.slug,
            summary = article.summary,
            content = article.content,
            updatedAt = LocalDateTime.now().toString()
        )

        articles[index] = updatedArticle

        return updatedArticle
    }

    override suspend fun deleteArticle(id: Long): Boolean {
        return articles.removeIf { it.id == id }
    }

    override suspend fun publishArticle(id: Long): ArticleDetail? {
        val index = articles.indexOfFirst { it.id == id }

        if (index == -1) {
            return null
        }

        val updatedArticle = articles[index].copy(
            status = "PUBLISHED",
            publishedAt = LocalDate.now().toString(),
            updatedAt = LocalDateTime.now().toString()
        )

        articles[index] = updatedArticle

        return updatedArticle
    }

    override suspend fun unpublishArticle(id: Long): ArticleDetail? {
        val index = articles.indexOfFirst { it.id == id }

        if (index == -1) {
            return null
        }

        val updatedArticle = articles[index].copy(
            status = "DRAFT",
            publishedAt = null,
            updatedAt = LocalDateTime.now().toString()
        )

        articles[index] = updatedArticle

        return updatedArticle
    }
}
