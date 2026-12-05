
package com.example.myportfolio.routes

import com.example.myportfolio.model.ProjectCreateRequest
import com.example.myportfolio.model.ProjectUpdateRequest
import com.example.myportfolio.service.ProjectService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put

fun Route.projectRoutes(
    projectService: ProjectService
) {

    // =========================
    // Public project APIs
    // =========================

    // GET /api/projects
    get("/api/projects") {
        call.respond(projectService.getProjects())
    }

    // GET /api/projects/{slug}
    get("/api/projects/{slug}") {
        val slug = call.parameters["slug"]

        if (slug.isNullOrBlank()) {
            call.respond(HttpStatusCode.BadRequest)
            return@get
        }

        val project = projectService.getPublishedProject(slug)

        if (project == null) {
            call.respond(HttpStatusCode.NotFound)
        } else {
            call.respond(project)
        }
    }

    // =========================
    // Protected admin project APIs
    // =========================

    authenticate("auth-jwt") {

        // GET /api/admin/projects
        get("/api/admin/projects") {
            call.respond(projectService.getAllProjects())
        }

        // GET /api/admin/projects/{id}
        get("/api/admin/projects/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@get
            }

            val project = projectService.getProject(id)

            if (project == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(project)
            }
        }

        // POST /api/admin/projects
        post("/api/admin/projects") {
            val request = call.receive<ProjectCreateRequest>()
            val project = projectService.createProject(request)

            call.respond(HttpStatusCode.Created, project)
        }

        // PUT /api/admin/projects/{id}
        put("/api/admin/projects/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@put
            }

            val request = call.receive<ProjectUpdateRequest>()
            val project = projectService.updateProject(id, request)

            if (project == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(project)
            }
        }

        // DELETE /api/admin/projects/{id}
        delete("/api/admin/projects/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@delete
            }

            val deleted = projectService.deleteProject(id)

            if (deleted) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        // POST /api/admin/projects/{id}/publish
        post("/api/admin/projects/{id}/publish") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val project = projectService.publishProject(id)

            if (project == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(project)
            }
        }

        // POST /api/admin/projects/{id}/unpublish
        post("/api/admin/projects/{id}/unpublish") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val project = projectService.unpublishProject(id)

            if (project == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(project)
            }
        }
    }
}
