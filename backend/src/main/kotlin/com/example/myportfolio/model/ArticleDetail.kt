
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class ArticleDetail(
    val id: Long,
    val title: String,
    val slug: String,
    val summary: String,
    val content: String,
    val status: String,
    val publishedAt: String?,
    val createdAt: String,
    val updatedAt: String
)
