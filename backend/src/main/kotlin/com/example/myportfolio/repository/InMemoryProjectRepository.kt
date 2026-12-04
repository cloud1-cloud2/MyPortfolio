
package com.example.myportfolio.repository

import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.model.ProjectUpdateRequest

class InMemoryProjectRepository : ProjectRepository {

    private val projects = mutableListOf(
        ProjectSummary(
            id = 1,
            title = "My first project",
            description = "A placeholder portfolio project.",
            url = null
        )
    )

    private var nextId = 2L

    // 获取公开项目列表
    override suspend fun getProjects(): List<ProjectSummary> {
        return getAllProjects()
    }

    // 获取全部项目
    override suspend fun getAllProjects(): List<ProjectSummary> {
        return synchronized(projects) {
            projects.toList()
        }
    }

    // 根据 ID 获取项目
    override suspend fun getProject(id: Long): ProjectSummary? {
        return synchronized(projects) {
            projects.find { it.id == id }
        }
    }

    // 创建项目
    override suspend fun createProject(
        project: ProjectCreateRequest
    ): ProjectSummary {
        return synchronized(projects) {
            val newProject = ProjectSummary(
                id = nextId++,
                title = project.title,
                description = project.description,
                url = project.url
            )

            projects.add(newProject)
            newProject
        }
    }

    // 更新项目
    override suspend fun updateProject(
        id: Long,
        project: ProjectUpdateRequest
    ): ProjectSummary? {
        return synchronized(projects) {
            val index = projects.indexOfFirst { it.id == id }

            if (index == -1) {
                null
            } else {
                val updatedProject = ProjectSummary(
                    id = id,
                    title = project.title,
                    description = project.description,
                    url = project.url
                )

                projects[index] = updatedProject
                updatedProject
            }
        }
    }

    // 删除项目
    override suspend fun deleteProject(id: Long): Boolean {
        return synchronized(projects) {
            projects.removeAll { it.id == id }
        }
    }
}
