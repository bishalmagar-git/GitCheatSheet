package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Checkout commands.
 *
 * The classic Swiss-army knife: switching branches, creating branches,
 * detaching HEAD and discarding file changes. Prefer git switch and
 * git restore for the focused alternatives.
 */
object CheckoutCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "checkout-branch",
            name = "git checkout <branch>",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.BEGINNER,
            summary = "Switches to an existing branch, updating the working tree to match.",
            syntax = listOf("git checkout feature/login"),
            example = "Move to the feature branch",
            output = "Switched to branch 'feature/login'\nYour branch is up to date with 'origin/feature/login'.",
        ),
        GitCommand(
            id = "checkout-b",
            name = "git checkout -b",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.BEGINNER,
            summary = "Creates a new branch and switches to it in one step.",
            syntax = listOf("git checkout -b feature/payments"),
            example = "Start work on a new branch",
            output = "Switched to a new branch 'feature/payments'",
        ),
        GitCommand(
            id = "checkout-commit",
            name = "git checkout <commit>",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks out a specific commit, leaving HEAD detached.",
            syntax = listOf("git checkout 4c5d6e"),
            example = "Inspect the repo at an old commit",
            output = "Note: switching to '4c5d6e'.\nYou are in 'detached HEAD' state.",
        ),
        GitCommand(
            id = "checkout-file",
            name = "git checkout -- <file>",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.BEGINNER,
            summary = "Discards working-tree changes to a file, restoring it from the index.",
            syntax = listOf("git checkout -- src/index.ts"),
            example = "Revert a broken edit",
            output = "(working tree file restored)",
        ),
        GitCommand(
            id = "checkout-all",
            name = "git checkout -- .",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Discards all unstaged working-tree changes.",
            syntax = listOf("git checkout -- ."),
            example = "Throw away all uncommitted edits",
            output = "(working tree restored)",
        ),
        GitCommand(
            id = "checkout-ours",
            name = "git checkout --ours <file>",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "During a conflict, keeps the current branch's version of a file.",
            syntax = listOf("git checkout --ours src/index.ts"),
            example = "Resolve conflict in favor of our side",
            output = "Updated 1 path from the index",
        ),
        GitCommand(
            id = "checkout-theirs",
            name = "git checkout --theirs <file>",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "During a conflict, keeps the incoming branch's version of a file.",
            syntax = listOf("git checkout --theirs src/index.ts"),
            example = "Resolve conflict in favor of their side",
            output = "Updated 1 path from the index",
        ),
        GitCommand(
            id = "checkout-track",
            name = "git checkout --track",
            category = CommandCategory.CHECKOUT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks out a remote-tracking branch and sets up tracking automatically.",
            syntax = listOf("git checkout --track origin/feature/login"),
            example = "Check out a remote branch locally",
            output = "Branch 'feature/login' set up to track remote branch 'feature/login' from 'origin'.\nSwitched to a new branch 'feature/login'",
        ),
    )
}
