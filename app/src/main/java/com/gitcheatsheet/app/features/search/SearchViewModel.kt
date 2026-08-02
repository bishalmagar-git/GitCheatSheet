package com.gitcheatsheet.app.features.search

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
 * Git Cheat Sheet — Search UI state.
 */
data class SearchUiState(
    val query: String = "",
    val commandResults: List<GitCommand> = emptyList(),
    val conceptResults: List<GitConcept> = emptyList(),
    val workflowResults: List<GitWorkflow> = emptyList(),
    val recentSearches: List<String> = emptyList(),
    val favoriteCommandIds: Set<String> = emptySet(),
    val expandedIds: Set<String> = emptySet(),
)

/**
 * Git Cheat Sheet — Search ViewModel.
 *
 * Real-time full-text search across commands, concepts and workflows.
 * Results are computed in-memory on every keystroke — the catalog is
 * small enough that no debounce or index is needed.
 */
class SearchViewModel(
    private val commandRepository: CommandRepository,
    conceptRepository: ConceptRepository,
    workflowRepository: WorkflowRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val allConcepts = conceptRepository.all
    private val allWorkflows = workflowRepository.workflows

    private val _query = MutableStateFlow("")
    private val _recentSearches = MutableStateFlow<List<String>>(emptyList())
    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())
    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<SearchUiState> = combine(
        _query,
        _recentSearches,
        _favoriteIds,
        _expandedIds,
    ) { query, recents, favoriteIds, expandedIds ->
        val q = query.trim()
        SearchUiState(
            query = query,
            commandResults = if (q.isBlank()) emptyList() else searchCommands(q),
            conceptResults = if (q.isBlank()) emptyList() else searchConcepts(q),
            workflowResults = if (q.isBlank()) emptyList() else searchWorkflows(q),
            recentSearches = recents,
            favoriteCommandIds = favoriteIds,
            expandedIds = expandedIds,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SearchUiState(),
    )

    init {
        viewModelScope.launch {
            preferencesRepository.recentSearches.collect { _recentSearches.value = it }
        }
        viewModelScope.launch {
            preferencesRepository.favoriteCommandIds.collect { _favoriteIds.value = it }
        }
    }

    fun setQuery(query: String) {
        _query.value = query
    }

    /** Called when the user submits a search: persists it to recents. */
    fun submitSearch() {
        val query = _query.value.trim()
        if (query.isNotBlank()) {
            viewModelScope.launch { preferencesRepository.recordSearch(query) }
        }
    }

    fun useRecentSearch(term: String) {
        _query.value = term
        viewModelScope.launch { preferencesRepository.recordSearch(term) }
    }

    fun clearSearchHistory() {
        viewModelScope.launch { preferencesRepository.clearSearchHistory() }
    }

    fun toggleExpanded(id: String) {
        _expandedIds.value = if (id in _expandedIds.value) {
            _expandedIds.value - id
        } else {
            _expandedIds.value + id
        }
    }

    fun toggleFavorite(id: String) {
        val isFavorite = id in _favoriteIds.value
        viewModelScope.launch { preferencesRepository.setCommandFavorite(id, !isFavorite) }
    }

    fun recordCopied(id: String) {
        viewModelScope.launch { preferencesRepository.recordCommandCopied(id) }
    }

    private fun searchCommands(query: String): List<GitCommand> {
        val q = query.lowercase()
        return commandRepository.all.filter { command ->
            command.name.lowercase().contains(q) ||
                command.summary.lowercase().contains(q) ||
                command.syntax.any { it.lowercase().contains(q) } ||
                command.category.label.lowercase().contains(q)
        }
    }

    private fun searchConcepts(query: String): List<GitConcept> {
        val q = query.lowercase()
        return allConcepts.filter { concept ->
            concept.name.lowercase().contains(q) ||
                concept.definition.lowercase().contains(q) ||
                concept.notes.any { it.lowercase().contains(q) }
        }
    }

    private fun searchWorkflows(query: String): List<GitWorkflow> {
        val q = query.lowercase()
        return allWorkflows.filter { workflow ->
            workflow.title.lowercase().contains(q) ||
                workflow.description.lowercase().contains(q) ||
                workflow.steps.any { step ->
                    step.title.lowercase().contains(q) ||
                        step.command?.lowercase()?.contains(q) == true
                }
        }
    }
}
