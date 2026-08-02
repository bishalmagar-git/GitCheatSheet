package com.gitcheatsheet.app.features.learn.quiz

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.domain.model.QuizQuestion
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — Quiz UI state.
 */
data class QuizUiState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswer: Int? = null,
    val correctCount: Int = 0,
    val finished: Boolean = false,
) {
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val totalQuestions: Int get() = questions.size
}

/**
 * Git Cheat Sheet — Quiz ViewModel.
 *
 * Runs a single-pass quiz: questions are shuffled once, each question
 * is answered exactly once (first tap locks the choice), and the final
 * screen shows the score with a restart option.
 */
class QuizViewModel(
    learnContentRepository: LearnContentRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        QuizUiState(questions = learnContentRepository.quizQuestions.shuffled()),
    )
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    /** Locks the answer on the first selection; counts it if correct. */
    fun selectAnswer(index: Int) {
        val state = _uiState.value
        if (state.finished || state.selectedAnswer != null) return
        val question = state.currentQuestion ?: return
        _uiState.value = state.copy(
            selectedAnswer = index,
            correctCount = state.correctCount + if (index == question.answerIndex) 1 else 0,
        )
    }

    fun next() {
        val state = _uiState.value
        if (state.selectedAnswer == null) return
        if (state.currentIndex >= state.questions.lastIndex) {
            _uiState.value = state.copy(finished = true)
        } else {
            _uiState.value = state.copy(
                currentIndex = state.currentIndex + 1,
                selectedAnswer = null,
            )
        }
    }

    fun restart() {
        _uiState.value = QuizUiState(questions = _uiState.value.questions.shuffled())
    }
}
