package com.gitcheatsheet.app.domain.repository

import com.gitcheatsheet.app.domain.model.GitConcept

/**
 * Git Cheat Sheet — Concept repository contract.
 *
 * Provides the Git Basics catalog and the flashcard deck (which reuses the
 * same concept data: term → definition).
 */
interface ConceptRepository {

    /** All concepts in reading order. */
    val all: List<GitConcept>

    /** A single concept by [id], or null when unknown. */
    fun byId(id: String): GitConcept?
}
