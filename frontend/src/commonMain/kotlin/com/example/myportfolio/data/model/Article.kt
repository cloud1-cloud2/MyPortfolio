package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val id: Int,
    val title: String,
    val slug: String,
    val summary: String,
    val publishedAt: String
)