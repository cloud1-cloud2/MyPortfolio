
package com.example.myportfolio.data.remote

import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.model.Project
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.JsonConvertException
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException

class ApiClient(
    private val baseUrl: String
) {
    private val client = HttpClient {
        expectSuccess = true

        install(ContentNegotiation) {
            json(
                kotlinx.serialization.json.Json {
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    suspend fun getArticles(): ApiResult<List<Article>> {
        return request {
            client.get("$baseUrl/api/articles").body()
        }
    }

    suspend fun getProjects(): ApiResult<List<Project>> {
        return request {
            client.get("$baseUrl/api/projects").body()
        }
    }

    private suspend fun <T> request(
        block: suspend () -> T
    ): ApiResult<T> {
        return try {
            ApiResult.Success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: ClientRequestException) {
            ApiResult.Failure(
                ApiError.Http(e.response.status.value)
            )
        } catch (e: ServerResponseException) {
            ApiResult.Failure(
                ApiError.Http(e.response.status.value)
            )
        } catch (e: RedirectResponseException) {
            ApiResult.Failure(
                ApiError.Http(e.response.status.value)
            )
        } catch (e: HttpRequestTimeoutException) {
            ApiResult.Failure(ApiError.Timeout)
        } catch (e: SerializationException) {
            ApiResult.Failure(ApiError.Serialization)
        } catch (e: JsonConvertException) {
            ApiResult.Failure(ApiError.Serialization)
        } catch (e: Throwable) {
            val error = when {
                e.message?.contains(
                    "Fail to fetch",
                    ignoreCase = true
                ) == true -> {
                    ApiError.Network
                }

                else -> {
                    ApiError.Unknown
                }
            }

            ApiResult.Failure(error)
        }
    }

    fun close() {
        client.close()
    }
}
