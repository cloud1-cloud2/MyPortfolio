package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Project
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.ApiResult

class ProjectRepository(
    private val apiClient: ApiClient
) {
    suspend fun getProjects(): ApiResult<List<Project>> {
        return apiClient.getProjects()
    }
}