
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

    private fun ResultRow.toProjectSummary() = ProjectSummary(
        id = this[ProjectsTable.id],
        title = this[ProjectsTable.title],
        description = this[ProjectsTable.description],
        url = this[ProjectsTable.url],
        status = this[ProjectsTable.status]
    )

    // Public projects: published only
    override suspend fun getProjects(): List<ProjectSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .where { ProjectsTable.status eq "PUBLISHED" }
                    .orderBy(ProjectsTable.id to SortOrder.DESC)
                    .map { it.toProjectSummary() }
            }
        }
    }

    // Admin: all projects
    override suspend fun getAllProjects(): List<ProjectSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .orderBy(ProjectsTable.id to SortOrder.DESC)
                    .map { it.toProjectSummary() }
            }
        }
    }

    // Admin: project detail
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

    // Create: new projects are drafts
    override suspend fun createProject(
        project: ProjectCreateRequest
    ): ProjectSummary {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val insertedRow = ProjectsTable.insert {
                    it[title] = project.title
                    it[description] = project.description
                    it[url] = project.url
                    it[status] = "DRAFT"
                }.resultedValues?.singleOrNull()
                    ?: error("Failed to retrieve the created project")

                insertedRow.toProjectSummary()
            }
        }
    }

    // Update: preserve the existing publication status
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

    // Delete
    override suspend fun deleteProject(id: Long): Boolean {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable.deleteWhere {
                    ProjectsTable.id eq id
                } > 0
            }
        }
    }

    // Publish project
    override suspend fun publishProject(id: Long): ProjectSummary? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ProjectsTable.update(
                    { ProjectsTable.id eq id }
                ) {
                    it[status] = "PUBLISHED"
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

    // Unpublish project
    override suspend fun unpublishProject(id: Long): ProjectSummary? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                val updatedRows = ProjectsTable.update(
                    { ProjectsTable.id eq id }
                ) {
                    it[status] = "DRAFT"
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
}
