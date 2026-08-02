package com.gitcheatsheet.app.domain.model

import androidx.compose.runtime.Immutable

/**
 * Git Cheat Sheet — Git concept.
 *
 * A fundamental idea (Repository, HEAD, Rebase…) explained for humans:
 * a plain definition, a real-world analogy, practical notes, mistakes to
 * avoid and related concepts. Concepts power the Git Basics screen and the
 * Flashcard deck.
 *
 * @property id stable identifier (also used for flashcards and favorites)
 * @property name the term, e.g. "Detached HEAD"
 * @property definition what it is, precisely
 * @property analogy every-day comparison that makes it click
 * @property notes the details worth remembering
 * @property commonMistakes traps that trip up beginners
 * @property example concrete illustration, if useful
 * @property relatedIds ids of concepts this one connects to
 */
@Immutable
data class GitConcept(
    val id: String,
    val name: String,
    val definition: String,
    val analogy: String? = null,
    val notes: List<String> = emptyList(),
    val commonMistakes: List<String> = emptyList(),
    val example: String? = null,
    val relatedIds: List<String> = emptyList(),
)
