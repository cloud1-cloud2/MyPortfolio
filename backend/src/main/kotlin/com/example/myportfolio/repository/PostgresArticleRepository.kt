
package com.example.myportfolio.repository

import com.example.myportfolio.database.table.ArticlesTable
import com.example.myportfolio.model.ArticleSummary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class PostgresArticleRepository(
    private val database: Database
) : ArticleRepository {

    override suspend fun getArticles(): List<ArticleSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable
                    .selectAll()
                    .map { row ->
                        ArticleSummary(
                            id = row[ArticlesTable.id],
                            title = row[ArticlesTable.title],
                            slug = row[ArticlesTable.slug],
                            summary = row[ArticlesTable.summary],
                            publishedAt = row[ArticlesTable.publishedAt].toString()
                        )
                    }
            }
        }
    }
}
