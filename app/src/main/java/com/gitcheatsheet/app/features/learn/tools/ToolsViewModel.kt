package com.gitcheatsheet.app.features.learn.tools

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.CommonError
import com.gitcheatsheet.app.domain.model.Comparison
import com.gitcheatsheet.app.domain.model.GitAlias
import com.gitcheatsheet.app.domain.model.ShellShortcut
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Tools UI state.
 */
data class ToolsUiState(
    val commonErrors: List<CommonError> = emptyList(),
    val aliases: List<GitAlias> = emptyList(),
    val shortcuts: List<ShellShortcut> = emptyList(),
    val comparisons: List<Comparison> = emptyList(),
)

/**
 * Git Cheat Sheet — Tools ViewModel.
 *
 * Shared by the Common Errors, Aliases, Shortcuts and Comparisons
 * screens; all static content from the learn catalog.
 */
class ToolsViewModel(
    learnContentRepository: LearnContentRepository,
) : ViewModel() {

    val uiState: StateFlow<ToolsUiState> = MutableStateFlow(
        ToolsUiState(
            commonErrors = learnContentRepository.commonErrors,
            aliases = learnContentRepository.aliases,
            shortcuts = learnContentRepository.shortcuts,
            comparisons = learnContentRepository.comparisons,
        ),
    ).asStateFlow()

    fun comparisonById(id: String): Comparison? =
        uiState.value.comparisons.firstOrNull { it.id == id }
}
