
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Project
import com.example.myportfolio.data.remote.ApiClient

class ProjectRepository(
    baseUrl: String
) {
    private val apiClient = ApiClient(baseUrl)

    suspend fun getProjects(): List<Project> {
        return apiClient.getProjects()
    }

    fun close() {
        apiClient.close()
    }
}
