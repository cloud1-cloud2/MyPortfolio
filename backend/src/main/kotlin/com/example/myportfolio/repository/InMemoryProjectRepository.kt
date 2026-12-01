
package com.example.myportfolio.repository

import com.example.myportfolio.model.ProjectSummary

class InMemoryProjectRepository : ProjectRepository {

    override suspend fun getProjects(): List<ProjectSummary> {
        return listOf(
            ProjectSummary(
                id = 1,
                title = "My first project",
                description = "A placeholder portfolio project.",
                url = null
            )
        )
    }
}
