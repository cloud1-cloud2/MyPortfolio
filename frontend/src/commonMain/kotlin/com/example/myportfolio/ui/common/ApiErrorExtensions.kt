
package com.example.myportfolio.ui.common

import com.example.myportfolio.data.remote.ApiError

fun ApiError.toMessage(): String {
    return when (this) {
        is ApiError.Http -> "HTTP error: $statusCode"
        ApiError.Timeout -> "Request timed out"
        ApiError.Serialization -> "Invalid server response"
        ApiError.Network -> "Network connection failed"
        ApiError.Unknown -> "Unknown error"
    }
}
