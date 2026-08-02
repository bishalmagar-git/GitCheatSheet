package com.gitcheatsheet.app.domain.model

import androidx.compose.runtime.Immutable

/**
 * Git Cheat Sheet — Learning content models.
 *
 * Every extra feature (quiz, flashcards, interview prep, tips, errors,
 * aliases, shortcuts, comparisons) is driven by these small immutable
 * models. None of them require persistence: they are compiled into the
 * binary and loaded instantly.
 */

/** A short, punchy piece of Git wisdom shown on the Home screen. */
@Immutable
data class GitTip(
    val id: String,
    val text: String,
)

/** One multiple-choice quiz question. */
@Immutable
data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String,
)

/** A question a Git interviewer might ask, with a model answer. */
@Immutable
data class InterviewQuestion(
    val id: String,
    val question: String,
    val answer: String,
    val topic: String,
    val difficulty: Difficulty,
)

/** A common Git error message with cause and fix. */
@Immutable
data class CommonError(
    val id: String,
    val title: String,
    val message: String,
    val cause: String,
    val solution: String,
)

/** A ready-to-use `git config` alias. */
@Immutable
data class GitAlias(
    val id: String,
    val name: String,
    val command: String,
    val description: String,
)

/** A terminal/shell shortcut that makes Git work faster. */
@Immutable
data class ShellShortcut(
    val id: String,
    val keys: String,
    val action: String,
    val description: String,
)

/**
 * One row of a two-way comparison (Merge vs Rebase, Reset vs Revert…).
 * [left] and [right] describe each option for a shared criterion.
 */
@Immutable
data class ComparisonRow(
    val criterion: String,
    val left: String,
    val right: String,
)

/**
 * A full two-way comparison, with an interactive decision helper that walks
 * the user through the right choice.
 */
@Immutable
data class Comparison(
    val id: String,
    val title: String,
    val subtitle: String,
    val rows: List<ComparisonRow>,
    val chooseLeft: List<String>,
    val chooseRight: List<String>,
    val verdict: String,
)
