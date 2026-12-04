package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ProjectUpdateRequest(
    val title: String,
    val description: String,
    val url: String?
)