
package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminArticle(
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
