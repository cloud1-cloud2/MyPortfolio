
package com.example.myportfolio.repository

import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.model.ProjectUpdateRequest

interface ProjectRepository {

    // Public project queries

    suspend fun getProjects(): List<ProjectSummary>

    suspend fun getPublishedProject(slug: String): ProjectSummary?

    // Admin project queries

    suspend fun getAllProjects(): List<ProjectSummary>

    suspend fun getProject(id: Long): ProjectSummary?

    // Project mutations

    suspend fun createProject(
        project: ProjectCreateRequest
    ): ProjectSummary

    suspend fun updateProject(
        id: Long,
        project: ProjectUpdateRequest
    ): ProjectSummary?

    suspend fun deleteProject(id: Long): Boolean

    // Project publication

    suspend fun publishProject(id: Long): ProjectSummary?

    suspend fun unpublishProject(id: Long): ProjectSummary?
}
