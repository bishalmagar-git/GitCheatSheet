package com.gitcheatsheet.app.features.learn.flashcards

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Flashcards UI state.
 */
data class FlashcardsUiState(
    val deck: List<GitConcept> = emptyList(),
    val currentIndex: Int = 0,
    val showAnswer: Boolean = false,
) {
    val currentCard: GitConcept? get() = deck.getOrNull(currentIndex)
    val totalCards: Int get() = deck.size
}

/**
 * Git Cheat Sheet — Flashcards ViewModel.
 *
 * The concept catalog as a shuffleable, flip-and-swipe deck. The answer
 * side shows the definition, analogy and key details.
 */
class FlashcardsViewModel(
    conceptRepository: ConceptRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        FlashcardsUiState(deck = conceptRepository.all.shuffled()),
    )
    val uiState: StateFlow<FlashcardsUiState> = _uiState.asStateFlow()

    fun flip() {
        _uiState.value = _uiState.value.copy(showAnswer = !_uiState.value.showAnswer)
    }

    fun next() {
        val state = _uiState.value
        _uiState.value = state.copy(
            currentIndex = (state.currentIndex + 1).coerceAtMost(state.deck.lastIndex),
            showAnswer = false,
        )
    }

    fun previous() {
        val state = _uiState.value
        _uiState.value = state.copy(
            currentIndex = (state.currentIndex - 1).coerceAtLeast(0),
            showAnswer = false,
        )
    }

    fun shuffle() {
        _uiState.value = FlashcardsUiState(deck = _uiState.value.deck.shuffled())
    }
}
