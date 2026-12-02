
package com.example.myportfolio.repository

import com.example.myportfolio.database.table.ArticlesTable
import com.example.myportfolio.model.ArticleCreateRequest
import com.example.myportfolio.model.ArticleDetail
import com.example.myportfolio.model.ArticleSummary
import com.example.myportfolio.model.ArticleUpdateRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.jdbc.update
import java.time.LocalDate
import java.time.LocalDateTime

class PostgresArticleRepository(
    private val database: Database
) : ArticleRepository {

    // 将数据库记录转换为文章摘要
    private fun ResultRow.toArticleSummary() = ArticleSummary(
        id = this[ArticlesTable.id],
        title = this[ArticlesTable.title],
        slug = this[ArticlesTable.slug],
        summary = this[ArticlesTable.summary],
        status = this[ArticlesTable.status],
        publishedAt = this[ArticlesTable.publishedAt]?.toString()
    )

    // 将数据库记录转换为文章详情
    private fun ResultRow.toArticleDetail() = ArticleDetail(
        id = this[ArticlesTable.id],
        title = this[ArticlesTable.title],
        slug = this[ArticlesTable.slug],
        summary = this[ArticlesTable.summary],
        content = this[ArticlesTable.content],
        status = this[ArticlesTable.status],
        publishedAt = this[ArticlesTable.publishedAt]?.toString(),
        createdAt = this[ArticlesTable.createdAt].toString(),
        updatedAt = this[ArticlesTable.updatedAt].toString()
    )

    // 获取已发布文章列表
    override suspend fun getPublishedArticles(): List<ArticleSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable
                    .selectAll()
                    .where { ArticlesTable.status eq "PUBLISHED" }
                    .map { it.toArticleSummary() }
            }
        }
    }

    // 根据 slug 获取已发布文章详情
    override suspend fun getPublishedArticle(slug: String): ArticleDetail? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable
                    .selectAll()
                    .where {
                        (ArticlesTable.slug eq slug) and
                            (ArticlesTable.status eq "PUBLISHED")
                    }
                    .singleOrNull()
                    ?.toArticleDetail()
            }
        }
    }

    // 获取全部文章，包括草稿
    override suspend fun getAllArticles(): List<ArticleSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable
                    .selectAll()
                    .map { it.toArticleSummary() }
            }
        }
    }

    // 根据 ID 获取文章详情
    override suspend fun getArticle(id: Long): ArticleDetail? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable
                    .selectAll()
                    .where { ArticlesTable.id eq id }
                    .singleOrNull()
                    ?.toArticleDetail()
            }
        }
    }

    // 创建文章，默认状态为草稿
    override suspend fun createArticle(
        article: ArticleCreateRequest
    ): ArticleDetail {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable.insert {
                    it[title] = article.title
                    it[slug] = article.slug
                    it[summary] = article.summary
                    it[content] = article.content
                    it[status] = "DRAFT"
                    it[publishedAt] = null
                }

                ArticlesTable
                    .selectAll()
                    .where { ArticlesTable.slug eq article.slug }
                    .single()
                    .toArticleDetail()
            }
        }
    }

    // 更新文章内容，不修改文章状态
    override suspend fun updateArticle(
        id: Long,
        article: ArticleUpdateRequest
    ): ArticleDetail? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ArticlesTable.update(
                    { ArticlesTable.id eq id }
                ) {
                    it[title] = article.title
                    it[slug] = article.slug
                    it[summary] = article.summary
                    it[content] = article.content
                    it[updatedAt] = LocalDateTime.now()
                }

                if (updatedRows == 0) {
                    null
                } else {
                    ArticlesTable
                        .selectAll()
                        .where { ArticlesTable.id eq id }
                        .singleOrNull()
                        ?.toArticleDetail()
                }
            }
        }
    }

    // 删除文章
    override suspend fun deleteArticle(id: Long): Boolean {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ArticlesTable.deleteWhere {
                    ArticlesTable.id eq id
                } > 0
            }
        }
    }

    // 发布文章
    override suspend fun publishArticle(id: Long): ArticleDetail? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ArticlesTable.update(
                    { ArticlesTable.id eq id }
                ) {
                    it[status] = "PUBLISHED"
                    it[publishedAt] = LocalDate.now()
                    it[updatedAt] = LocalDateTime.now()
                }

                if (updatedRows == 0) {
                    null
                } else {
                    ArticlesTable
                        .selectAll()
                        .where { ArticlesTable.id eq id }
                        .singleOrNull()
                        ?.toArticleDetail()
                }
            }
        }
    }

    // 撤回文章，恢复为草稿
    override suspend fun unpublishArticle(id: Long): ArticleDetail? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ArticlesTable.update(
                    { ArticlesTable.id eq id }
                ) {
                    it[status] = "DRAFT"
                    it[publishedAt] = null
                    it[updatedAt] = LocalDateTime.now()
                }

                if (updatedRows == 0) {
                    null
                } else {
                    ArticlesTable
                        .selectAll()
                        .where { ArticlesTable.id eq id }
                        .singleOrNull()
                        ?.toArticleDetail()
                }
            }
        }
    }
}
