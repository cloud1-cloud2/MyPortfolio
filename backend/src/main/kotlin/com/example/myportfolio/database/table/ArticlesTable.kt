
package com.example.myportfolio.database.table

import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.javatime.date

object ArticlesTable : Table("articles") {

    val id = long("id").autoIncrement()

    val title = varchar("title", 255)

    val slug = varchar("slug", 255).uniqueIndex()

    val summary = text("summary")

    val publishedAt = date("published_at")

    override val primaryKey = PrimaryKey(id)
}
