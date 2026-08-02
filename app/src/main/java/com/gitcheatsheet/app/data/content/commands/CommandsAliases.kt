package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Alias commands.
 *
 * Aliases turn long commands into short ones. They live in Git config
 * and make daily driving significantly faster.
 */
object AliasCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "alias-co",
            name = "git config --global alias.co",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.BEGINNER,
            summary = "Maps 'git co' to 'git checkout'.",
            syntax = listOf("git config --global alias.co checkout"),
            example = "Then: git co main",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-br",
            name = "git config --global alias.br",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.BEGINNER,
            summary = "Maps 'git br' to 'git branch'.",
            syntax = listOf("git config --global alias.br branch"),
            example = "Then: git br -a",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-ci",
            name = "git config --global alias.ci",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.BEGINNER,
            summary = "Maps 'git ci' to 'git commit'.",
            syntax = listOf("git config --global alias.ci commit"),
            example = "Then: git ci -m \"message\"",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-st",
            name = "git config --global alias.st",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.BEGINNER,
            summary = "Maps 'git st' to 'git status'.",
            syntax = listOf("git config --global alias.st status"),
            example = "Then: git st",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-lg",
            name = "git config --global alias.lg",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "A beautiful one-line graph log as 'git lg'.",
            syntax = listOf("git config --global alias.lg \"log --graph --oneline --decorate --all\""),
            example = "Then: git lg",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-unstage",
            name = "git config --global alias.unstage",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Makes 'git unstage' a friendly wrapper for git reset HEAD.",
            syntax = listOf("git config --global alias.unstage \"reset HEAD --\""),
            example = "Then: git unstage src/index.ts",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-last",
            name = "git config --global alias.last",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "'git last' shows the most recent commit with its diff.",
            syntax = listOf("git config --global alias.last \"log -1 HEAD --stat\""),
            example = "Then: git last",
            output = "(no output)",
        ),
        GitCommand(
            id = "alias-sync",
            name = "git config --global alias.sync",
            category = CommandCategory.ALIASES,
            difficulty = Difficulty.ADVANCED,
            summary = "A combined pull-rebase + push recipe as 'git sync'.",
            syntax = listOf("git config --global alias.sync \"pull --rebase && push\""),
            example = "Then: git sync",
            output = "(no output)",
        ),
    )
}
