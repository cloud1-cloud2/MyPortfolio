
package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminArticleSummary(
    val id: Long,
    val title: String,
    val slug: String,
    val summary: String,
    val status: String,
    val publishedAt: String?
)
