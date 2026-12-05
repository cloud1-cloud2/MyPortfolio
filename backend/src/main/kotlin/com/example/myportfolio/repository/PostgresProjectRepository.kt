
package com.example.myportfolio.repository

import org.jetbrains.exposed.v1.core.and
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
        slug = this[ProjectsTable.slug],
        description = this[ProjectsTable.description],
        url = this[ProjectsTable.url],
        status = this[ProjectsTable.status]
    )

    // Generate a stable slug from title and database ID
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

    // Public: published project detail by slug
    override suspend fun getPublishedProject(slug: String): ProjectSummary? {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .where {
                        (ProjectsTable.slug eq slug) and
                            (ProjectsTable.status eq "PUBLISHED")
                    }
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
                    it[slug] = "pending"
                    it[description] = project.description
                    it[url] = project.url
                    it[status] = "DRAFT"
                }.resultedValues?.singleOrNull()
                    ?: error("Failed to retrieve the created project")

                val id = insertedRow[ProjectsTable.id]
                val slug = generateSlug(project.title, id)

                ProjectsTable.update(
                    { ProjectsTable.id eq id }
                ) {
                    it[ProjectsTable.slug] = slug
                }

                ProjectsTable
                    .selectAll()
                    .where { ProjectsTable.id eq id }
                    .single()
                    .toProjectSummary()
            }
        }
    }

    // Update: preserve existing slug and publication status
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
