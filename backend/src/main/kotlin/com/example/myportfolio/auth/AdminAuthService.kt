
package com.example.myportfolio.auth

import com.example.myportfolio.model.AdminLoginResponse
import com.example.myportfolio.model.AdminLoginRequest

class AdminAuthService(
    private val config: AdminAuthConfig,
    private val jwtService: JwtService
) {

    fun login(request: AdminLoginRequest): AdminLoginResponse? {
        val usernameMatches = request.username == config.username
        val passwordMatches = request.password == config.password

        if (!usernameMatches || !passwordMatches) {
            return null
        }

        return AdminLoginResponse(
            token = jwtService.generateToken(),
            expiresIn = jwtService.getTokenValiditySeconds()
        )
    }
}
