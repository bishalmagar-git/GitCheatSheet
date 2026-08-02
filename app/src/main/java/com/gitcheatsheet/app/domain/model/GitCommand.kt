package com.gitcheatsheet.app.domain.model

import androidx.compose.runtime.Immutable

/**
 * Git Cheat Sheet — Git command.
 *
 * The atomic unit of the Commands feature. Instances are immutable and
 * created once at compile time from the content catalog, so lists can be
 * shared safely and recycled cheaply in LazyColumns.
 *
 * @property id stable identifier used for favorites, history and navigation
 * @property name the command as the user types it, e.g. "git status --short"
 * @property category functional group the command belongs to
 * @property difficulty learning effort required to understand the command
 * @property summary one-to-two sentence description shown on the card
 * @property syntax the exact invocations, usually with placeholders
 * @property example realistic usage including context
 * @property output sample terminal output the command produces, if any
 */
@Immutable
data class GitCommand(
    val id: String,
    val name: String,
    val category: CommandCategory,
    val difficulty: Difficulty,
    val summary: String,
    val syntax: List<String>,
    val example: String? = null,
    val output: String? = null,
)
