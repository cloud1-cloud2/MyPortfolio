
package com.example.myportfolio.ui.articles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ArticleDetailViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(ArticleDetailUiState())

    val uiState: StateFlow<ArticleDetailUiState> =
        _uiState.asStateFlow()

    fun loadArticle(slug: String) {
        viewModelScope.launch {
            _uiState.value = ArticleDetailUiState(
                isLoading = true
            )

            try {
                when (val result = repository.getArticle(slug)) {
                    is ApiResult.Success -> {
                        _uiState.value = ArticleDetailUiState(
                            article = result.data
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = ArticleDetailUiState(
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
