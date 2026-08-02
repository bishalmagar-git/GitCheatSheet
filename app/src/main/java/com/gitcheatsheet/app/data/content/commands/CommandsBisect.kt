package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Bisect commands.
 *
 * git bisect runs a binary search over history to find the exact commit
 * that introduced a bug.
 */
object BisectCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "bisect-start",
            name = "git bisect start",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Begins a bisect session; the current commit is the 'bad' endpoint by default.",
            syntax = listOf("git bisect start", "git bisect start <bad> <good>"),
            example = "Start hunting a regression",
            output = "status: waiting for both good and bad commits",
        ),
        GitCommand(
            id = "bisect-bad",
            name = "git bisect bad",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Marks the current commit (or a given one) as containing the bug.",
            syntax = listOf("git bisect bad", "git bisect bad 8d3f2b"),
            example = "Mark this commit as broken",
            output = "Bisecting: 6 revisions left to test after this (roughly 3 steps)",
        ),
        GitCommand(
            id = "bisect-good",
            name = "git bisect good",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Marks the current commit (or a given one) as clean.",
            syntax = listOf("git bisect good", "git bisect good 4c5d6e"),
            example = "Mark this commit as working",
            output = "Bisecting: 3 revisions left to test after this (roughly 2 steps)",
        ),
        GitCommand(
            id = "bisect-skip",
            name = "git bisect skip",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Skips commits that cannot be tested, e.g. ones that fail to compile.",
            syntax = listOf("git bisect skip"),
            example = "Skip an untestable commit",
            output = "Bisecting: 2 revisions left to test after this",
        ),
        GitCommand(
            id = "bisect-reset",
            name = "git bisect reset",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Ends the session and checks out the original branch.",
            syntax = listOf("git bisect reset"),
            example = "Stop bisecting",
            output = "Previous HEAD position was 5c9e12a\nSwitched to branch 'main'",
        ),
        GitCommand(
            id = "bisect-run",
            name = "git bisect run",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.ADVANCED,
            summary = "Automates the hunt: runs a test command on every candidate commit.",
            syntax = listOf("git bisect run npm test", "git bisect run ./test.sh"),
            example = "Let a script find the culprit",
            output = "running ./test.sh\n...\n5c9e12a8b3f4c5d6e7f8a9b0c1d2e3f4a5b6c7d8 is the first bad commit",
        ),
        GitCommand(
            id = "bisect-visualize",
            name = "git bisect visualize",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.ADVANCED,
            summary = "Opens the remaining candidate range in gitk or your chosen tool.",
            syntax = listOf("git bisect visualize", "git bisect visualize --oneline"),
            example = "See the search space graphically",
            output = "(opens gitk)",
        ),
        GitCommand(
            id = "bisect-log",
            name = "git bisect log",
            category = CommandCategory.BISECT,
            difficulty = Difficulty.ADVANCED,
            summary = "Prints the session transcript — handy for replaying with git bisect replay.",
            syntax = listOf("git bisect log"),
            example = "Export the session state",
            output = "git bisect start\n# bad: [8d3f2b...] Add OAuth login\ngit bisect bad 8d3f2b\n# good: [4c5d6e...] Add payment module\ngit bisect good 4c5d6e",
        ),
    )
}
