package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Log commands.
 *
 * git log is the history explorer: filtering, formatting and visualizing
 * commits in every shape imaginable.
 */
object LogCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "log",
            name = "git log",
            category = CommandCategory.LOG,
            difficulty = Difficulty.BEGINNER,
            summary = "Lists commits in reverse chronological order with full details.",
            syntax = listOf("git log"),
            example = "Browse the full history",
            output = "commit 5c9e12a8b3f4c5d6e7f8a9b0c1d2e3f4a5b6c7d8\nAuthor: Ada Lovelace <ada@example.com>\nDate:   Mon Jun 3 10:00:00 2024 +0000\n\n    Fix login redirect",
        ),
        GitCommand(
            id = "log-oneline",
            name = "git log --oneline",
            category = CommandCategory.LOG,
            difficulty = Difficulty.BEGINNER,
            summary = "One line per commit: short hash plus subject. The daily driver of history browsing.",
            syntax = listOf("git log --oneline", "git log --oneline -10"),
            example = "A compact history view",
            output = "5c9e12a Fix login redirect\n8d3f2b Update docs\n4c5d6e Add payment module",
        ),
        GitCommand(
            id = "log-n",
            name = "git log -n",
            category = CommandCategory.LOG,
            difficulty = Difficulty.BEGINNER,
            summary = "Limits the listing to the most recent N commits.",
            syntax = listOf("git log -n 5", "git log -5"),
            example = "Show only the last five commits",
            output = "5c9e12a Fix login redirect\n8d3f2b Update docs\n4c5d6e Add payment module\n1a2b3c Initial commit",
        ),
        GitCommand(
            id = "log-graph",
            name = "git log --graph",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Renders an ASCII graph of branching and merging, great with --oneline --all.",
            syntax = listOf("git log --graph --oneline --all", "git log --graph --oneline --decorate"),
            example = "Visualize the branch topology",
            output = "* 5c9e12a (HEAD -> main) Fix login redirect\n|\\\n| * 8d3f2b Add OAuth login\n|/ \n* 4c5d6e Add payment module",
        ),
        GitCommand(
            id = "log-all",
            name = "git log --all",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows commits reachable from any ref (all branches, tags, stash), not just the current one.",
            syntax = listOf("git log --all --oneline"),
            example = "See every branch's commits",
            output = "5c9e12a Fix login redirect\n8d3f2b Add OAuth login\n4c5d6e Add payment module",
        ),
        GitCommand(
            id = "log-author",
            name = "git log --author",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Filters commits by author (regex match on name or email).",
            syntax = listOf("git log --author=\"Ada\"", "git log --author=\"ada@example.com\""),
            example = "Find all commits by Ada",
            output = "5c9e12a Fix login redirect\n1a2b3c Initial commit",
        ),
        GitCommand(
            id = "log-grep",
            name = "git log --grep",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Searches commit messages for a pattern.",
            syntax = listOf("git log --grep=\"fix\"", "git log --grep=\"login\" -i"),
            example = "Find every commit mentioning login",
            output = "5c9e12a Fix login redirect\n8d3f2b Add OAuth login",
        ),
        GitCommand(
            id = "log-p",
            name = "git log -p",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows each commit's full diff — the complete patch history.",
            syntax = listOf("git log -p -- src/index.ts", "git log -p -2"),
            example = "Review every change in detail",
            output = "commit 5c9e12a\nAuthor: Ada Lovelace <ada@example.com>\n\n    Fix login redirect\n\ndiff --git a/src/index.ts b/src/index.ts\nindex 8f2c1ab..5c9e12a 100644\n--- a/src/index.ts\n+++ b/src/index.ts\n@@ -12,6 +12,7 @@",
        ),
        GitCommand(
            id = "log-stat",
            name = "git log --stat",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Adds a per-file change summary under each commit.",
            syntax = listOf("git log --stat -3"),
            example = "See which files each commit touched",
            output = "commit 5c9e12a\n    Fix login redirect\n src/index.ts | 4 ++++\n 1 file changed, 4 insertions(+)",
        ),
        GitCommand(
            id = "log-follow",
            name = "git log --follow",
            category = CommandCategory.LOG,
            difficulty = Difficulty.ADVANCED,
            summary = "Tracks a file's history across renames.",
            syntax = listOf("git log --follow -- src/util.ts"),
            example = "Follow a file even after it was renamed",
            output = "5c9e12a Rename util module\n4c5d6e Add util module",
        ),
        GitCommand(
            id = "log-since",
            name = "git log --since / --until",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Filters commits by date range.",
            syntax = listOf("git log --since=\"2 weeks ago\"", "git log --until=\"2024-01-01\"", "git log --since=1.day.ago"),
            example = "What changed in the last two weeks?",
            output = "5c9e12a Fix login redirect\n8d3f2b Update docs",
        ),
        GitCommand(
            id = "log-format",
            name = "git log --pretty=format",
            category = CommandCategory.LOG,
            difficulty = Difficulty.ADVANCED,
            summary = "Fully customizes each line with placeholders like %h, %an, %s, %ad.",
            syntax = listOf("git log --pretty=format:\"%h %an %s\"", "git log --pretty='%h %ad %s' --date=short"),
            example = "A custom compact history",
            output = "5c9e12a Ada Fix login redirect\n8d3f2b Ada Update docs",
        ),
        GitCommand(
            id = "log-merges",
            name = "git log --merges",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows only merge commits; --no-merges hides them.",
            syntax = listOf("git log --merges", "git log --no-merges"),
            example = "List only merge commits",
            output = "7e1c9d2 Merge branch 'feature/login'",
        ),
        GitCommand(
            id = "shortlog",
            name = "git shortlog",
            category = CommandCategory.LOG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Groups commits by author — the basis of release notes and changelogs.",
            syntax = listOf("git shortlog -sn", "git shortlog -sne"),
            example = "Contribution counts per author",
            output = "    42  Ada Lovelace\n    17  Alan Turing",
        ),
    )
}
