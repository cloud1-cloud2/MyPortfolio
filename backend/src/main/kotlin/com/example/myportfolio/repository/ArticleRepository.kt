
package com.example.myportfolio.repository

import com.example.myportfolio.model.ArticleSummary

interface ArticleRepository {

    suspend fun getArticles(): List<ArticleSummary>
}
