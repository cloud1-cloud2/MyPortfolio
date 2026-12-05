
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ProjectRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminProjectsViewModel(
    private val repository: ProjectRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminProjectsUiState()
    )

    val uiState: StateFlow<AdminProjectsUiState> =
        _uiState.asStateFlow()

    /**
     * Load all projects for admin management.
     */
    fun loadProjects() {
        viewModelScope.launch {
            refreshProjects()
        }
    }

    /**
     * Refresh the project list.
     */
    private suspend fun refreshProjects() {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        try {
            when (val result = repository.getAdminProjects()) {
                is ApiResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        projects = result.data,
                        errorMessage = null
                    )
                }

                is ApiResult.Failure -> {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = result.error.toMessage()
                    )
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(
                errorMessage = e.message
                    ?: "Failed to load projects."
            )
        } finally {
            _uiState.value = _uiState.value.copy(
                isLoading = false
            )
        }
    }

    /**
     * Delete a project.
     */
    fun deleteProject(id: Int) {
        if (
            _uiState.value.deletingProjectId != null ||
            _uiState.value.changingPublishStatusProjectId != null
        ) {
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                deletingProjectId = id,
                deleteErrorMessage = null
            )

            try {
                when (val result = repository.deleteAdminProject(id)) {
                    is ApiResult.Success -> {
                        refreshProjects()
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            deleteErrorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    deleteErrorMessage = e.message
                        ?: "Failed to delete project."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    deletingProjectId = null
                )
            }
        }
    }

    /**
     * Publish a project.
     */
    fun publishProject(id: Int) {
        changePublishStatus(
            id = id,
            publish = true
        )
    }

    /**
     * Unpublish a project.
     */
    fun unpublishProject(id: Int) {
        changePublishStatus(
            id = id,
            publish = false
        )
    }

    /**
     * Change a project's publish status.
     */
    private fun changePublishStatus(
        id: Int,
        publish: Boolean
    ) {
        if (
            _uiState.value.changingPublishStatusProjectId != null ||
            _uiState.value.deletingProjectId != null
        ) {
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                changingPublishStatusProjectId = id,
                publishErrorMessage = null
            )

            try {
                val result = if (publish) {
                    repository.publishAdminProject(id)
                } else {
                    repository.unpublishAdminProject(id)
                }

                when (result) {
                    is ApiResult.Success -> {
                        refreshProjects()
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            publishErrorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    publishErrorMessage = e.message
                        ?: "Failed to change project publish status."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    changingPublishStatusProjectId = null
                )
            }
        }
    }
}
