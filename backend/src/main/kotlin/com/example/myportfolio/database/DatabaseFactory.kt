
package com.example.myportfolio.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.v1.jdbc.Database

object DatabaseFactory {

    private var dataSource: HikariDataSource? = null

    fun connect(): Database {
        check(dataSource == null) {
            "Database connection pool has already been initialized."
        }

        val jdbcUrl = System.getenv("JDBC_DATABASE_URL")
            ?: error("Missing environment variable: JDBC_DATABASE_URL")

        val username = System.getenv("DATABASE_USER")
            ?: error("Missing environment variable: DATABASE_USER")

        val password = System.getenv("DATABASE_PASSWORD")
            ?: error("Missing environment variable: DATABASE_PASSWORD")

        val config = HikariConfig().apply {
            this.jdbcUrl = jdbcUrl
            this.username = username
            this.password = password

            driverClassName = "org.postgresql.Driver"

            maximumPoolSize = 5
            minimumIdle = 0

            connectionTimeout = 30_000
            validationTimeout = 5_000
        }

        val pool = HikariDataSource(config)

        try {
            pool.connection.use { connection ->
                check(connection.isValid(5)) {
                    "Database connection validation failed."
                }
            }

            println("Database connection established successfully.")

            dataSource = pool

            return Database.connect(pool)
        } catch (exception: Exception) {
            pool.close()
            throw exception
        }
    }

    fun close() {
        dataSource?.close()
        dataSource = null
    }
}
