package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Pull commands.
 *
 * git pull is git fetch followed by a merge (or rebase). These commands
 * control how incoming changes are integrated.
 */
object PullCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "pull",
            name = "git pull",
            category = CommandCategory.PULL,
            difficulty = Difficulty.BEGINNER,
            summary = "Fetches from the upstream and merges the remote branch into the current branch.",
            syntax = listOf("git pull"),
            example = "Get the latest changes from origin/main",
            output = "Updating 5c9e12a..8d3f2b\nFast-forward\n src/index.ts | 4 ++++\n 1 file changed, 4 insertions(+)",
        ),
        GitCommand(
            id = "pull-branch",
            name = "git pull origin <branch>",
            category = CommandCategory.PULL,
            difficulty = Difficulty.BEGINNER,
            summary = "Fetches and merges a specific remote branch, even without a tracking configuration.",
            syntax = listOf("git pull origin feature/login"),
            example = "Pull a colleague's branch directly",
            output = "Updating 8d3f2b..4c5d6e\nFast-forward",
        ),
        GitCommand(
            id = "pull-rebase",
            name = "git pull --rebase",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches then rebases local commits on top of the remote ones, keeping history linear.",
            syntax = listOf("git pull --rebase"),
            example = "Pull with a linear, non-merge history",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
        GitCommand(
            id = "pull-ff-only",
            name = "git pull --ff-only",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches and updates only when a fast-forward is possible; fails otherwise instead of merging.",
            syntax = listOf("git pull --ff-only"),
            example = "Update without ever creating a merge commit",
            output = "fatal: Not possible to fast-forward, aborting.",
        ),
        GitCommand(
            id = "pull-autostash",
            name = "git pull --autostash",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stashes local uncommitted changes before pulling and reapplies them afterwards.",
            syntax = listOf("git pull --autostash"),
            example = "Pull with a dirty working tree",
            output = "Created autostash: 8f2c1ab\nApplied autostash.",
        ),
        GitCommand(
            id = "pull-squash",
            name = "git pull --squash",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches and applies remote changes as a single working-tree change without committing.",
            syntax = listOf("git pull --squash origin main"),
            example = "Inspect remote changes before committing them",
            output = "Squash commit -- not updating HEAD\nAutomatic merge went well; stopped before committing as requested",
        ),
        GitCommand(
            id = "pull-no-ff",
            name = "git pull --no-ff",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches and merges, always recording a merge commit even when a fast-forward was possible.",
            syntax = listOf("git pull --no-ff origin main"),
            example = "Always keep an explicit merge commit on pull",
            output = "Merge made by the 'ort' strategy.",
        ),
        GitCommand(
            id = "pull-unrelated",
            name = "git pull --allow-unrelated-histories",
            category = CommandCategory.PULL,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Pulls when the two histories have no common ancestor — typically after combining two repos.",
            syntax = listOf("git pull origin main --allow-unrelated-histories"),
            example = "Merge two independent repositories",
            output = "Merge made by the 'ort' strategy.",
        ),
    )
}
