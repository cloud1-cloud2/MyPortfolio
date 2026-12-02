
package com.example.myportfolio.data.remote

import kotlinx.browser.window

class BrowserSessionTokenStorage : SessionTokenStorage {

    companion object {
        private const val TOKEN_KEY = "myportfolio_admin_token"
    }

    override fun getToken(): String? {
        return window.sessionStorage.getItem(TOKEN_KEY)
    }

    override fun saveToken(token: String) {
        window.sessionStorage.setItem(TOKEN_KEY, token)
    }

    override fun clearToken() {
        window.sessionStorage.removeItem(TOKEN_KEY)
    }
}
