package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Getting Started commands.
 *
 * The very first commands a new Git user runs: checking the install,
 * creating a repository and inspecting its state.
 */
object GettingStartedCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "version",
            name = "git --version",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Shows the installed Git version and checks that Git is on your PATH.",
            syntax = listOf("git --version"),
            example = "Check your Git install",
            output = "git version 2.47.0",
        ),
        GitCommand(
            id = "help",
            name = "git help",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Opens the Git manual. Git's built-in documentation is always one command away.",
            syntax = listOf("git help", "git help <command>", "git <command> -h"),
            example = "Read the full documentation for git log",
            output = "usage: git log [<options>] [<revision-range>] [[--] <path>...]",
        ),
        GitCommand(
            id = "help-guides",
            name = "git help -g",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Lists the concept guides bundled with Git, such as everyday usage and hooks.",
            syntax = listOf("git help -g", "git help everyday"),
            example = "See which guides ship with your Git install",
            output = "The common Git guides are:\n   attributes, cli, core-tutorial, everyday, glossary, hooks, ignore, modules, namespaces, repository-layout, revisions, submodules, tutorial, workflows",
        ),
        GitCommand(
            id = "init",
            name = "git init",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Creates a new Git repository in the current folder by adding a hidden .git directory.",
            syntax = listOf("git init", "git init <directory>", "git init -b main"),
            example = "Turn the current folder into a repository",
            output = "Initialized empty Git repository in /home/user/project/.git/",
        ),
        GitCommand(
            id = "status",
            name = "git status",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Shows the state of the working directory and staging area: changed, staged and untracked files.",
            syntax = listOf("git status"),
            example = "See what is going on before committing",
            output = "On branch main\nYour branch is up to date with 'origin/main'.\n\nChanges not staged for commit:\n  modified:   README.md\n\nUntracked files:\n  notes.txt",
        ),
        GitCommand(
            id = "status-short",
            name = "git status --short",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Compact, machine-friendly status output — one line per file with a two-letter state code.",
            syntax = listOf("git status --short", "git status -s"),
            example = "Glance at the repo state",
            output = " M README.md\n?? notes.txt\nA  new-file.txt",
        ),
        GitCommand(
            id = "status-ignored",
            name = "git status --ignored",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Also shows files that are ignored by .gitignore, so you can verify ignore rules.",
            syntax = listOf("git status --ignored", "git status --ignored --short"),
            example = "Confirm that build output is really ignored",
            output = "!! build/\n!! node_modules/\n M src/index.ts",
        ),
        GitCommand(
            id = "config-user-name",
            name = "git config --global user.name",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Sets the name attached to your commits. Done once per machine.",
            syntax = listOf("git config --global user.name \"Ada Lovelace\""),
            example = "Identify yourself to Git",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-user-email",
            name = "git config --global user.email",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Sets the email attached to your commits — usually the one tied to your remote account.",
            syntax = listOf("git config --global user.email \"ada@example.com\""),
            example = "Set the email used in commit authorship",
            output = "(no output)",
        ),
        GitCommand(
            id = "config-color",
            name = "git config --global color.ui",
            category = CommandCategory.GETTING_STARTED,
            difficulty = Difficulty.BEGINNER,
            summary = "Enables colored output in the terminal, which makes every other command easier to read.",
            syntax = listOf("git config --global color.ui auto"),
            example = "Turn on colored terminal output everywhere",
            output = "(no output)",
        ),
    )
}
