package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Restore commands.
 *
 * git restore is the modern, focused way to undo changes to files and
 * the index, without moving branch pointers.
 */
object RestoreCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "restore",
            name = "git restore <file>",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.BEGINNER,
            summary = "Discards working-tree changes to a file, restoring it from the index.",
            syntax = listOf("git restore src/index.ts"),
            example = "Revert accidental edits",
            output = "(working tree restored)",
        ),
        GitCommand(
            id = "restore-staged",
            name = "git restore --staged",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.BEGINNER,
            summary = "Unstages a file, keeping its working-tree changes — the modern git reset <file>.",
            syntax = listOf("git restore --staged src/index.ts"),
            example = "Unstage a file but keep edits",
            output = "(index restored)",
        ),
        GitCommand(
            id = "restore-source",
            name = "git restore --source",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Restores a file from a specific commit, branch or tag.",
            syntax = listOf("git restore --source=HEAD~2 src/index.ts", "git restore -s 4c5d6e README.md"),
            example = "Bring back a file from two commits ago",
            output = "(file restored from source)",
        ),
        GitCommand(
            id = "restore-all",
            name = "git restore .",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Discards all working-tree changes in the current directory.",
            syntax = listOf("git restore ."),
            example = "Revert every uncommitted edit",
            output = "(working tree restored)",
        ),
        GitCommand(
            id = "restore-worktree",
            name = "git restore --worktree",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Restores the working tree from the index while leaving the index untouched.",
            syntax = listOf("git restore --worktree src/index.ts"),
            example = "Discard edits without unstaging",
            output = "(working tree restored)",
        ),
        GitCommand(
            id = "restore-patch",
            name = "git restore --patch",
            category = CommandCategory.RESTORE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Interactively selects which hunks of a file to restore.",
            syntax = listOf("git restore -p src/index.ts"),
            example = "Keep some edits, revert others",
            output = "(interactive hunk prompt)",
        ),
    )
}
