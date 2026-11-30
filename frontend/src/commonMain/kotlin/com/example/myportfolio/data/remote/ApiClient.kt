package com.example.myportfolio.data.remote

import com.example.myportfolio.data.model.Article
import com.example.myportfolio.data.model.Project
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ApiClient(
    private val baseUrl: String
) {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    suspend fun getArticles(): List<Article> {
        return client.get("$baseUrl/api/articles").body()
    }

    suspend fun getProjects(): List<Project> {
        return client.get("$baseUrl/api/projects").body()
    }

    fun close() {
        client.close()
    }
}