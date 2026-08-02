package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Worktree commands.
 *
 * git worktree lets you check out multiple branches side by side in
 * separate directories, sharing one repository.
 */
object WorktreeCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "worktree-add",
            name = "git worktree add",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks out a branch into a new directory without disturbing your current one.",
            syntax = listOf("git worktree add ../hotfix hotfix/1.4"),
            example = "Work on a hotfix while keeping main checked out",
            output = "Preparing worktree (new branch 'hotfix/1.4')\nHEAD is now at 5c9e12a Fix login redirect",
        ),
        GitCommand(
            id = "worktree-add-branch",
            name = "git worktree add -b",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Creates a new branch in a new worktree in one step.",
            syntax = listOf("git worktree add -b feature/payments ../payments"),
            example = "Start fresh feature work in its own folder",
            output = "Preparing worktree (new branch 'feature/payments')\nHEAD is now at 5c9e12a",
        ),
        GitCommand(
            id = "worktree-list",
            name = "git worktree list",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists all worktrees, their branches and locations.",
            syntax = listOf("git worktree list"),
            example = "Where is everything checked out?",
            output = "/project             5c9e12a [main]\n/project-../hotfix   4c5d6e [hotfix/1.4]\n/project-../payments 8d3f2b [feature/payments]",
        ),
        GitCommand(
            id = "worktree-remove",
            name = "git worktree remove",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Removes a worktree; use --force when it has uncommitted changes.",
            syntax = listOf("git worktree remove ../hotfix"),
            example = "Clean up a finished worktree",
            output = "(worktree removed)",
        ),
        GitCommand(
            id = "worktree-prune",
            name = "git worktree prune",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.ADVANCED,
            summary = "Cleans up bookkeeping for worktrees whose directories were deleted externally.",
            syntax = listOf("git worktree prune"),
            example = "Remove stale worktree records",
            output = "(pruned)",
        ),
        GitCommand(
            id = "worktree-lock",
            name = "git worktree lock",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.ADVANCED,
            summary = "Locks a worktree to prevent it from being pruned, with a reason.",
            syntax = listOf("git worktree lock -m \"On network drive\" ../hotfix"),
            example = "Protect a worktree from pruning",
            output = "(locked)",
        ),
        GitCommand(
            id = "worktree-move",
            name = "git worktree move",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.ADVANCED,
            summary = "Moves a worktree to a new location.",
            syntax = listOf("git worktree move ../hotfix ../new-location"),
            example = "Relocate a worktree folder",
            output = "(moved)",
        ),
        GitCommand(
            id = "worktree-add-detach",
            name = "git worktree add --detach",
            category = CommandCategory.WORKTREE,
            difficulty = Difficulty.ADVANCED,
            summary = "Adds a worktree at a commit or tag without a branch, useful for review.",
            syntax = listOf("git worktree add --detach ../review v1.4.0"),
            example = "Check out a tag for review in a separate folder",
            output = "Preparing worktree (detached HEAD)\nHEAD is now at 5c9e12a",
        ),
    )
}
