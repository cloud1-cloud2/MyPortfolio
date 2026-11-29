package com.example.myportfolio

import kotlinx.serialization.Serializable

@Serializable
data class ArticleSummary(
    val id: Long,
    val title: String,
    val slug: String,
    val summary: String,
    val publishedAt: String
)

@Serializable
data class ProjectSummary(
    val id: Long,
    val title: String,
    val description: String,
    val url: String?
)
