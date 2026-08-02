package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Diff commands.
 *
 * git diff compares anything against anything: working tree, index,
 * commits and arbitrary file pairs.
 */
object DiffCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "diff",
            name = "git diff",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.BEGINNER,
            summary = "Shows unstaged changes between the working tree and the index.",
            syntax = listOf("git diff"),
            example = "Review your uncommitted edits",
            output = "diff --git a/README.md b/README.md\nindex 8f2c1ab..5c9e12a 100644\n--- a/README.md\n+++ b/README.md\n@@ -1,3 +1,3 @@\n-# Git Cheat Sheet\n+# Git Cheat Sheet 2.0",
        ),
        GitCommand(
            id = "diff-staged",
            name = "git diff --staged",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.BEGINNER,
            summary = "Shows staged changes between the index and the last commit.",
            syntax = listOf("git diff --staged", "git diff --cached"),
            example = "Review what you're about to commit",
            output = "diff --git a/src/index.ts b/src/index.ts\nnew file mode 100644\nindex 0000000..5c9e12a",
        ),
        GitCommand(
            id = "diff-head",
            name = "git diff HEAD",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows all changes — staged and unstaged — against the last commit.",
            syntax = listOf("git diff HEAD"),
            example = "Everything different from the last commit",
            output = "diff --git a/README.md b/README.md\nindex 8f2c1ab..5c9e12a 100644\n--- a/README.md\n+++ b/README.md\n@@ -1,3 +1,3 @@\n-# Git Cheat Sheet\n+# Git Cheat Sheet 2.0",
        ),
        GitCommand(
            id = "diff-stat",
            name = "git diff --stat",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Prints a compact summary of changed files and line counts instead of the full diff.",
            syntax = listOf("git diff --stat"),
            example = "How much did I change?",
            output = " README.md    | 3 +--\n src/index.ts | 12 ++++++++\n 2 files changed, 13 insertions(+), 2 deletions(-)",
        ),
        GitCommand(
            id = "diff-branches",
            name = "git diff <a> <b>",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Diffs any two commits, branches or tags — for example, two branches.",
            syntax = listOf("git diff main feature/login", "git diff HEAD~3 HEAD"),
            example = "What does the feature branch add?",
            output = "diff --git a/src/login.ts b/src/login.ts\nnew file mode 100644\nindex 0000000..8d3f2b",
        ),
        GitCommand(
            id = "diff-words",
            name = "git diff --color-words",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Diffs word-by-word instead of line-by-line — ideal for prose changes.",
            syntax = listOf("git diff --color-words README.md"),
            example = "See exactly which words changed",
            output = "(colored word-level diff)",
        ),
        GitCommand(
            id = "diff-word-diff",
            name = "git diff --word-diff",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.ADVANCED,
            summary = "Same idea as --color-words but with plain-text markers, suitable for scripts.",
            syntax = listOf("git diff --word-diff"),
            example = "Word-level diff without color codes",
            output = "The quick [-brown-] {+red+} fox jumps",
        ),
        GitCommand(
            id = "diff-check",
            name = "git diff --check",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Flags whitespace errors like trailing spaces — perfect for a pre-commit habit.",
            syntax = listOf("git diff --check"),
            example = "Find whitespace issues before committing",
            output = "src/index.ts:15: trailing whitespace.",
        ),
        GitCommand(
            id = "diff-name-only",
            name = "git diff --name-only",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists only the names of changed files, nothing else — script-friendly.",
            syntax = listOf("git diff --name-only", "git diff --name-status"),
            example = "Which files changed?",
            output = "README.md\nsrc/index.ts",
        ),
        GitCommand(
            id = "diff-no-index",
            name = "git diff --no-index",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.ADVANCED,
            summary = "Diffs two files or directories outside any repository.",
            syntax = listOf("git diff --no-index file-a.txt file-b.txt"),
            example = "Compare two standalone files",
            output = "diff --git a/file-a.txt b/file-b.txt\nindex 8f2c1ab..5c9e12a 100644",
        ),
        GitCommand(
            id = "diff-ignore-space",
            name = "git diff --ignore-all-space",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Ignores all whitespace differences (-w), so reformatting doesn't hide real changes.",
            syntax = listOf("git diff -w", "git diff --ignore-all-space"),
            example = "Diff ignoring whitespace",
            output = "(no diff — only whitespace changed)",
        ),
        GitCommand(
            id = "diff-between-commits",
            name = "git diff <commit>~ <commit>",
            category = CommandCategory.DIFF,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Inspects the exact changes a single commit introduced.",
            syntax = listOf("git diff 5c9e12a~ 5c9e12a", "git diff HEAD~1 HEAD"),
            example = "What did the last commit change?",
            output = "diff --git a/src/index.ts b/src/index.ts\nindex 8f2c1ab..5c9e12a 100644",
        ),
    )
}
