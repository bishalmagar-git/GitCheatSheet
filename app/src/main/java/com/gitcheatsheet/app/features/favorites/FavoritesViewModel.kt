package com.gitcheatsheet.app.features.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.domain.repository.CommandRepository
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import com.gitcheatsheet.app.domain.repository.WorkflowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Favorites UI state.
 */
data class FavoritesUiState(
    val favoriteCommands: List<GitCommand> = emptyList(),
    val favoriteConcepts: List<GitConcept> = emptyList(),
    val favoriteWorkflows: List<GitWorkflow> = emptyList(),
    val expandedIds: Set<String> = emptySet(),
)

/**
 * Git Cheat Sheet — Favorites ViewModel.
 *
 * Resolves the stored favorite ids to full content objects for the three
 * content types, so the Favorites screen can render them directly.
 */
class FavoritesViewModel(
    private val commandRepository: CommandRepository,
    private val conceptRepository: ConceptRepository,
    private val workflowRepository: WorkflowRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val _commandIds = MutableStateFlow<Set<String>>(emptySet())
    private val _conceptIds = MutableStateFlow<Set<String>>(emptySet())
    private val _workflowIds = MutableStateFlow<Set<String>>(emptySet())
    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<FavoritesUiState> = combine(
        _commandIds,
        _conceptIds,
        _workflowIds,
        _expandedIds,
    ) { commandIds, conceptIds, workflowIds, expandedIds ->
        FavoritesUiState(
            favoriteCommands = commandIds.mapNotNull { commandRepository.byId(it) },
            favoriteConcepts = conceptIds.mapNotNull { conceptRepository.byId(it) },
            favoriteWorkflows = workflowIds.mapNotNull { workflowRepository.byId(it) },
            expandedIds = expandedIds,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FavoritesUiState(),
    )

    init {
        viewModelScope.launch {
            combine(
                preferencesRepository.favoriteCommandIds,
                preferencesRepository.favoriteConceptIds,
                preferencesRepository.favoriteWorkflowIds,
            ) { commands, concepts, workflows ->
                Triple(commands, concepts, workflows)
            }.collect { (commands, concepts, workflows) ->
                _commandIds.value = commands
                _conceptIds.value = concepts
                _workflowIds.value = workflows
            }
        }
    }

    fun toggleCommandFavorite(id: String) {
        val isFavorite = id in _commandIds.value
        viewModelScope.launch { preferencesRepository.setCommandFavorite(id, !isFavorite) }
    }

    fun toggleConceptFavorite(id: String) {
        val isFavorite = id in _conceptIds.value
        viewModelScope.launch { preferencesRepository.setConceptFavorite(id, !isFavorite) }
    }

    fun toggleWorkflowFavorite(id: String) {
        val isFavorite = id in _workflowIds.value
        viewModelScope.launch { preferencesRepository.setWorkflowFavorite(id, !isFavorite) }
    }

    fun toggleExpanded(id: String) {
        _expandedIds.value = if (id in _expandedIds.value) {
            _expandedIds.value - id
        } else {
            _expandedIds.value + id
        }
    }

    fun recordCopied(id: String) {
        viewModelScope.launch { preferencesRepository.recordCommandCopied(id) }
    }
}
