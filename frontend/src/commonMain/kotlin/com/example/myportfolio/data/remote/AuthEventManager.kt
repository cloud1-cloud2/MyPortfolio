
package com.example.myportfolio.data.remote

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * Authentication events shared across application layers.
 */
class AuthEventManager {

    private val _events = MutableSharedFlow<AuthEvent>(
        extraBufferCapacity = 1
    )

    val events = _events.asSharedFlow()

    fun notifyUnauthorized() {
        _events.tryEmit(AuthEvent.Unauthorized)
    }
}

sealed interface AuthEvent {

    data object Unauthorized : AuthEvent
}
