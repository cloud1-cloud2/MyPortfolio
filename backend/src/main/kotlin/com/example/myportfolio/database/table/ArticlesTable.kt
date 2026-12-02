
package com.example.myportfolio.database.table

import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.javatime.date
import org.jetbrains.exposed.v1.javatime.datetime

object ArticlesTable : Table("articles") {

    val id = long("id").autoIncrement()

    val title = varchar("title", 255)

    val slug = varchar("slug", 255).uniqueIndex()

    val summary = text("summary")

    val content = text("content")

    val status = varchar("status", 20).default("DRAFT")

    val publishedAt = date("published_at").nullable()

    val createdAt = datetime("created_at")

    val updatedAt = datetime("updated_at")

    override val primaryKey = PrimaryKey(id)
}
