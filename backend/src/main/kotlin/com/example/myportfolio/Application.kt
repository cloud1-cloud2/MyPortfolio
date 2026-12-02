
package com.example.myportfolio

import com.example.myportfolio.auth.AdminAuthConfig
import com.example.myportfolio.auth.AdminAuthService
import com.example.myportfolio.auth.JwtService
import com.example.myportfolio.database.DatabaseFactory
import com.example.myportfolio.database.DatabaseSchema
import com.example.myportfolio.plugins.configureHTTP
import com.example.myportfolio.plugins.configureSecurity
import com.example.myportfolio.plugins.configureSerialization
import com.example.myportfolio.repository.PostgresArticleRepository
import com.example.myportfolio.repository.PostgresProjectRepository
import com.example.myportfolio.routes.articleRoutes
import com.example.myportfolio.routes.authRoutes
import com.example.myportfolio.routes.healthRoutes
import com.example.myportfolio.routes.projectRoutes
import com.example.myportfolio.service.ArticleService
import com.example.myportfolio.service.ProjectService
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationStopped
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.routing.routing

fun main() {
    val port = System.getenv("PORT")?.toIntOrNull() ?: 8082

    embeddedServer(
        Netty,
        port = port,
        host = "0.0.0.0"
    ) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    configureHTTP()
    configureSerialization()

    // Authentication
    val authConfig = AdminAuthConfig.fromEnvironment()
    configureSecurity(authConfig)

    val jwtService = JwtService(authConfig)
    val authService = AdminAuthService(authConfig, jwtService)

    // Database
    val database = DatabaseFactory.connect()

    environment.monitor.subscribe(ApplicationStopped) {
        DatabaseFactory.close()
    }

    DatabaseSchema.initialize(database)

    // Article: PostgreSQL
    val articleRepository = PostgresArticleRepository(database)

    // Project: PostgreSQL
    val projectRepository = PostgresProjectRepository(database)

    val articleService = ArticleService(articleRepository)
    val projectService = ProjectService(projectRepository)

    routing {
        healthRoutes()
        authRoutes(authService)
        articleRoutes(articleService)
        projectRoutes(projectService)
    }
}
