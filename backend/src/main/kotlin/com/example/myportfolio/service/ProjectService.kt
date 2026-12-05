
package com.example.myportfolio.service

import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.model.ProjectUpdateRequest
import com.example.myportfolio.repository.ProjectRepository

class ProjectService(
    private val projectRepository: ProjectRepository
) {

    // Public queries

    suspend fun getProjects(): List<ProjectSummary> {
        return projectRepository.getProjects()
    }

    suspend fun getPublishedProject(slug: String): ProjectSummary? {
        return projectRepository.getPublishedProject(slug)
    }

    // Admin queries

    suspend fun getAllProjects(): List<ProjectSummary> {
        return projectRepository.getAllProjects()
    }

    suspend fun getProject(id: Long): ProjectSummary? {
        return projectRepository.getProject(id)
    }

    // Project mutations

    suspend fun createProject(
        request: ProjectCreateRequest
    ): ProjectSummary {
        return projectRepository.createProject(request)
    }

    suspend fun updateProject(
        id: Long,
        request: ProjectUpdateRequest
    ): ProjectSummary? {
        return projectRepository.updateProject(id, request)
    }

    suspend fun deleteProject(id: Long): Boolean {
        return projectRepository.deleteProject(id)
    }

    // Project publication

    suspend fun publishProject(id: Long): ProjectSummary? {
        return projectRepository.publishProject(id)
    }

    suspend fun unpublishProject(id: Long): ProjectSummary? {
        return projectRepository.unpublishProject(id)
    }
}
