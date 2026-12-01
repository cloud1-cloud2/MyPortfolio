
package com.example.myportfolio.database.table

import org.jetbrains.exposed.v1.core.Table

object ProjectsTable : Table("projects") {

    val id = long("id").autoIncrement()

    val title = varchar("title", 255)

    val description = text("description")

    val url = text("url").nullable()

    override val primaryKey = PrimaryKey(id)
}
