package com.gitcheatsheet.app.features.commands

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.repository.CommandRepository
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Commands UI state.
 *
 * Fully immutable; all updates happen through the ViewModel.
 */
data class CommandsUiState(
    val selectedCategory: CommandCategory? = null,
    val query: String = "",
    val expandedIds: Set<String> = emptySet(),
    val favoriteIds: Set<String> = emptySet(),
)

/**
 * Git Cheat Sheet — Commands ViewModel.
 *
 * Owns the category/query filter, the expanded state of cards and the
 * favorite set. The filtered list is derived as its own [StateFlow], so
 * every recomposition reads immutable, stable data.
 */
class CommandsViewModel(
    private val commandRepository: CommandRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow<CommandCategory?>(null)

    private val _query = MutableStateFlow("")

    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())

    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<CommandsUiState> = combine(
        _selectedCategory,
        _query,
        _expandedIds,
        _favoriteIds,
    ) { category, query, expanded, favorites ->
        CommandsUiState(
            selectedCategory = category,
            query = query,
            expandedIds = expanded,
            favoriteIds = favorites,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CommandsUiState(),
    )

    /** Commands matching the current category + query, in display order. */
    val filteredCommands: StateFlow<List<GitCommand>> = combine(
        _selectedCategory,
        _query,
    ) { category, query ->
        val normalized = query.trim()
        commandRepository.all.filter { command ->
            (category == null || command.category == category) &&
                (normalized.isEmpty() ||
                    command.name.contains(normalized, ignoreCase = true) ||
                    command.summary.contains(normalized, ignoreCase = true) ||
                    command.syntax.any { it.contains(normalized, ignoreCase = true) })
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = commandRepository.all,
    )

    /** All categories in display order. */
    val categories: List<CommandCategory> = commandRepository.grouped.map { it.first }

    init {
        viewModelScope.launch {
            preferencesRepository.favoriteCommandIds.collect { ids ->
                _favoriteIds.value = ids
            }
        }
    }

    fun selectCategory(category: CommandCategory?) {
        _selectedCategory.value = category
    }

    fun setQuery(query: String) {
        _query.value = query
    }

    fun toggleExpanded(id: String) {
        _expandedIds.update { current ->
            if (id in current) current - id else current + id
        }
        viewModelScope.launch { preferencesRepository.recordCommandViewed(id) }
    }

    fun toggleFavorite(id: String) {
        val isFavorite = id in _favoriteIds.value
        viewModelScope.launch { preferencesRepository.setCommandFavorite(id, !isFavorite) }
    }

    fun recordCopied(id: String) {
        viewModelScope.launch { preferencesRepository.recordCommandCopied(id) }
    }
}
