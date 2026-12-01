
package com.example.myportfolio.service

import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.repository.ProjectRepository

class ProjectService(
    private val projectRepository: ProjectRepository
) {

    suspend fun getProjects(): List<ProjectSummary> {
        return projectRepository.getProjects()
    }
}
