package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.model.ProjectCreateRequest
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ProjectRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminProjectCreateViewModel(
    private val repository: ProjectRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminProjectCreateUiState()
    )

    val uiState: StateFlow<AdminProjectCreateUiState> =
        _uiState.asStateFlow()

    fun reset() {
        _uiState.value = AdminProjectCreateUiState()
    }

    fun updateTitle(value: String) {
        _uiState.value = _uiState.value.copy(
            title = value,
            errorMessage = null
        )
    }

    fun updateDescription(value: String) {
        _uiState.value = _uiState.value.copy(
            description = value,
            errorMessage = null
        )
    }

    fun updateUrl(value: String) {
        _uiState.value = _uiState.value.copy(
            url = value,
            errorMessage = null
        )
    }

    fun createProject() {
        val currentState = _uiState.value

        if (currentState.isSubmitting) return

        // Validate required fields.
        if (
            currentState.title.isBlank() ||
            currentState.description.isBlank()
        ) {
            _uiState.value = currentState.copy(
                errorMessage = "Please fill in all required fields."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isSubmitting = true,
                errorMessage = null,
                isCreated = false
            )

            try {
                val request = ProjectCreateRequest(
                    title = currentState.title.trim(),
                    description = currentState.description.trim(),
                    url = currentState.url.trim().ifBlank { null }
                )

                when (
                    val result = repository.createAdminProject(request)
                ) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isCreated = true,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } finally {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false
                )
            }
        }
    }
}