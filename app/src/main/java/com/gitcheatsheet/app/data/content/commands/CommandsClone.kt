package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Clone commands.
 *
 * git clone copies an existing repository, including its full history,
 * and wires up the source as the "origin" remote.
 */
object CloneCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "clone",
            name = "git clone <url>",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.BEGINNER,
            summary = "Copies a repository into a new directory named after the repository, with full history.",
            syntax = listOf("git clone https://github.com/user/repo.git"),
            example = "Get a local copy of a GitHub repository",
            output = "Cloning into 'repo'...\nremote: Enumerating objects: 1200, done.\nReceiving objects: 100% (1200/1200), 2.5 MiB | 4.0 MiB/s",
        ),
        GitCommand(
            id = "clone-dir",
            name = "git clone <url> <dir>",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.BEGINNER,
            summary = "Clones into a directory of your choosing instead of the repository name.",
            syntax = listOf("git clone https://github.com/user/repo.git my-copy"),
            example = "Clone under a different folder name",
            output = "Cloning into 'my-copy'...",
        ),
        GitCommand(
            id = "clone-depth",
            name = "git clone --depth",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Performs a shallow clone, fetching only the last N commits of history.",
            syntax = listOf("git clone --depth 1 https://github.com/user/repo.git"),
            example = "Clone just the latest commit (much faster)",
            output = "Cloning into 'repo'...\nremote: Enumerating objects: 200, done.",
        ),
        GitCommand(
            id = "clone-branch",
            name = "git clone --branch",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Clones and checks out a specific branch instead of the remote's default branch.",
            syntax = listOf("git clone --branch release/1.4 https://github.com/user/repo.git"),
            example = "Start from the release branch",
            output = "Cloning into 'repo'...\nremote: Enumerating objects: 900, done.",
        ),
        GitCommand(
            id = "clone-single-branch",
            name = "git clone --single-branch",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Clones only the given branch's history, not every remote branch.",
            syntax = listOf("git clone --branch main --single-branch https://github.com/user/repo.git"),
            example = "Download only main's history",
            output = "Cloning into 'repo'...",
        ),
        GitCommand(
            id = "clone-recursive",
            name = "git clone --recursive",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Clones the repository and initializes all its submodules.",
            syntax = listOf("git clone --recursive https://github.com/user/repo.git"),
            example = "Clone with all dependencies",
            output = "Cloning into 'repo'...\nCloning into 'repo/vendor/lib'...",
        ),
        GitCommand(
            id = "clone-bare",
            name = "git clone --bare",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.ADVANCED,
            summary = "Clones without a working tree — just the repository data, as used on servers.",
            syntax = listOf("git clone --bare https://github.com/user/repo.git"),
            example = "Create a server-side bare copy",
            output = "Cloning into bare repository 'repo.git'...",
        ),
        GitCommand(
            id = "clone-mirror",
            name = "git clone --mirror",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.ADVANCED,
            summary = "A bare clone that also mirrors all refs — the standard way to mirror a repository.",
            syntax = listOf("git clone --mirror https://github.com/user/repo.git"),
            example = "Create an exact mirror for backup",
            output = "Cloning into bare repository 'repo.git'...",
        ),
        GitCommand(
            id = "clone-filter",
            name = "git clone --filter",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.ADVANCED,
            summary = "Performs a partial clone, deferring large blobs until they are actually needed.",
            syntax = listOf("git clone --filter=blob:none https://github.com/user/repo.git"),
            example = "Clone history without file contents",
            output = "Cloning into 'repo'...\nremote: Enumerating objects: 1200, done.",
        ),
        GitCommand(
            id = "clone-shallow-since",
            name = "git clone --shallow-since",
            category = CommandCategory.CLONE,
            difficulty = Difficulty.ADVANCED,
            summary = "Clones history from a given date onward, excluding older commits.",
            syntax = listOf("git clone --shallow-since=2024-01-01 https://github.com/user/repo.git"),
            example = "Clone only the last year of history",
            output = "Cloning into 'repo'...",
        ),
    )
}
