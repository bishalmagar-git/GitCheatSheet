package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Reset commands.
 *
 * git reset moves the current branch pointer. Depending on the mode it
 * also touches the index and the working tree.
 */
object ResetCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "reset-soft",
            name = "git reset --soft",
            category = CommandCategory.RESET,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Moves HEAD to the given commit but keeps all changes staged — 'undo a commit, keep the work'.",
            syntax = listOf("git reset --soft HEAD~1"),
            example = "Un-commit but keep changes staged",
            output = "(HEAD moved; changes remain staged)",
        ),
        GitCommand(
            id = "reset-mixed",
            name = "git reset --mixed",
            category = CommandCategory.RESET,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "The default: moves HEAD and unstages changes, but keeps them in the working tree.",
            syntax = listOf("git reset HEAD~1", "git reset --mixed HEAD~1"),
            example = "Un-commit and unstage, keep file edits",
            output = "Unstaged changes after reset:\nM  src/index.ts",
        ),
        GitCommand(
            id = "reset-hard",
            name = "git reset --hard",
            category = CommandCategory.RESET,
            difficulty = Difficulty.ADVANCED,
            summary = "Moves HEAD and discards all changes in index and working tree — destructive.",
            syntax = listOf("git reset --hard HEAD~1", "git reset --hard origin/main"),
            example = "Throw away local changes and match origin",
            output = "HEAD is now at 4c5d6e Add payment module",
        ),
        GitCommand(
            id = "reset-file",
            name = "git reset <file>",
            category = CommandCategory.RESET,
            difficulty = Difficulty.BEGINNER,
            summary = "Unstages a file, keeping its working-tree changes.",
            syntax = listOf("git reset src/index.ts"),
            example = "Remove a file from the index",
            output = "Unstaged changes after reset:\nM  src/index.ts",
        ),
        GitCommand(
            id = "reset-head",
            name = "git reset HEAD",
            category = CommandCategory.RESET,
            difficulty = Difficulty.BEGINNER,
            summary = "Unstages everything, keeping all working-tree edits — the classic 'undo git add'.",
            syntax = listOf("git reset HEAD"),
            example = "Undo staging everything",
            output = "Unstaged changes after reset:\nM  src/index.ts\nA  README.md",
        ),
        GitCommand(
            id = "reset-merge",
            name = "git reset --merge",
            category = CommandCategory.RESET,
            difficulty = Difficulty.ADVANCED,
            summary = "Resets during a merge without losing unstaged changes; allows reverting the merge result.",
            syntax = listOf("git reset --merge"),
            example = "Abort a merge but keep clean working-tree edits",
            output = "(merge state reset)",
        ),
        GitCommand(
            id = "reset-keep",
            name = "git reset --keep",
            category = CommandCategory.RESET,
            difficulty = Difficulty.ADVANCED,
            summary = "Resets the branch and working tree only where files differ between HEAD and target.",
            syntax = listOf("git reset --keep HEAD~2"),
            example = "Reset without touching unrelated local edits",
            output = "(working tree kept where untouched)",
        ),
        GitCommand(
            id = "reset-origin",
            name = "git reset --hard origin/<branch>",
            category = CommandCategory.RESET,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Discards local commits and changes, matching the local branch to the remote one.",
            syntax = listOf("git fetch origin && git reset --hard origin/main"),
            example = "Revert local main to match the remote",
            output = "HEAD is now at 5c9e12a Fix login redirect",
        ),
        GitCommand(
            id = "reset-commit",
            name = "git reset <commit>",
            category = CommandCategory.RESET,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Moves the branch to an arbitrary commit, defaulting to --mixed semantics.",
            syntax = listOf("git reset 4c5d6e"),
            example = "Point the branch at an older commit",
            output = "Unstaged changes after reset:\nM  src/index.ts",
        ),
    )
}
