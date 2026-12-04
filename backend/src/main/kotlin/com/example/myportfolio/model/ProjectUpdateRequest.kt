package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class ProjectUpdateRequest(
    val title: String,
    val description: String,
    val url: String?
)