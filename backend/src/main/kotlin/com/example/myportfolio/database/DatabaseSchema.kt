
package com.example.myportfolio.database

import com.example.myportfolio.database.table.ArticlesTable
import com.example.myportfolio.database.table.ProjectsTable
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object DatabaseSchema {

    fun initialize(database: Database) {
        transaction(database) {
            SchemaUtils.create(
                ArticlesTable,
                ProjectsTable
            )
        }

        println("Database schema initialized successfully.")
    }
}
