package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Cherry-pick commands.
 *
 * Cherry-picking copies the changes of a commit onto the current branch,
 * creating a new commit with different lineage.
 */
object CherryPickCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "cherry-pick",
            name = "git cherry-pick <commit>",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Applies the changes of an existing commit onto the current branch as a new commit.",
            syntax = listOf("git cherry-pick 5c9e12a"),
            example = "Bring a fix from another branch",
            output = "[main 9d0e1f] Fix login redirect\n Date: Mon Jun 3 10:00:00 2024 +0000\n 1 file changed, 4 insertions(+)",
        ),
        GitCommand(
            id = "cherry-pick-range",
            name = "git cherry-pick <range>",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Cherry-picks every commit in a range, oldest first.",
            syntax = listOf("git cherry-pick main..feature/login", "git cherry-pick 4c5d6e..8d3f2b"),
            example = "Port a series of commits",
            output = "[main 3f2a5b] Add OAuth login\n[main 7e1c9d2] Fix token refresh",
        ),
        GitCommand(
            id = "cherry-pick-no-commit",
            name = "git cherry-pick --no-commit",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Applies the changes without committing, leaving them staged for review.",
            syntax = listOf("git cherry-pick -n 5c9e12a"),
            example = "Pick a fix but commit it yourself",
            output = "(changes staged, no commit created)",
        ),
        GitCommand(
            id = "cherry-pick-edit",
            name = "git cherry-pick --edit",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Opens the editor to rewrite the message of the picked commit.",
            syntax = listOf("git cherry-pick -e 5c9e12a"),
            example = "Pick a commit with a new message",
            output = "(opens editor)",
        ),
        GitCommand(
            id = "cherry-pick-x",
            name = "git cherry-pick -x",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.ADVANCED,
            summary = "Adds '(cherry picked from commit ...)' to the message for traceability.",
            syntax = listOf("git cherry-pick -x 5c9e12a"),
            example = "Record where the change came from",
            output = "[main 9d0e1f] Fix login redirect\n Date: ...\n (cherry picked from commit 5c9e12a)",
        ),
        GitCommand(
            id = "cherry-pick-continue",
            name = "git cherry-pick --continue",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Resumes a cherry-pick after resolving conflicts.",
            syntax = listOf("git cherry-pick --continue"),
            example = "Finish the pick after fixing conflicts",
            output = "[main 9d0e1f] Fix login redirect",
        ),
        GitCommand(
            id = "cherry-pick-abort",
            name = "git cherry-pick --abort",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Cancels an in-progress cherry-pick and restores the previous state.",
            syntax = listOf("git cherry-pick --abort"),
            example = "Back out of a problematic pick",
            output = "(state restored)",
        ),
        GitCommand(
            id = "cherry-pick-skip",
            name = "git cherry-pick --skip",
            category = CommandCategory.CHERRY_PICK,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Skips the current commit during a multi-commit cherry-pick, without committing it.",
            syntax = listOf("git cherry-pick --skip"),
            example = "Skip a conflicting commit in a range",
            output = "(moving on to next commit)",
        ),
    )
}
