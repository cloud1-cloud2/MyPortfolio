
package com.example.myportfolio.routes

import com.example.myportfolio.model.ArticleCreateRequest
import com.example.myportfolio.model.ArticleUpdateRequest
import com.example.myportfolio.service.ArticleService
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

fun Route.articleRoutes(
    articleService: ArticleService
) {

    // =========================
    // Public article APIs
    // =========================

    // GET /api/articles
    get("/api/articles") {
        call.respond(articleService.getPublishedArticles())
    }

    // GET /api/articles/{slug}
    get("/api/articles/{slug}") {
        val slug = call.parameters["slug"]

        if (slug == null) {
            call.respond(HttpStatusCode.BadRequest)
            return@get
        }

        val article = articleService.getPublishedArticle(slug)

        if (article == null) {
            call.respond(HttpStatusCode.NotFound)
        } else {
            call.respond(article)
        }
    }

    // =========================
    // Protected admin article APIs
    // =========================

    authenticate("auth-jwt") {

        // GET /api/admin/articles
        get("/api/admin/articles") {
            call.respond(articleService.getAllArticles())
        }

        // GET /api/admin/articles/{id}
        get("/api/admin/articles/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@get
            }

            val article = articleService.getArticle(id)

            if (article == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(article)
            }
        }

        // POST /api/admin/articles
        post("/api/admin/articles") {
            val request = call.receive<ArticleCreateRequest>()
            val article = articleService.createArticle(request)

            call.respond(HttpStatusCode.Created, article)
        }

        // PUT /api/admin/articles/{id}
        put("/api/admin/articles/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@put
            }

            val request = call.receive<ArticleUpdateRequest>()
            val article = articleService.updateArticle(id, request)

            if (article == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(article)
            }
        }

        // DELETE /api/admin/articles/{id}
        delete("/api/admin/articles/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@delete
            }

            val deleted = articleService.deleteArticle(id)

            if (deleted) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        // POST /api/admin/articles/{id}/publish
        post("/api/admin/articles/{id}/publish") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val article = articleService.publishArticle(id)

            if (article == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(article)
            }
        }

        // POST /api/admin/articles/{id}/unpublish
        post("/api/admin/articles/{id}/unpublish") {
            val id = call.parameters["id"]?.toLongOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val article = articleService.unpublishArticle(id)

            if (article == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(article)
            }
        }
    }
}
