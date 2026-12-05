
package com.example.myportfolio.data.remote

import com.example.myportfolio.data.model.ArticleDetail
import com.example.myportfolio.data.model.AdminArticle
import com.example.myportfolio.data.model.AdminLoginRequest
import com.example.myportfolio.data.model.AdminLoginResponse
import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.model.ArticleCreateRequest
import com.example.myportfolio.data.model.ArticleUpdateRequest
import com.example.myportfolio.data.model.Project
import com.example.myportfolio.data.model.ProjectCreateRequest
import com.example.myportfolio.data.model.ProjectUpdateRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.JsonConvertException
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException

class ApiClient(
    private val baseUrl: String,
    private val tokenStorage: SessionTokenStorage,
    private val authEventManager: AuthEventManager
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

    // Public API: no JWT required.
    suspend fun getArticles(): ApiResult<List<Article>> {
        return request {
            client.get("$baseUrl/api/articles").body()
        }
    }

    // Public API: get one published article by slug.
    suspend fun getArticle(
        slug: String
    ): ApiResult<ArticleDetail> {
        return request {
            client.get("$baseUrl/api/articles/$slug").body()
        }
    }

    // Public API: no JWT required.
    suspend fun getProjects(): ApiResult<List<Project>> {
        return request {
            client.get("$baseUrl/api/projects").body()
        }
    }

    // Public API: get one published project by slug.
    suspend fun getProject(
        slug: String
    ): ApiResult<Project> {
        return request {
            client.get("$baseUrl/api/projects/$slug").body()
        }
    }

    // Public login API: no JWT required.
    suspend fun login(
        username: String,
        password: String
    ): ApiResult<AdminLoginResponse> {
        return request {
            client.post("$baseUrl/api/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(
                    AdminLoginRequest(
                        username = username,
                        password = password
                    )
                )
            }.body()
        }
    }

    // Authenticated GET request.
    suspend fun <T> getAuthenticated(
        path: String,
        decode: suspend io.ktor.client.statement.HttpResponse.() -> T
    ): ApiResult<T> {
        return request(requiresAuth = true) { token ->
            client.get("$baseUrl$path") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }.decode()
        }
    }

    // Authenticated POST request: create an article.
    suspend fun createAdminArticle(
        articleRequest: ArticleCreateRequest
    ): ApiResult<AdminArticle> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/articles") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
                contentType(ContentType.Application.Json)
                setBody(articleRequest)
            }.body()
        }
    }

    // Authenticated PUT request: update an article.
    suspend fun updateAdminArticle(
        id: Long,
        articleRequest: ArticleUpdateRequest
    ): ApiResult<AdminArticle> {
        return request(requiresAuth = true) { token ->
            client.put("$baseUrl/api/admin/articles/$id") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
                contentType(ContentType.Application.Json)
                setBody(articleRequest)
            }.body()
        }
    }

    // Authenticated DELETE request: delete an article.
    suspend fun deleteAdminArticle(
        id: Long
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.delete("$baseUrl/api/admin/articles/$id") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Authenticated POST request: publish an article.
    suspend fun publishAdminArticle(
        id: Long
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/articles/$id/publish") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Authenticated POST request: unpublish an article.
    suspend fun unpublishAdminArticle(
        id: Long
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/articles/$id/unpublish") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Authenticated POST request: create a project.
    suspend fun createAdminProject(
        projectRequest: ProjectCreateRequest
    ): ApiResult<Project> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/projects") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
                contentType(ContentType.Application.Json)
                setBody(projectRequest)
            }.body()
        }
    }

    // Authenticated PUT request: update a project.
    suspend fun updateAdminProject(
        id: Int,
        projectRequest: ProjectUpdateRequest
    ): ApiResult<Project> {
        return request(requiresAuth = true) { token ->
            client.put("$baseUrl/api/admin/projects/$id") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
                contentType(ContentType.Application.Json)
                setBody(projectRequest)
            }.body()
        }
    }

    // Authenticated DELETE request: delete a project.
    suspend fun deleteAdminProject(
        id: Int
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.delete("$baseUrl/api/admin/projects/$id") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Authenticated POST request: publish a project.
    suspend fun publishAdminProject(
        id: Int
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/projects/$id/publish") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Authenticated POST request: unpublish a project.
    suspend fun unpublishAdminProject(
        id: Int
    ): ApiResult<Unit> {
        return request(requiresAuth = true) { token ->
            client.post("$baseUrl/api/admin/projects/$id/unpublish") {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }
            Unit
        }
    }

    // Unified request handler.
    private suspend fun <T> request(
        requiresAuth: Boolean = false,
        block: suspend (String?) -> T
    ): ApiResult<T> {
        return try {
            val token = if (requiresAuth) {
                tokenStorage.getToken()
            } else {
                null
            }

            if (requiresAuth && token.isNullOrBlank()) {
                handleUnauthorized()
                return ApiResult.Failure(
                    ApiError.Http(401)
                )
            }

            ApiResult.Success(block(token))
        } catch (e: CancellationException) {
            throw e
        } catch (e: ClientRequestException) {
            handleHttpError(
                statusCode = e.response.status.value,
                requiresAuth = requiresAuth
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
            println("ApiClient error: ${e::class.simpleName}")
            println("ApiClient error message: ${e.message}")
            e.printStackTrace()

            val error = when {
                e.message?.contains(
                    "Fail to fetch",
                    ignoreCase = true
                ) == true -> ApiError.Network

                else -> ApiError.Unknown
            }

            ApiResult.Failure(error)
        }
    }

    private fun handleHttpError(
        statusCode: Int,
        requiresAuth: Boolean
    ): ApiResult.Failure {
        if (requiresAuth && statusCode == 401) {
            handleUnauthorized()
        }

        return ApiResult.Failure(
            ApiError.Http(statusCode)
        )
    }

    // Unified authentication failure handling.
    private fun handleUnauthorized() {
        tokenStorage.clearToken()
        authEventManager.notifyUnauthorized()
    }

    fun close() {
        client.close()
    }
}
