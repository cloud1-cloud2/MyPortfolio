
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminLoginResponse(
    val token: String,
    val expiresIn: Long
)
