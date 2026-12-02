
package com.example.myportfolio.auth

data class AdminAuthConfig(
    val username: String,
    val password: String,
    val jwtSecret: String,
    val jwtIssuer: String,
    val jwtAudience: String
) {
    companion object {
        fun fromEnvironment(): AdminAuthConfig {
            val username = requiredEnvironment("ADMIN_USERNAME")
            val password = requiredEnvironment("ADMIN_PASSWORD")
            val jwtSecret = requiredEnvironment("JWT_SECRET")
            val jwtIssuer = requiredEnvironment("JWT_ISSUER")
            val jwtAudience = requiredEnvironment("JWT_AUDIENCE")

            require(jwtSecret.toByteArray(Charsets.UTF_8).size >= 32) {
                "JWT_SECRET must contain at least 32 bytes."
            }

            return AdminAuthConfig(
                username = username,
                password = password,
                jwtSecret = jwtSecret,
                jwtIssuer = jwtIssuer,
                jwtAudience = jwtAudience
            )
        }

        private fun requiredEnvironment(name: String): String {
            return System.getenv(name)
                ?.takeIf { it.isNotBlank() }
                ?: error("Missing or empty environment variable: $name")
        }
    }
}
