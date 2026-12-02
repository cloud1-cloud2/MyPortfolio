package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminLoginRequest(
    val username: String,
    val password: String
)