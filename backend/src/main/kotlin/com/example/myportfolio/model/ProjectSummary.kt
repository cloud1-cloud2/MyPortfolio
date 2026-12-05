
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class ProjectSummary(
    val id: Long,
    val title: String,
    val slug: String,
    val description: String,
    val url: String?,
    val status: String = "DRAFT"
)
