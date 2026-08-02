package com.gitcheatsheet.app.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.model.GitTip
import com.gitcheatsheet.app.domain.repository.CommandRepository
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import com.gitcheatsheet.app.domain.repository.WorkflowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Git Cheat Sheet — Home UI state.
 *
 * Immutable snapshot of everything the Home screen renders.
 */
data class HomeUiState(
    val recentCommands: List<GitCommand> = emptyList(),
    val favoriteCommandIds: Set<String> = emptySet(),
    val commandOfTheDay: GitCommand? = null,
    val randomTip: GitTip? = null,
    val totalCommands: Int = 0,
    val totalConcepts: Int = 0,
    val totalWorkflows: Int = 0,
)

/**
 * Git Cheat Sheet — Home ViewModel.
 *
 * Assembles recents, favorites, the deterministic Command of the Day and
 * a (shuffleable) random tip. All content is in-memory, so the state
 * settles instantly on launch.
 */
class HomeViewModel(
    private val commandRepository: CommandRepository,
    conceptRepository: ConceptRepository,
    workflowRepository: WorkflowRepository,
    private val learnContentRepository: LearnContentRepository,
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val _recentIds = MutableStateFlow<List<String>>(emptyList())
    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    private val _randomTip = MutableStateFlow<GitTip>(learnContentRepository.tips.random())
    private val _commandOfTheDay = MutableStateFlow<GitCommand?>(commandOfTheDay(commandRepository))

    val uiState: StateFlow<HomeUiState> = combine(
        _recentIds,
        _favoriteIds,
        _randomTip,
        _commandOfTheDay,
    ) { recentIds, favoriteIds, tip, cotd ->
        HomeUiState(
            recentCommands = recentIds.mapNotNull { commandRepository.byId(it) }.take(MAX_HOME_RECENTS),
            favoriteCommandIds = favoriteIds,
            commandOfTheDay = cotd,
            randomTip = tip,
            totalCommands = commandRepository.size,
            totalConcepts = conceptRepository.all.size,
            totalWorkflows = workflowRepository.workflows.size,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(
            randomTip = learnContentRepository.tips.random(),
            commandOfTheDay = commandOfTheDay(commandRepository),
            totalCommands = commandRepository.size,
        ),
    )

    init {
        viewModelScope.launch {
            combine(
                preferencesRepository.recentCommandIds,
                preferencesRepository.favoriteCommandIds,
            ) { recents, favorites ->
                recents to favorites
            }.collect { (recents, favorites) ->
                _recentIds.value = recents
                _favoriteIds.value = favorites
            }
        }
    }

    fun shuffleTip() {
        val tips = learnContentRepository.tips
        _randomTip.value = tips.random()
    }

    fun toggleFavorite(id: String) {
        val isFavorite = id in _favoriteIds.value
        viewModelScope.launch { preferencesRepository.setCommandFavorite(id, !isFavorite) }
    }

    fun recordCopied(id: String) {
        viewModelScope.launch { preferencesRepository.recordCommandCopied(id) }
    }

    fun recordViewed(id: String) {
        viewModelScope.launch { preferencesRepository.recordCommandViewed(id) }
    }

    companion object {
        /** How many recent commands the Home screen lists. */
        const val MAX_HOME_RECENTS = 5

        /**
         * Deterministic pick: the same command every day for everyone.
         * dayOfYear over catalog size stays stable and offline.
         */
        fun commandOfTheDay(repository: CommandRepository): GitCommand? {
            val all = repository.all
            if (all.isEmpty()) return null
            val index = LocalDate.now().dayOfYear % all.size
            return all[index]
        }
    }
}
