package com.gitcheatsheet.app.features.workflow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.GitFlowZone
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import com.gitcheatsheet.app.domain.repository.WorkflowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Workflow UI state.
 */
data class WorkflowUiState(
    val zones: List<GitFlowZone> = emptyList(),
    val workflows: List<GitWorkflow> = emptyList(),
    val favoriteWorkflowIds: Set<String> = emptySet(),
)

/**
 * Git Cheat Sheet — Workflow ViewModel.
 *
 * Exposes the four data-flow zones, the workflow recipes and workflow
 * favorites.
 */
class WorkflowViewModel(
    workflowRepository: WorkflowRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<WorkflowUiState> = combine(
        MutableStateFlow(
            WorkflowUiState(
                zones = workflowRepository.zones,
                workflows = workflowRepository.workflows,
            ),
        ),
        _favoriteIds,
    ) { base, favoriteIds ->
        base.copy(favoriteWorkflowIds = favoriteIds)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = WorkflowUiState(
            zones = workflowRepository.zones,
            workflows = workflowRepository.workflows,
        ),
    )

    init {
        viewModelScope.launch {
            preferencesRepository.favoriteWorkflowIds.collect { _favoriteIds.value = it }
        }
    }

    fun toggleFavorite(id: String) {
        val isFavorite = id in _favoriteIds.value
        viewModelScope.launch { preferencesRepository.setWorkflowFavorite(id, !isFavorite) }
    }
}
