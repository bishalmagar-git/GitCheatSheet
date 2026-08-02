package com.gitcheatsheet.app.features.learn.tools

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.Comparison
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Comparison detail UI state.
 */
data class ComparisonDetailUiState(
    val comparison: Comparison? = null,
)

/**
 * Git Cheat Sheet — Comparison detail ViewModel.
 *
 * Resolves a comparison by id from the navigation arguments.
 */
class ComparisonDetailViewModel(
    savedStateHandle: SavedStateHandle,
    learnContentRepository: LearnContentRepository,
) : ViewModel() {

    private val comparisonId: String = savedStateHandle["id"] ?: ""

    val uiState: StateFlow<ComparisonDetailUiState> = MutableStateFlow(
        ComparisonDetailUiState(comparison = learnContentRepository.comparisonById(comparisonId)),
    ).asStateFlow()
}
