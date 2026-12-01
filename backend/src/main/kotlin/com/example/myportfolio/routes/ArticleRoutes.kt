package com.example.myportfolio.routes

import com.example.myportfolio.service.ArticleService
import io.ktor.server.application.call
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get

fun Route.articleRoutes(
    articleService: ArticleService
) {
    get("/api/articles") {
        call.respond(articleService.getArticles())
    }
}