
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class ArticleSummary(
    val id: Long,
    val title: String,
    val slug: String,
    val summary: String,
    val status: String,
    val publishedAt: String?
)
