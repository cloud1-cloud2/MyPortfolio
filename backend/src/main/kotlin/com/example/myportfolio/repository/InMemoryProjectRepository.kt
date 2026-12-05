
package com.example.myportfolio.repository

import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.model.ProjectUpdateRequest

class InMemoryProjectRepository : ProjectRepository {

    private val projects = mutableListOf(
        ProjectSummary(
            id = 1,
            title = "My first project",
            slug = "my-first-project-1",
            description = "A placeholder portfolio project.",
            url = null,
            status = "PUBLISHED"
        )
    )

    private var nextId = 2L

    private fun generateSlug(title: String, id: Long): String {
        val normalizedTitle = title
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
            .take(220)
            .trim('-')
            .ifBlank { "project" }

        return "$normalizedTitle-$id"
    }

    // Public projects: published only
    override suspend fun getProjects(): List<ProjectSummary> {
        return synchronized(projects) {
            projects.filter { it.status == "PUBLISHED" }
        }
    }

    // Public project detail: published only
    override suspend fun getPublishedProject(slug: String): ProjectSummary? {
        return synchronized(projects) {
            projects.find {
                it.slug == slug && it.status == "PUBLISHED"
            }
        }
    }

    // Admin: all projects
    override suspend fun getAllProjects(): List<ProjectSummary> {
        return synchronized(projects) {
            projects.toList()
        }
    }

    // Admin: project detail
    override suspend fun getProject(id: Long): ProjectSummary? {
        return synchronized(projects) {
            projects.find { it.id == id }
        }
    }

    // Create: new projects are drafts
    override suspend fun createProject(
        project: ProjectCreateRequest
    ): ProjectSummary {
        return synchronized(projects) {
            val id = nextId++

            val newProject = ProjectSummary(
                id = id,
                title = project.title,
                slug = generateSlug(project.title, id),
                description = project.description,
                url = project.url,
                status = "DRAFT"
            )

            projects.add(newProject)
            newProject
        }
    }

    // Update: preserve slug and publication status
    override suspend fun updateProject(
        id: Long,
        project: ProjectUpdateRequest
    ): ProjectSummary? {
        return synchronized(projects) {
            val index = projects.indexOfFirst { it.id == id }

            if (index == -1) {
                null
            } else {
                val updatedProject = projects[index].copy(
                    title = project.title,
                    description = project.description,
                    url = project.url
                )

                projects[index] = updatedProject
                updatedProject
            }
        }
    }

    // Delete
    override suspend fun deleteProject(id: Long): Boolean {
        return synchronized(projects) {
            projects.removeAll { it.id == id }
        }
    }

    // Publish
    override suspend fun publishProject(id: Long): ProjectSummary? {
        return synchronized(projects) {
            val index = projects.indexOfFirst { it.id == id }

            if (index == -1) {
                null
            } else {
                val updatedProject = projects[index].copy(
                    status = "PUBLISHED"
                )

                projects[index] = updatedProject
                updatedProject
            }
        }
    }

    // Unpublish
    override suspend fun unpublishProject(id: Long): ProjectSummary? {
        return synchronized(projects) {
            val index = projects.indexOfFirst { it.id == id }

            if (index == -1) {
                null
            } else {
                val updatedProject = projects[index].copy(
                    status = "DRAFT"
                )

                projects[index] = updatedProject
                updatedProject
            }
        }
    }
}
