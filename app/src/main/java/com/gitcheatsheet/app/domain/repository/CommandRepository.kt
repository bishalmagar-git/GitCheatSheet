package com.gitcheatsheet.app.domain.repository

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Command repository contract.
 *
 * Single source of truth for the command catalog. The interface keeps the
 * presentation layer decoupled from where commands live (compiled Kotlin
 * objects, JSON assets, or a database — today it's in-memory objects).
 */
interface CommandRepository {

    /** All commands, sorted by category then by insertion order. */
    val all: List<GitCommand>

    /** Commands grouped by category, in display order. */
    val grouped: List<Pair<CommandCategory, List<GitCommand>>>

    /** A single command by [id], or null when unknown. */
    fun byId(id: String): GitCommand?

    /** Total number of commands in the catalog. */
    val size: Int
}
