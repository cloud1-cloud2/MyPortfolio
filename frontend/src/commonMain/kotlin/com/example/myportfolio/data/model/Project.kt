
package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Project(
    val id: Int,
    val title: String,
    val description: String,
    val url: String?,
    val status: String = "DRAFT",
    val slug: String = ""
)
