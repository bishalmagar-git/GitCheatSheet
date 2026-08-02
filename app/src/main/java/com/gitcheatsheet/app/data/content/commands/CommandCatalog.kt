package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Command catalog.
 *
 * The complete, hand-curated Git command reference. Commands are plain
 * immutable Kotlin objects grouped by category; the catalog is assembled
 * once at first access and never changes during the app's lifetime.
 *
 * The catalog currently holds over 290 commands — a superset of everything
 * a working developer reaches for daily, plus advanced plumbing.
 */
object CommandCatalog {

    /** All commands in category display order. */
    val all: List<GitCommand> = listOf(
        *GettingStartedCommands.commands.toTypedArray(),
        *ConfigurationCommands.commands.toTypedArray(),
        *StagingCommands.commands.toTypedArray(),
        *RepositoryCommands.commands.toTypedArray(),
        *BranchCommands.commands.toTypedArray(),
        *CommitCommands.commands.toTypedArray(),
        *MergeCommands.commands.toTypedArray(),
        *RemoteCommands.commands.toTypedArray(),
        *PushCommands.commands.toTypedArray(),
        *PullCommands.commands.toTypedArray(),
        *CloneCommands.commands.toTypedArray(),
        *FetchCommands.commands.toTypedArray(),
        *LogCommands.commands.toTypedArray(),
        *DiffCommands.commands.toTypedArray(),
        *ResetCommands.commands.toTypedArray(),
        *RestoreCommands.commands.toTypedArray(),
        *CheckoutCommands.commands.toTypedArray(),
        *SwitchCommands.commands.toTypedArray(),
        *CherryPickCommands.commands.toTypedArray(),
        *RebaseCommands.commands.toTypedArray(),
        *TagCommands.commands.toTypedArray(),
        *StashCommands.commands.toTypedArray(),
        *ConflictCommands.commands.toTypedArray(),
        *UndoCommands.commands.toTypedArray(),
        *AdvancedCommands.commands.toTypedArray(),
        *AliasCommands.commands.toTypedArray(),
        *SubmoduleCommands.commands.toTypedArray(),
        *WorktreeCommands.commands.toTypedArray(),
        *BisectCommands.commands.toTypedArray(),
        *ReflogCommands.commands.toTypedArray(),
    )

    /** Commands grouped by category in display order. */
    val grouped: List<Pair<CommandCategory, List<GitCommand>>> = all
        .groupBy { it.category }
        .toList()
        .sortedBy { it.first.ordinal }

    /** Index lookup for favorites and history. */
    private val byId: Map<String, GitCommand> = all.associateBy { it.id }
        .also { require(it.size == all.size) { "Duplicate command ids in catalog" } }

    fun byId(id: String): GitCommand? = byId[id]

    val size: Int get() = all.size
}
