
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Project
import com.example.myportfolio.data.remote.ApiClient

class ProjectRepository(
    private val apiClient: ApiClient
) {
    suspend fun getProjects(): List<Project> {
        return apiClient.getProjects()
    }
}
