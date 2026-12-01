
package com.example.myportfolio.repository

import com.example.myportfolio.model.ArticleSummary

class InMemoryArticleRepository : ArticleRepository {

    override suspend fun getArticles(): List<ArticleSummary> {
        return listOf(
            ArticleSummary(
                id = 1,
                title = "Welcome to MyPortfolio",
                slug = "welcome",
                summary = "The first sample article.",
                publishedAt = "2026-11-28"
            )
        )
    }
}
