package com.example.myportfolio.routes

import com.example.myportfolio.service.ProjectService
import io.ktor.server.application.call
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get

fun Route.projectRoutes(
    projectService: ProjectService
) {
    get("/api/projects") {
        call.respond(projectService.getProjects())
    }
}