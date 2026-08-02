package com.gitcheatsheet.app.features.workflow

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
 * Git Cheat Sheet — Workflow detail UI state.
 */
data class WorkflowDetailUiState(
    val workflow: GitWorkflow? = null,
    val isFavorite: Boolean = false,
)

/**
 * Git Cheat Sheet — Workflow detail ViewModel.
 *
 * Resolves the workflow by its id (read from the navigation arguments
 * through the [SavedStateHandle]) and tracks its favorite state.
 */
class WorkflowDetailViewModel(
    savedStateHandle: SavedStateHandle,
    workflowRepository: WorkflowRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val workflowId: String = savedStateHandle["id"] ?: ""
    private val workflow = workflowRepository.byId(workflowId)

    private val _isFavorite = MutableStateFlow(false)

    val uiState: StateFlow<WorkflowDetailUiState> = combine(
        MutableStateFlow(workflow),
        _isFavorite,
    ) { workflow, isFavorite ->
        WorkflowDetailUiState(workflow = workflow, isFavorite = isFavorite)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = WorkflowDetailUiState(workflow = workflow),
    )

    init {
        viewModelScope.launch {
            preferencesRepository.favoriteWorkflowIds.collect { ids ->
                _isFavorite.value = workflowId in ids
            }
        }
    }

    fun toggleFavorite() {
        val isFavorite = _isFavorite.value
        viewModelScope.launch { preferencesRepository.setWorkflowFavorite(workflowId, !isFavorite) }
    }
}
