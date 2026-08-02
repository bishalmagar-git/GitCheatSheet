package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Stash commands.
 *
 * Stashing shelves uncommitted changes so you can work on something
 * else, then restore them later.
 */
object StashCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "stash",
            name = "git stash",
            category = CommandCategory.STASH,
            difficulty = Difficulty.BEGINNER,
            summary = "Saves uncommitted changes (tracked files) and cleans the working tree.",
            syntax = listOf("git stash"),
            example = "Set aside work-in-progress",
            output = "Saved working directory and index state WIP on main: 5c9e12a Fix login redirect",
        ),
        GitCommand(
            id = "stash-push",
            name = "git stash push",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stashes with an optional message and path selection.",
            syntax = listOf("git stash push -m \"WIP payments\"", "git stash push src/index.ts"),
            example = "Stash only one file with a label",
            output = "Saved working directory and index state WIP payments: 5c9e12a",
        ),
        GitCommand(
            id = "stash-list",
            name = "git stash list",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists all stashes, newest first.",
            syntax = listOf("git stash list"),
            example = "What is in the stash?",
            output = "stash@{0}: WIP payments: 5c9e12a\nstash@{1}: WIP on main: 5c9e12a",
        ),
        GitCommand(
            id = "stash-show",
            name = "git stash show",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows a summary or full diff of a stash entry.",
            syntax = listOf("git stash show", "git stash show -p stash@{0}"),
            example = "Review what a stash contains",
            output = " src/index.ts | 8 ++++++++\n 1 file changed, 8 insertions(+)",
        ),
        GitCommand(
            id = "stash-pop",
            name = "git stash pop",
            category = CommandCategory.STASH,
            difficulty = Difficulty.BEGINNER,
            summary = "Applies the newest stash and removes it from the list.",
            syntax = listOf("git stash pop", "git stash pop stash@{1}"),
            example = "Restore your saved work",
            output = "On branch main\nChanges not staged for commit:\n  modified:   src/index.ts\nDropped refs/stash@{0}",
        ),
        GitCommand(
            id = "stash-apply",
            name = "git stash apply",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Applies a stash without removing it from the list.",
            syntax = listOf("git stash apply", "git stash apply stash@{2}"),
            example = "Apply the stash, keep it for later",
            output = "On branch main\nChanges not staged for commit:",
        ),
        GitCommand(
            id = "stash-drop",
            name = "git stash drop",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Deletes a specific stash entry.",
            syntax = listOf("git stash drop stash@{0}"),
            example = "Delete a stash you no longer need",
            output = "Dropped stash@{0} (8f2c1ab...)",
        ),
        GitCommand(
            id = "stash-clear",
            name = "git stash clear",
            category = CommandCategory.STASH,
            difficulty = Difficulty.ADVANCED,
            summary = "Deletes every stash entry — irreversible, no confirmation.",
            syntax = listOf("git stash clear"),
            example = "Empty the entire stash",
            output = "(all stashes dropped)",
        ),
        GitCommand(
            id = "stash-branch",
            name = "git stash branch",
            category = CommandCategory.STASH,
            difficulty = Difficulty.ADVANCED,
            summary = "Creates a branch from the stash's base commit and pops the stash onto it.",
            syntax = listOf("git stash branch feature/redo"),
            example = "Turn stashed work into its own branch",
            output = "Switched to a new branch 'feature/redo'\nOn branch feature/redo\nDropped refs/stash@{0}",
        ),
        GitCommand(
            id = "stash-untracked",
            name = "git stash -u",
            category = CommandCategory.STASH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Also stashes untracked files (-u); --all additionally stashes ignored files.",
            syntax = listOf("git stash -u", "git stash --all", "git stash -a"),
            example = "Stash everything, including new files",
            output = "Saved working directory and index state WIP on main: 5c9e12a",
        ),
    )
}
