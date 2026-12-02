
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminArticlesViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminArticlesUiState()
    )

    val uiState: StateFlow<AdminArticlesUiState> =
        _uiState.asStateFlow()

    fun loadArticles() {
        viewModelScope.launch {
            refreshArticles()
        }
    }

    /**
     * 加载后台文章列表。
     *
     * suspend 使调用方可以等待列表刷新完成。
     */
    private suspend fun refreshArticles() {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        try {
            when (val result = repository.getAdminArticles()) {
                is ApiResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        articles = result.data,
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
                    ?: "Failed to load articles."
            )
        } finally {
            _uiState.value = _uiState.value.copy(
                isLoading = false
            )
        }
    }

    /**
     * 删除文章。
     */
    fun deleteArticle(id: Long) {
        // 防止重复删除
        if (_uiState.value.deletingArticleId != null) {
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                deletingArticleId = id,
                deleteErrorMessage = null
            )

            try {
                when (val result = repository.deleteAdminArticle(id)) {
                    is ApiResult.Success -> {
                        // 等待文章列表刷新完成
                        refreshArticles()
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
                        ?: "Failed to delete article."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    deletingArticleId = null
                )
            }
        }
    }

    /**
     * 发布文章：DRAFT -> PUBLISHED。
     */
    fun publishArticle(id: Long) {
        processArticleOperation(
            id = id,
            successMessage = "Article published successfully.",
            operation = {
                repository.publishAdminArticle(id)
            }
        )
    }

    /**
     * 撤回文章：PUBLISHED -> DRAFT。
     */
    fun unpublishArticle(id: Long) {
        processArticleOperation(
            id = id,
            successMessage = "Article unpublished successfully.",
            operation = {
                repository.unpublishAdminArticle(id)
            }
        )
    }

    /**
     * 统一处理发布和撤回操作。
     */
    private fun processArticleOperation(
        id: Long,
        successMessage: String,
        operation: suspend () -> ApiResult<Unit>
    ) {
        // 防止重复执行发布或撤回
        if (_uiState.value.processingArticleId != null) {
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                processingArticleId = id,
                operationErrorMessage = null,
                operationSuccessMessage = null
            )

            try {
                when (val result = operation()) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            operationSuccessMessage = successMessage
                        )

                        // 操作成功后等待文章列表刷新
                        refreshArticles()
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            operationErrorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    operationErrorMessage = e.message
                        ?: "Failed to process article."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    processingArticleId = null
                )
            }
        }
    }
}
