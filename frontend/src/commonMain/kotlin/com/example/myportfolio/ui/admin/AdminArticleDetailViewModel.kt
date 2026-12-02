
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminArticleDetailViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminArticleDetailUiState()
    )

    val uiState: StateFlow<AdminArticleDetailUiState> =
        _uiState.asStateFlow()

    fun loadArticle(id: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                article = null,
                isLoading = true,
                errorMessage = null
            )

            try {
                when (val result = repository.getAdminArticle(id)) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            article = result.data,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            article = null,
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
