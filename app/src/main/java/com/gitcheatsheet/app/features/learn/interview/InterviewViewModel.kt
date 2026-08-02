package com.gitcheatsheet.app.features.learn.interview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.domain.model.InterviewQuestion
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

/**
 * Git Cheat Sheet — Interview UI state.
 */
data class InterviewUiState(
    val questions: List<InterviewQuestion> = emptyList(),
    val expandedIds: Set<String> = emptySet(),
)

/**
 * Git Cheat Sheet — Interview ViewModel.
 *
 * Question/answer cards with expandable model answers.
 */
class InterviewViewModel(
    learnContentRepository: LearnContentRepository,
) : ViewModel() {

    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<InterviewUiState> = combine(
        MutableStateFlow(learnContentRepository.interviewQuestions),
        _expandedIds,
    ) { questions, expandedIds ->
        InterviewUiState(questions = questions, expandedIds = expandedIds)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = InterviewUiState(),
    )

    fun toggleExpanded(id: String) {
        _expandedIds.value = if (id in _expandedIds.value) {
            _expandedIds.value - id
        } else {
            _expandedIds.value + id
        }
    }
}
