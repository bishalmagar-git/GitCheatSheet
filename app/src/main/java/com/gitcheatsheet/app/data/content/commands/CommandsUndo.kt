package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Undo commands.
 *
 * Safe ways to reverse history and clean up. git revert creates new
 * commits; git clean removes untracked clutter.
 */
object UndoCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "revert",
            name = "git revert <commit>",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Creates a new commit that undoes the changes of the given commit — history stays intact.",
            syntax = listOf("git revert 5c9e12a"),
            example = "Undo a commit without rewriting history",
            output = "[main 2f3a4b] Revert \"Fix login redirect\"\n 1 file changed, 4 deletions(-)",
        ),
        GitCommand(
            id = "revert-no-commit",
            name = "git revert --no-commit",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Applies the reverse changes without committing, for a custom commit afterwards.",
            syntax = listOf("git revert -n 5c9e12a"),
            example = "Reverse a commit, commit it your way",
            output = "(changes staged, no commit)",
        ),
        GitCommand(
            id = "revert-merge-parent",
            name = "git revert -m <parent>",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.ADVANCED,
            summary = "Reverts a merge commit, specifying which parent's side to keep.",
            syntax = listOf("git revert -m 1 7e1c9d2"),
            example = "Undo a merge, keeping main's side",
            output = "[main 3d4e5f] Revert \"Merge branch 'feature/login'\"",
        ),
        GitCommand(
            id = "revert-continue",
            name = "git revert --continue",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Resumes a revert that stopped on conflicts.",
            syntax = listOf("git revert --continue"),
            example = "Finish the revert after resolving conflicts",
            output = "[main 2f3a4b] Revert \"Fix login redirect\"",
        ),
        GitCommand(
            id = "revert-abort",
            name = "git revert --abort",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Cancels an in-progress revert.",
            syntax = listOf("git revert --abort"),
            example = "Back out of a revert",
            output = "(state restored)",
        ),
        GitCommand(
            id = "clean-dry-run",
            name = "git clean -n",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Dry-run: lists untracked files that git clean would delete.",
            syntax = listOf("git clean -n", "git clean -nd"),
            example = "Preview cleanup safely",
            output = "Would remove notes.txt\nWould remove tmp/",
        ),
        GitCommand(
            id = "clean-force",
            name = "git clean -fd",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Force-removes untracked files and directories.",
            syntax = listOf("git clean -fd"),
            example = "Remove all untracked clutter",
            output = "Removing notes.txt\nRemoving tmp/",
        ),
        GitCommand(
            id = "rm-cached-undo",
            name = "git rm --cached <file>",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Removes a file from the index without deleting it from disk — how to stop tracking a file.",
            syntax = listOf("git rm --cached config.local.json"),
            example = "Untrack a file, keep it locally",
            output = "rm 'config.local.json'",
        ),
        GitCommand(
            id = "reflog-basics",
            name = "git reflog",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows every move of HEAD — the safety net for undoing destructive commands.",
            syntax = listOf("git reflog"),
            example = "Find the commit before a bad reset",
            output = "5c9e12a HEAD@{0}: reset: moving to HEAD~1\n8d3f2b HEAD@{1}: commit: Update docs\n4c5d6e HEAD@{2}: commit: Add payment module",
        ),
        GitCommand(
            id = "fsck-lost-found",
            name = "git fsck --lost-found",
            category = CommandCategory.UNDO,
            difficulty = Difficulty.ADVANCED,
            summary = "Finds dangling commits — the rescue path for commits removed by reset or branch deletion.",
            syntax = listOf("git fsck --lost-found"),
            example = "Recover a commit that reset threw away",
            output = "Checking object directories: 100% (256/256), done.\ndangling commit 8d3f2b1c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8a",
        ),
    )
}
