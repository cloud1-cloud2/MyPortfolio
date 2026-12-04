
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class ProjectCreateRequest(
    val title: String,
    val description: String,
    val url: String?
)
