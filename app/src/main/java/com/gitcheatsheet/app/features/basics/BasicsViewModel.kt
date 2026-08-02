package com.gitcheatsheet.app.features.basics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Basics UI state.
 */
data class BasicsUiState(
    val concepts: List<GitConcept> = emptyList(),
    val expandedIds: Set<String> = emptySet(),
    val favoriteIds: Set<String> = emptySet(),
    val query: String = "",
)

/**
 * Git Cheat Sheet — Basics ViewModel.
 *
 * Filters the concept catalog by query, tracks expanded cards and keeps
 * concept favorites in sync with DataStore.
 */
class BasicsViewModel(
    conceptRepository: ConceptRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val allConcepts = conceptRepository.all

    private val _query = MutableStateFlow("")
    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())
    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<BasicsUiState> = combine(
        _query,
        _expandedIds,
        _favoriteIds,
    ) { query, expandedIds, favoriteIds ->
        val filtered = if (query.isBlank()) {
            allConcepts
        } else {
            val q = query.trim().lowercase()
            allConcepts.filter { concept ->
                concept.name.lowercase().contains(q) ||
                    concept.definition.lowercase().contains(q) ||
                    concept.notes.any { it.lowercase().contains(q) }
            }
        }
        BasicsUiState(
            concepts = filtered,
            expandedIds = expandedIds,
            favoriteIds = favoriteIds,
            query = query,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BasicsUiState(),
    )

    init {
        viewModelScope.launch {
            preferencesRepository.favoriteConceptIds.collect { _favoriteIds.value = it }
        }
    }

    fun setQuery(query: String) {
        _query.value = query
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
        viewModelScope.launch { preferencesRepository.setConceptFavorite(id, !isFavorite) }
    }
}
