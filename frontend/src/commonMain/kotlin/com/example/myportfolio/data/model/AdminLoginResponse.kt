package com.example.myportfolio.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminLoginResponse(
    val token: String,
    val expiresIn: Long
)