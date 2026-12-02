
package com.example.myportfolio.auth

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

class JwtService(
    private val config: AdminAuthConfig
) {

    companion object {
        private const val TOKEN_VALIDITY_SECONDS = 3600L
    }

    fun generateToken(): String {
        val now = System.currentTimeMillis()
        val expiresAt = now + TOKEN_VALIDITY_SECONDS * 1000

        return JWT.create()
            .withIssuer(config.jwtIssuer)
            .withAudience(config.jwtAudience)
            .withClaim("username", config.username)
            .withIssuedAt(Date(now))
            .withExpiresAt(Date(expiresAt))
            .sign(Algorithm.HMAC256(config.jwtSecret))
    }

    fun getTokenValiditySeconds(): Long =
        TOKEN_VALIDITY_SECONDS
}
