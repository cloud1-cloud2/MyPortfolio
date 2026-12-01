
package com.example.myportfolio.service

import com.example.myportfolio.model.ArticleSummary
import com.example.myportfolio.repository.ArticleRepository

class ArticleService(
    private val articleRepository: ArticleRepository
) {

    suspend fun getArticles(): List<ArticleSummary> {
        return articleRepository.getArticles()
    }
}
