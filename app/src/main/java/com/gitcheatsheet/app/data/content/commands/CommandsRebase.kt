package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Rebase commands.
 *
 * Rebasing replays commits onto a new base, rewriting history. These
 * commands control the replay, the interactive editor and recovery.
 */
object RebaseCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "rebase",
            name = "git rebase <branch>",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Replays the current branch's commits on top of another branch's tip.",
            syntax = listOf("git rebase main"),
            example = "Rebase your feature onto latest main",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
        GitCommand(
            id = "rebase-interactive",
            name = "git rebase -i HEAD~n",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Opens the interactive todo list to reword, squash, reorder or drop the last n commits.",
            syntax = listOf("git rebase -i HEAD~3"),
            example = "Squash the last three commits",
            output = "(opens interactive editor)",
        ),
        GitCommand(
            id = "rebase-root",
            name = "git rebase -i --root",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Runs the interactive rebase across the entire history, all the way to the root commit.",
            syntax = listOf("git rebase -i --root"),
            example = "Edit or squash even the very first commit",
            output = "(opens interactive editor)",
        ),
        GitCommand(
            id = "rebase-onto",
            name = "git rebase --onto",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Replays commits onto a different base, letting you transplant a branch entirely.",
            syntax = listOf("git rebase --onto main 4c5d6e feature/login"),
            example = "Move feature/login from an old base to main",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
        GitCommand(
            id = "rebase-abort",
            name = "git rebase --abort",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Cancels the rebase and restores the branch to its pre-rebase state.",
            syntax = listOf("git rebase --abort"),
            example = "Give up on a tangled rebase",
            output = "(rebase cancelled, branch restored)",
        ),
        GitCommand(
            id = "rebase-continue",
            name = "git rebase --continue",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Resumes the rebase after conflicts were resolved.",
            syntax = listOf("git rebase --continue"),
            example = "Continue after fixing conflicts",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
        GitCommand(
            id = "rebase-skip",
            name = "git rebase --skip",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Skips the current conflicting commit entirely and continues the rebase.",
            syntax = listOf("git rebase --skip"),
            example = "Drop the commit causing trouble",
            output = "(commit skipped, rebase continues)",
        ),
        GitCommand(
            id = "rebase-autostash",
            name = "git rebase --autostash",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stashes uncommitted changes before rebasing and reapplies them afterwards.",
            syntax = listOf("git rebase --autostash main"),
            example = "Rebase with a dirty working tree",
            output = "Created autostash: 8f2c1ab\nApplied autostash.",
        ),
        GitCommand(
            id = "rebase-autosquash",
            name = "git rebase --autosquash",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Automatically folds fixup!/squash! commits into their targets during an interactive rebase.",
            syntax = listOf("git rebase -i --autosquash HEAD~5"),
            example = "Squash all your fixup commits automatically",
            output = "(fixups folded in)",
        ),
        GitCommand(
            id = "rebase-rebase-merges",
            name = "git rebase --rebase-merges",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Preserves merge commits (and their topology) while rebasing, instead of flattening them.",
            syntax = listOf("git rebase --rebase-merges main"),
            example = "Rebase a branch that contains merges",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
        GitCommand(
            id = "rebase-exec",
            name = "git rebase --exec",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Runs a command after every replayed commit — perfect for running tests during rebase.",
            syntax = listOf("git rebase -i --exec \"npm test\" HEAD~5"),
            example = "Test each commit as it is replayed",
            output = "Executing: npm test\n...",
        ),
        GitCommand(
            id = "rebase-update-refs",
            name = "git rebase --update-refs",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Moves other branches that pointed at the replayed commits, keeping your refs consistent.",
            syntax = listOf("git rebase -i --update-refs HEAD~10"),
            example = "Rebase and keep dependent branches in sync",
            output = "Updated the following refs with a rebase:\n  refs/heads/feature/login",
        ),
        GitCommand(
            id = "rebase-whitespace",
            name = "git rebase --whitespace",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.ADVANCED,
            summary = "Controls how whitespace errors in the replayed patches are handled.",
            syntax = listOf("git rebase --whitespace=fix main"),
            example = "Automatically fix whitespace while rebasing",
            output = "(whitespace fixed)",
        ),
        GitCommand(
            id = "rebase-upstream-branch",
            name = "git rebase <upstream> <branch>",
            category = CommandCategory.REBASE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks out the given branch and rebases it onto the upstream in one command.",
            syntax = listOf("git rebase main feature/login"),
            example = "Rebase a branch without switching to it first",
            output = "Successfully rebased and updated refs/heads/feature/login.",
        ),
    )
}
