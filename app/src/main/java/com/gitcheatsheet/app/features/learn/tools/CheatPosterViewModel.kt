package com.gitcheatsheet.app.features.learn.tools

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.repository.CommandRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Cheat Poster UI state.
 */
data class CheatPosterUiState(
    val commands: List<GitCommand> = emptyList(),
)

/**
 * Git Cheat Sheet — Cheat Poster ViewModel.
 *
 * Picks the hand-curated essentials that belong on a one-screen cheat
 * poster: the commands every developer uses daily.
 */
class CheatPosterViewModel(
    commandRepository: CommandRepository,
) : ViewModel() {

    val uiState: StateFlow<CheatPosterUiState> = MutableStateFlow(
        CheatPosterUiState(
            commands = POSTER_IDS.mapNotNull { commandRepository.byId(it) },
        ),
    ).asStateFlow()

    companion object {
        /** The essentials, in poster order. */
        val POSTER_IDS = listOf(
            "init", "clone", "status", "add", "add-p",
            "commit", "commit-amend", "branch", "switch", "checkout-branch",
            "merge", "pull", "push", "push-upstream", "fetch",
            "log-oneline", "log-graph", "diff", "diff-staged", "stash",
            "rebase", "tag", "restore", "reset-hard",
        )
    }
}
