
package com.example.myportfolio.ui.admin

import com.example.myportfolio.data.model.AdminArticleSummary

data class AdminArticlesUiState(
    val articles: List<AdminArticleSummary> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    // 当前正在删除的文章 ID
    val deletingArticleId: Long? = null,

    // 删除失败时的错误信息
    val deleteErrorMessage: String? = null,

    // 当前正在发布或撤回的文章 ID
    val processingArticleId: Long? = null,

    // 发布或撤回失败时的错误信息
    val operationErrorMessage: String? = null,

    // 发布或撤回成功时的提示信息
    val operationSuccessMessage: String? = null
)
