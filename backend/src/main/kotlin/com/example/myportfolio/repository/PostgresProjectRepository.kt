
package com.example.myportfolio.repository

import com.example.myportfolio.database.table.ProjectsTable
import com.example.myportfolio.model.ProjectSummary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class PostgresProjectRepository(
    private val database: Database
) : ProjectRepository {

    override suspend fun getProjects(): List<ProjectSummary> {
        return withContext(Dispatchers.IO) {
            transaction(database) {
                ProjectsTable
                    .selectAll()
                    .map { row ->
                        ProjectSummary(
                            id = row[ProjectsTable.id],
                            title = row[ProjectsTable.title],
                            description = row[ProjectsTable.description],
                            url = row[ProjectsTable.url]
                        )
                    }
            }
        }
    }
}
