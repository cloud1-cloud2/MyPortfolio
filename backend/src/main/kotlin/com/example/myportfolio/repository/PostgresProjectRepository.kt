
package com.example.myportfolio.repository

import com.example.myportfolio.database.table.ProjectsTable
import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectSummary
import com.example.myportfolio.model.ProjectUpdateRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.jdbc.update

class PostgresProjectRepository(
    private val database: Database
) : ProjectRepository {

    // 将数据库记录转换为项目摘要
    private fun ResultRow.toProjectSummary() = ProjectSummary(
        id = this[ProjectsTable.id],
        title = this[ProjectsTable.title],
        description = this[ProjectsTable.description],
        url = this[ProjectsTable.url]
    )

    // 获取公开项目列表
    override suspend fun getProjects(): List<ProjectSummary> {
        return getAllProjects()
    }

    // 获取全部项目
    override suspend fun getAllProjects(): List<ProjectSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .map { it.toProjectSummary() }
            }
        }
    }

    // 根据 ID 获取项目
    override suspend fun getProject(id: Long): ProjectSummary? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .where { ProjectsTable.id eq id }
                    .singleOrNull()
                    ?.toProjectSummary()
            }
        }
    }

    // 创建项目
    override suspend fun createProject(
        project: ProjectCreateRequest
    ): ProjectSummary {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val insertedRow = ProjectsTable.insert {
                    it[title] = project.title
                    it[description] = project.description
                    it[url] = project.url
                }.resultedValues?.singleOrNull()
                    ?: error("Failed to retrieve the created project")

                insertedRow.toProjectSummary()
            }
        }
    }

    // 更新项目
    override suspend fun updateProject(
        id: Long,
        project: ProjectUpdateRequest
    ): ProjectSummary? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ProjectsTable.update(
                    { ProjectsTable.id eq id }
                ) {
                    it[title] = project.title
                    it[description] = project.description
                    it[url] = project.url
                }

                if (updatedRows == 0) {
                    null
                } else {
                    ProjectsTable
                        .selectAll()
                        .where { ProjectsTable.id eq id }
                        .singleOrNull()
                        ?.toProjectSummary()
                }
            }
        }
    }

    // 删除项目
    override suspend fun deleteProject(id: Long): Boolean {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable.deleteWhere {
                    ProjectsTable.id eq id
                } > 0
            }
        }
    }
}
