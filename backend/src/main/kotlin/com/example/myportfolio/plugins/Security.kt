
package com.example.myportfolio.plugins

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.example.myportfolio.auth.AdminAuthConfig
import io.ktor.server.application.Application
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.application.install

fun Application.configureSecurity(
    config: AdminAuthConfig
) {
    install(Authentication) {
        jwt("auth-jwt") {
            realm = "MyPortfolio"

            verifier(
                JWT.require(Algorithm.HMAC256(config.jwtSecret))
                    .withIssuer(config.jwtIssuer)
                    .withAudience(config.jwtAudience)
                    .build()
            )

            validate { credential ->
                val username = credential.payload
                    .getClaim("username")
                    .asString()

                if (username == config.username) {
                    JWTPrincipal(credential.payload)
                } else {
                    null
                }
            }
        }
    }
}
