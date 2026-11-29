
package com.example.myportfolio

import com.example.myportfolio.plugins.configureHTTP
import com.example.myportfolio.plugins.configureSerialization
import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.response.respond
import io.ktor.server.routing.get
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

    routing {
        get("/health") {
            call.respond(
                mapOf(
                    "status" to "ok",
                    "service" to "myportfolio-api"
                )
            )
        }

        get("/api/articles") {
            call.respond(
                listOf(
                    ArticleSummary(
                        id = 1,
                        title = "Welcome to MyPortfolio",
                        slug = "welcome",
                        summary = "The first sample article.",
                        publishedAt = "2026-11-28"
                    )
                )
            )
        }

        get("/api/projects") {
            call.respond(
                listOf(
                    ProjectSummary(
                        id = 1,
                        title = "My first project",
                        description = "A placeholder portfolio project.",
                        url = null
                    )
                )
            )
        }
    }
}
