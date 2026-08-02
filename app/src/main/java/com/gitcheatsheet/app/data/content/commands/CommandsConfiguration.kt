package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Configuration commands.
 *
 * Git's behavior is driven by config: identity, defaults, aliases and
 * credentials. These commands read and write that configuration.
 */
object ConfigurationCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "config-list",
            name = "git config --list",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Prints every config value Git knows, from all scopes: system, global and local.",
            syntax = listOf("git config --list", "git config --list --show-origin"),
            example = "See where each setting comes from",
            output = "user.name=Ada Lovelace\nuser.email=ada@example.com\ncore.editor=code --wait\n(global) color.ui=auto",
        ),
        GitCommand(
            id = "config-get",
            name = "git config --get",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Reads a single configuration value, or fails silently when it is unset.",
            syntax = listOf("git config --get <key>", "git config user.name"),
            example = "Find out which identity this repo uses",
            output = "Ada Lovelace",
        ),
        GitCommand(
            id = "config-unset",
            name = "git config --unset",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Removes a configuration value from the current scope.",
            syntax = listOf("git config --global --unset user.email"),
            example = "Remove a mistakenly set email",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-autocrlf",
            name = "git config --global core.autocrlf",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Configures how line endings are handled when checking out and committing. Avoids the dreaded CRLF/LF diffs.",
            syntax = listOf("git config --global core.autocrlf true"),
            example = "Use CRLF on Windows, LF in the repository",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-default-branch",
            name = "git config --global init.defaultBranch",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Sets the branch name created by git init, e.g. main instead of the old master.",
            syntax = listOf("git config --global init.defaultBranch main"),
            example = "Make every new repository start on main",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-merge-ff",
            name = "git config --global merge.ff",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.ADVANCED,
            summary = "Controls whether merges fast-forward by default. 'only' rejects any non-fast-forward merge.",
            syntax = listOf("git config --global merge.ff false"),
            example = "Always create a merge commit, even when fast-forwarding is possible",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-pull-rebase",
            name = "git config --global pull.rebase",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Makes git pull rebase instead of merge, keeping a linear history by default.",
            syntax = listOf("git config --global pull.rebase true", "git config pull.rebase false"),
            example = "Default every pull to --rebase",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-core-editor",
            name = "git config --global core.editor",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Sets the editor Git opens for commit messages, rebase todo lists and more.",
            syntax = listOf("git config --global core.editor \"code --wait\"", "git config --global core.editor vim"),
            example = "Use VS Code for Git prompts",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-credential-helper",
            name = "git config --global credential.helper",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Stores credentials so you do not re-enter them on every push. Use store or the platform keychain.",
            syntax = listOf("git config --global credential.helper store", "git config --global credential.helper osxkeychain"),
            example = "Cache credentials on disk (saves them in plain text!)",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-excludes",
            name = "git config --global core.excludesfile",
            category = CommandCategory.CONFIGURATION,
            difficulty = Difficulty.ADVANCED,
            summary = "Points Git at a personal, machine-wide .gitignore used in addition to per-repo ignore files.",
            syntax = listOf("git config --global core.excludesfile ~/.gitignore_global"),
            example = "Ignore .DS_Store everywhere",
            output = "(no output)",
        ),
    )
}
