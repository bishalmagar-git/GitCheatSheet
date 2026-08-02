package com.gitcheatsheet.app.features.learn.tips

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.GitTip
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Tips UI state.
 */
data class TipsUiState(
    val tips: List<GitTip> = emptyList(),
)

/**
 * Git Cheat Sheet — Tips ViewModel.
 *
 * Simply exposes the tip catalog; the screen pages through it.
 */
class TipsViewModel(
    learnContentRepository: LearnContentRepository,
) : ViewModel() {

    val uiState: StateFlow<TipsUiState> = MutableStateFlow(
        TipsUiState(tips = learnContentRepository.tips),
    ).asStateFlow()
}
