package com.example.myportfolio.data.remote

sealed interface ApiResult<out T> {

    data class Success<T>(
        val data: T
    ) : ApiResult<T>

    data class Failure(
        val error: ApiError
    ) : ApiResult<Nothing>
}

sealed interface ApiError {

    data class Http(
        val statusCode: Int
    ) : ApiError

    data object Timeout : ApiError

    data object Serialization : ApiError

    data object Unknown : ApiError

    data object Network : ApiError
}