
package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ArticleUpdateRequest(
    val title: String,
    val slug: String,
    val summary: String,
    val content: String
)