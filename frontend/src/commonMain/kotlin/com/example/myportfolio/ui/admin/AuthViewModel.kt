
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiError
import com.example.myportfolio.data.remote.AuthEvent
import com.example.myportfolio.data.remote.AuthEventManager
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val authEventManager: AuthEventManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AuthUiState(
            isLoggedIn = authRepository.isLoggedIn()
        )
    )

    val uiState: StateFlow<AuthUiState> =
        _uiState.asStateFlow()

    init {
        observeAuthEvents()
    }

    private fun observeAuthEvents() {
        viewModelScope.launch {
            authEventManager.events.collect { event ->
                when (event) {
                    AuthEvent.Unauthorized -> {
                        _uiState.value = _uiState.value.copy(
                            password = "",
                            isLoading = false,
                            isLoggedIn = false,
                            errorMessage = "登录状态已失效，请重新登录。"
                        )
                    }
                }
            }
        }
    }

    fun updateUsername(username: String) {
        _uiState.value = _uiState.value.copy(
            username = username,
            errorMessage = null
        )
    }

    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(
            password = password,
            errorMessage = null
        )
    }

    fun login() {
        if (_uiState.value.isLoading) return

        val currentState = _uiState.value

        if (currentState.username.isBlank() ||
            currentState.password.isBlank()
        ) {
            _uiState.value = currentState.copy(
                errorMessage = "请输入用户名和密码。"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            when (
                val result = authRepository.login(
                    username = currentState.username,
                    password = currentState.password
                )
            ) {
                is ApiResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        password = "",
                        isLoading = false,
                        isLoggedIn = true,
                        errorMessage = null
                    )
                }

                is ApiResult.Failure -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isLoggedIn = false,
                        errorMessage = result.error.toLoginErrorMessage()
                    )
                }
            }
        }
    }

    fun logout() {
        authRepository.logout()

        _uiState.value = _uiState.value.copy(
            password = "",
            isLoading = false,
            isLoggedIn = false,
            errorMessage = null
        )
    }

    private fun ApiError.toLoginErrorMessage(): String {
        return when (this) {
            is ApiError.Http -> {
                when (statusCode) {
                    401 -> "用户名或密码错误。"
                    else -> "登录请求失败，HTTP 状态码：$statusCode"
                }
            }

            ApiError.Timeout -> "请求超时，请稍后重试。"

            ApiError.Network -> "网络连接失败，请检查网络。"

            ApiError.Serialization -> "服务器响应数据格式错误。"

            ApiError.Unknown -> "发生未知错误，请稍后重试。"
        }
    }
}
