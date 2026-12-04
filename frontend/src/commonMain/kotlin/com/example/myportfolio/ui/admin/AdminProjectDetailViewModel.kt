
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ProjectRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminProjectDetailViewModel(
    private val repository: ProjectRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminProjectDetailUiState()
    )

    val uiState: StateFlow<AdminProjectDetailUiState> =
        _uiState.asStateFlow()

    fun loadProject(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                project = null,
                isLoading = true,
                errorMessage = null
            )

            try {
                when (val result = repository.getAdminProject(id)) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            project = result.data,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            project = null,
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
