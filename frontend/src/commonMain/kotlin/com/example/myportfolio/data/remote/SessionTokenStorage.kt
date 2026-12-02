
package com.example.myportfolio.data.remote

interface SessionTokenStorage {

    fun getToken(): String?

    fun saveToken(token: String)

    fun clearToken()
}
