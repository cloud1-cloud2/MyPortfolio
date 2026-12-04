
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.model.ProjectUpdateRequest
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ProjectRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminProjectEditViewModel(
    private val repository: ProjectRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminProjectEditUiState()
    )

    val uiState: StateFlow<AdminProjectEditUiState> =
        _uiState.asStateFlow()

    fun loadProject(id: Int) {
        if (_uiState.value.projectId == id &&
            (_uiState.value.isLoading || _uiState.value.title.isNotBlank())
        ) {
            return
        }

        viewModelScope.launch {
            _uiState.value = AdminProjectEditUiState(
                projectId = id,
                isLoading = true
            )

            try {
                when (val result = repository.getAdminProject(id)) {
                    is ApiResult.Success -> {
                        val project = result.data

                        _uiState.value = _uiState.value.copy(
                            title = project.title,
                            description = project.description,
                            url = project.url.orEmpty(),
                            isLoading = false,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to load project."
                )
            }
        }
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

    fun updateProject() {
        val currentState = _uiState.value

        if (currentState.isSubmitting || currentState.isLoading) return

        val projectId = currentState.projectId ?: return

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
                isUpdated = false
            )

            try {
                val request = ProjectUpdateRequest(
                    title = currentState.title.trim(),
                    description = currentState.description.trim(),
                    url = currentState.url.trim().ifBlank { null }
                )

                when (
                    val result = repository.updateAdminProject(
                        id = projectId,
                        request = request
                    )
                ) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isUpdated = true,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message ?: "Failed to update project."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false
                )
            }
        }
    }

    fun reset() {
        _uiState.value = AdminProjectEditUiState()
    }
}
