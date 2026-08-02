package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Merge commands.
 *
 * Merging integrates divergent lines of history. These commands control
 * when, how and whether a merge happens.
 */
object MergeCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "merge",
            name = "git merge",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.BEGINNER,
            summary = "Integrates the given branch's history into the current branch, creating a merge commit if needed.",
            syntax = listOf("git merge <branch>", "git merge origin/main"),
            example = "Merge the login feature into main",
            output = "Merge made by the 'ort' strategy.\n 12 files changed, 204 insertions(+)",
        ),
        GitCommand(
            id = "merge-no-ff",
            name = "git merge --no-ff",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Forces a merge commit even when a fast-forward is possible, preserving the branch's existence.",
            syntax = listOf("git merge --no-ff feature/login"),
            example = "Keep a merge commit for a released feature",
            output = "Merge made by the 'ort' strategy.",
        ),
        GitCommand(
            id = "merge-ff-only",
            name = "git merge --ff-only",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Merges only when it can fast-forward; aborts with an error otherwise — safe for automation.",
            syntax = listOf("git merge --ff-only origin/main"),
            example = "Update main only if it fast-forwards cleanly",
            output = "Updating 5c9e12a..8d3f2b\nFast-forward",
        ),
        GitCommand(
            id = "merge-abort",
            name = "git merge --abort",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Cancels a merge in progress and restores the pre-merge state.",
            syntax = listOf("git merge --abort"),
            example = "Back out of a messy merge",
            output = "(working tree restored)",
        ),
        GitCommand(
            id = "merge-squash",
            name = "git merge --squash",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Applies the branch's changes as one set of staged changes, with no merge commit — you commit them.",
            syntax = listOf("git merge --squash feature/login"),
            example = "Fold a branch's history into a single change",
            output = "Squash commit -- not updating HEAD\nAutomatic merge went well; stopped before committing as requested",
        ),
        GitCommand(
            id = "merge-continue",
            name = "git merge --continue",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Resumes a merge after conflicts were resolved — commits and records the merge.",
            syntax = listOf("git merge --continue"),
            example = "Finish the merge after fixing conflicts",
            output = "[main 7e1c9d2] Merge branch 'feature/login'",
        ),
        GitCommand(
            id = "merge-no-commit",
            name = "git merge --no-commit",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Performs the merge but stops before committing, letting you inspect or amend the result.",
            syntax = listOf("git merge --no-commit feature/login"),
            example = "Merge but review before committing",
            output = "Automatic merge went well; stopped before committing as requested",
        ),
        GitCommand(
            id = "merge-log",
            name = "git merge --log",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Appends the merged branch's commit subjects to the merge commit message.",
            syntax = listOf("git merge --log feature/login"),
            example = "Document what the merge brings in",
            output = "Merge branch 'feature/login'\n\n* feature/login:\n  Add OAuth login\n  Fix token refresh",
        ),
        GitCommand(
            id = "merge-base",
            name = "git merge-base",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.ADVANCED,
            summary = "Finds the common ancestor of two commits — the point where their histories diverged.",
            syntax = listOf("git merge-base <a> <b>", "git merge-base main feature/login"),
            example = "When did main and the feature diverge?",
            output = "3f2a5b1c4d5e6f7a8b9c0d1e2f3a4b5c6d7e8f9a",
        ),
        GitCommand(
            id = "merge-ours",
            name = "git merge --ours",
            category = CommandCategory.MERGE,
            difficulty = Difficulty.ADVANCED,
            summary = "Resolves a conflict by keeping the current branch's version for conflicted files.",
            syntax = listOf("git checkout --ours <file>", "git merge -X ours <branch>"),
            example = "During a conflict, keep our version of a file",
            output = "(conflict resolved)",
        ),
    )
}
