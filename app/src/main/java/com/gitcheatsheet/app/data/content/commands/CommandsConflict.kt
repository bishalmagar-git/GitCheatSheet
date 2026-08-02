package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Conflict commands.
 *
 * Conflicts are a normal part of merging and rebasing. These commands
 * configure, inspect and resolve them.
 */
object ConflictCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "mergetool",
            name = "git mergetool",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Launches your configured merge tool for each conflicted file.",
            syntax = listOf("git mergetool"),
            example = "Resolve conflicts in a visual tool",
            output = "Merging:\nsrc/index.ts\n\nNormal merge conflict for 'src/index.ts':\n  {local}: modified file\n  {remote}: modified file",
        ),
        GitCommand(
            id = "mergetool-tool",
            name = "git mergetool --tool",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Runs a specific merge tool regardless of the configured default.",
            syntax = listOf("git mergetool --tool=vimdiff", "git mergetool -t kdiff3"),
            example = "Use vimdiff for this conflict",
            output = "(opens vimdiff)",
        ),
        GitCommand(
            id = "conflict-ours",
            name = "git checkout --ours",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "During a merge conflict, keeps the current branch's version of a file.",
            syntax = listOf("git checkout --ours src/index.ts"),
            example = "Keep our version",
            output = "Updated 1 path from the index",
        ),
        GitCommand(
            id = "conflict-theirs",
            name = "git checkout --theirs",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "During a merge conflict, keeps the incoming branch's version of a file.",
            syntax = listOf("git checkout --theirs src/index.ts"),
            example = "Keep their version",
            output = "Updated 1 path from the index",
        ),
        GitCommand(
            id = "conflict-style",
            name = "git config --global merge.conflictStyle",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.ADVANCED,
            summary = "Sets the conflict marker style: diff3 shows the merge base for extra context.",
            syntax = listOf("git config --global merge.conflictStyle diff3"),
            example = "Show the base version in conflict markers",
            output = "(no output)",
        ),
        GitCommand(
            id = "rerere",
            name = "git config rerere.enabled",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.ADVANCED,
            summary = "Enables 'reuse recorded resolution': Git remembers conflict resolutions and replays them.",
            syntax = listOf("git config --global rerere.enabled true"),
            example = "Never resolve the same conflict twice",
            output = "(no output)",
        ),
        GitCommand(
            id = "diff-cc",
            name = "git diff --cc",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.ADVANCED,
            summary = "Shows the combined diff of an unresolved merge conflict.",
            syntax = listOf("git diff --cc"),
            example = "Inspect conflicted files during a merge",
            output = "diff --cc src/index.ts\nindex 8f2c1ab,5c9e12a..0000000\n--- a/src/index.ts\n+++ b/src/index.ts\n@@@ -12,8 -12,8 +12,10 @@@",
        ),
        GitCommand(
            id = "merge-tool-config",
            name = "git config --global merge.tool",
            category = CommandCategory.CONFLICT,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Sets the default visual merge tool for git mergetool.",
            syntax = listOf("git config --global merge.tool vimdiff"),
            example = "Default to vimdiff",
            output = "(no output)",
        ),
    )
}
