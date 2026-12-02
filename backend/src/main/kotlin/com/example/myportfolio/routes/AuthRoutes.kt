
package com.example.myportfolio.routes

import com.example.myportfolio.auth.AdminAuthService
import com.example.myportfolio.model.AdminLoginRequest
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.authRoutes(
    authService: AdminAuthService
) {
    route("/api/auth") {
        post("/login") {
            val request = call.receive<AdminLoginRequest>()

            val response = authService.login(request)

            if (response == null) {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    mapOf("error" to "Invalid username or password")
                )
            } else {
                call.respond(HttpStatusCode.OK, response)
            }
        }
    }
}
