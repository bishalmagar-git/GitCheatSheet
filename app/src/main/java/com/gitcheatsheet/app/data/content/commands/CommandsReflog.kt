package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Reflog commands.
 *
 * The reflog is Git's record of every time HEAD (and other refs) moved.
 * It is the ultimate undo safety net.
 */
object ReflogCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "reflog",
            name = "git reflog",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists every move of HEAD, newest first — even after branch deletion or reset.",
            syntax = listOf("git reflog"),
            example = "Find the commit before a destructive command",
            output = "5c9e12a HEAD@{0}: reset: moving to HEAD~1\n8d3f2b HEAD@{1}: commit: Update docs\n4c5d6e HEAD@{2}: commit: Add payment module\n1a2b3c HEAD@{3}: commit (initial): Initial commit",
        ),
        GitCommand(
            id = "reflog-show",
            name = "git reflog show <ref>",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows the reflog of a specific ref such as a branch.",
            syntax = listOf("git reflog show feature/login"),
            example = "Trace a branch's movements",
            output = "8d3f2b feature/login@{0}: checkout: moving from main to feature/login",
        ),
        GitCommand(
            id = "reflog-revision",
            name = "git reflog show HEAD@{n}",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Resolves where HEAD was n moves ago — usable anywhere a commit is expected.",
            syntax = listOf("git show HEAD@{2}", "git reset --hard HEAD@{1}"),
            example = "Jump back to the pre-reset state",
            output = "commit 8d3f2b...\nAuthor: Ada Lovelace <ada@example.com>",
        ),
        GitCommand(
            id = "reflog-expire",
            name = "git reflog expire",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.ADVANCED,
            summary = "Prunes old reflog entries past their expiry date.",
            syntax = listOf("git reflog expire --expire=30.days --all"),
            example = "Shorten the safety net window",
            output = "(entries expired)",
        ),
        GitCommand(
            id = "reflog-delete",
            name = "git reflog delete",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.ADVANCED,
            summary = "Deletes individual reflog entries — rarely needed, great for scrubbing.",
            syntax = listOf("git reflog delete HEAD@{2}"),
            example = "Remove a single reflog entry",
            output = "(entry deleted)",
        ),
        GitCommand(
            id = "reflog-date",
            name = "git reflog --date=iso",
            category = CommandCategory.REFLOG,
            difficulty = Difficulty.ADVANCED,
            summary = "Prints reflog timestamps in a machine-friendly format.",
            syntax = listOf("git reflog --date=iso", "git reflog --date=relative"),
            example = "See exactly when refs moved",
            output = "5c9e12a HEAD@{2024-06-03 10:00:00 +0000}: commit: Fix login redirect",
        ),
    )
}
