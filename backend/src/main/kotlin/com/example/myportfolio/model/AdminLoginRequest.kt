
package com.example.myportfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class AdminLoginRequest(
    val username: String,
    val password: String
)
