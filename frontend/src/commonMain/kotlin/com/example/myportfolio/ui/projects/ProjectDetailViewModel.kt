
package com.example.myportfolio.ui.projects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ProjectRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProjectDetailViewModel(
    private val repository: ProjectRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(ProjectDetailUiState())

    val uiState: StateFlow<ProjectDetailUiState> =
        _uiState.asStateFlow()

    fun loadProject(slug: String) {
        viewModelScope.launch {
            _uiState.value = ProjectDetailUiState(
                isLoading = true
            )

            try {
                when (val result = repository.getProject(slug)) {
                    is ApiResult.Success -> {
                        _uiState.value = ProjectDetailUiState(
                            project = result.data
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = ProjectDetailUiState(
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } finally {
                _uiState.value = _uiState.value.copy(
                    isLoading = false
                )
            }
        }
    }
}
