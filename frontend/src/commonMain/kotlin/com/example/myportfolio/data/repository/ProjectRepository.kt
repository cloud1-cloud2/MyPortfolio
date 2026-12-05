
package com.example.myportfolio.data.repository

import com.example.myportfolio.data.model.Project
import com.example.myportfolio.data.model.ProjectCreateRequest
import com.example.myportfolio.data.model.ProjectUpdateRequest
import com.example.myportfolio.data.remote.ApiClient
import com.example.myportfolio.data.remote.ApiResult
import io.ktor.client.call.body

class ProjectRepository(
    private val apiClient: ApiClient
) {
    // Public API: get published projects.
    suspend fun getProjects(): ApiResult<List<Project>> =
        apiClient.getProjects()

    // Public API: get one published project by slug.
    suspend fun getProject(
        slug: String
    ): ApiResult<Project> =
        apiClient.getProject(slug)

    // Admin API: get all projects.
    suspend fun getAdminProjects(): ApiResult<List<Project>> =
        apiClient.getAuthenticated(
            path = "/api/admin/projects",
            decode = { body<List<Project>>() }
        )

    // Admin API: get a project by ID.
    suspend fun getAdminProject(id: Int): ApiResult<Project> =
        apiClient.getAuthenticated(
            path = "/api/admin/projects/$id",
            decode = { body<Project>() }
        )

    // Admin API: create a project.
    suspend fun createAdminProject(
        request: ProjectCreateRequest
    ): ApiResult<Project> =
        apiClient.createAdminProject(request)

    // Admin API: update a project.
    suspend fun updateAdminProject(
        id: Int,
        request: ProjectUpdateRequest
    ): ApiResult<Project> =
        apiClient.updateAdminProject(id, request)

    // Admin API: delete a project.
    suspend fun deleteAdminProject(
        id: Int
    ): ApiResult<Unit> =
        apiClient.deleteAdminProject(id)

    // Admin API: publish a project.
    suspend fun publishAdminProject(
        id: Int
    ): ApiResult<Unit> =
        apiClient.publishAdminProject(id)

    // Admin API: unpublish a project.
    suspend fun unpublishAdminProject(
        id: Int
    ): ApiResult<Unit> =
        apiClient.unpublishAdminProject(id)
}
