package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Staging commands.
 *
 * Everything that moves changes into the index: add, remove, rename and
 * the interactive staging helpers. The heart of "curate your commit".
 */
object StagingCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "add",
            name = "git add",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.BEGINNER,
            summary = "Stages changes: moves files (or parts of files) from the working tree into the index, ready to commit.",
            syntax = listOf("git add <file>", "git add .", "git add src/ *.md"),
            example = "Stage the README before committing",
            output = "(no output — run git status to confirm)",
        ),
        GitCommand(
            id = "add-p",
            name = "git add -p",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stages hunks of a file interactively — lets you split one file across several commits.",
            syntax = listOf("git add -p <file>"),
            example = "Stage only the relevant hunk of a big edit",
            output = "diff --git a/src/app.ts b/src/app.ts\n@@ -12,7 +12,7 @@\n Stage this hunk? [y,n,q,a,d,j,J,g,/,e,?]",
        ),
        GitCommand(
            id = "add-n",
            name = "git add -n",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.BEGINNER,
            summary = "Dry run: shows which files would be staged without staging anything.",
            syntax = listOf("git add -n <path>", "git add --dry-run ."),
            example = "Preview a stage operation",
            output = "add 'src/index.ts'\nadd 'README.md'",
        ),
        GitCommand(
            id = "add-u",
            name = "git add -u",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stages modifications and deletions of tracked files only — never stages new files.",
            syntax = listOf("git add -u", "git add -u src/"),
            example = "Stage all edits but leave new files untracked",
            output = "(no output)",
        ),
        GitCommand(
            id = "add-f",
            name = "git add -f",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Forces staging of ignored files — useful for committing a .gitignore exception explicitly.",
            syntax = listOf("git add -f <ignored-file>"),
            example = "Commit a file normally excluded by .gitignore",
            output = "(stages the ignored file)",
        ),
        GitCommand(
            id = "add-i",
            name = "git add -i",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.ADVANCED,
            summary = "Interactive staging console: pick status, update, revert or diff actions from a menu.",
            syntax = listOf("git add -i"),
            example = "Curate a complex changeset step by step",
            output = "*** Commands ***\n  1: status   2: update   3: revert   4: add untracked\n  5: patch    6: diff     7: quit\nWhat now> ",
        ),
        GitCommand(
            id = "add-ignore-removal",
            name = "git add --ignore-removal",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.ADVANCED,
            summary = "Stages new and modified files but leaves deletions out of the index.",
            syntax = listOf("git add --ignore-removal ."),
            example = "Sync content without staging file deletions",
            output = "(no output)",
        ),
        GitCommand(
            id = "rm",
            name = "git rm",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.BEGINNER,
            summary = "Removes files from the working tree and stages the removal — the tracked way to delete.",
            syntax = listOf("git rm <file>", "git rm -r <directory>"),
            example = "Delete a file and stage the deletion",
            output = "rm 'old.txt'",
        ),
        GitCommand(
            id = "rm-cached",
            name = "git rm --cached",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Unstages and stops tracking a file but keeps it on disk — ideal for removing a file that should be ignored.",
            syntax = listOf("git rm --cached <file>"),
            example = "Stop tracking a file without deleting it",
            output = "rm 'secrets.json'",
        ),
        GitCommand(
            id = "mv",
            name = "git mv",
            category = CommandCategory.STAGING,
            difficulty = Difficulty.BEGINNER,
            summary = "Moves or renames a file and stages the change in one step.",
            syntax = listOf("git mv <old-path> <new-path>"),
            example = "Rename a file with history intact",
            output = "(no output)",
        ),
    )
}
