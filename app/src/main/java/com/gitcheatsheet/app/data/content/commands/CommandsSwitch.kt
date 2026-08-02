package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Switch commands.
 *
 * git switch is the focused, modern replacement for checkout when it
 * comes to switching branches. It cannot silently discard file changes.
 */
object SwitchCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "switch",
            name = "git switch <branch>",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.BEGINNER,
            summary = "Switches to an existing branch.",
            syntax = listOf("git switch feature/login"),
            example = "Move to the feature branch",
            output = "Switched to branch 'feature/login'\nYour branch is up to date with 'origin/feature/login'.",
        ),
        GitCommand(
            id = "switch-c",
            name = "git switch -c",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.BEGINNER,
            summary = "Creates a new branch and switches to it.",
            syntax = listOf("git switch -c feature/payments"),
            example = "Start a new branch for new work",
            output = "Switched to a new branch 'feature/payments'",
        ),
        GitCommand(
            id = "switch-detach",
            name = "git switch --detach",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Detaches HEAD to inspect a commit without creating a branch.",
            syntax = listOf("git switch --detach 4c5d6e"),
            example = "Inspect an old commit",
            output = "HEAD is now at 4c5d6e Add payment module",
        ),
        GitCommand(
            id = "switch-previous",
            name = "git switch -",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Switches back to the previously checked-out branch.",
            syntax = listOf("git switch -"),
            example = "Bounce between two branches",
            output = "Switched to branch 'main'\nYour branch is up to date with 'origin/main'.",
        ),
        GitCommand(
            id = "switch-track",
            name = "git switch --track",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Switches to a remote-tracking branch, creating a local branch that tracks it.",
            syntax = listOf("git switch --track origin/feature/login"),
            example = "Pull down a remote branch",
            output = "Branch 'feature/login' set up to track remote branch 'feature/login' from 'origin'.\nSwitched to a new branch 'feature/login'",
        ),
        GitCommand(
            id = "switch-force-create",
            name = "git switch -C",
            category = CommandCategory.SWITCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Creates or resets a branch and switches to it, discarding its previous tip.",
            syntax = listOf("git switch -C feature/redo"),
            example = "Recreate a branch from scratch",
            output = "Switched to and reset branch 'feature/redo'",
        ),
    )
}
