package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Fetch commands.
 *
 * git fetch downloads new commits and remote-tracking branches without
 * touching your working tree — a safe way to see what's new.
 */
object FetchCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "fetch",
            name = "git fetch",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.BEGINNER,
            summary = "Downloads new commits and refs from the upstream, updating remote-tracking branches only.",
            syntax = listOf("git fetch"),
            example = "See what's new without changing your work",
            output = "From https://github.com/user/repo.git\n   5c9e12a..8d3f2b  main       -> origin/main",
        ),
        GitCommand(
            id = "fetch-origin",
            name = "git fetch origin",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.BEGINNER,
            summary = "Fetches from the origin remote explicitly.",
            syntax = listOf("git fetch origin"),
            example = "Refresh origin's refs",
            output = "From https://github.com/user/repo.git\n   5c9e12a..8d3f2b  main       -> origin/main",
        ),
        GitCommand(
            id = "fetch-branch",
            name = "git fetch origin <branch>",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches a single branch from the remote.",
            syntax = listOf("git fetch origin feature/login"),
            example = "Download just the feature branch",
            output = "From https://github.com/user/repo.git\n * [new branch]      feature/login -> origin/feature/login",
        ),
        GitCommand(
            id = "fetch-all",
            name = "git fetch --all",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches updates from every configured remote.",
            syntax = listOf("git fetch --all"),
            example = "Refresh all remotes at once",
            output = "Fetching origin\nFetching upstream",
        ),
        GitCommand(
            id = "fetch-prune",
            name = "git fetch --prune",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches and deletes local remote-tracking branches that no longer exist upstream.",
            syntax = listOf("git fetch --prune", "git fetch -p"),
            example = "Clean up deleted remote branches",
            output = "From https://github.com/user/repo.git\n x [deleted]         (none)     -> origin/feature/old",
        ),
        GitCommand(
            id = "fetch-tags",
            name = "git fetch --tags",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches all tags from the remote, in addition to branches.",
            syntax = listOf("git fetch --tags"),
            example = "Download release tags",
            output = " * [new tag]         v1.4.0    -> v1.4.0",
        ),
        GitCommand(
            id = "fetch-depth",
            name = "git fetch --depth",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.ADVANCED,
            summary = "Fetches with a limited depth — useful on shallow repositories.",
            syntax = listOf("git fetch --depth 50"),
            example = "Fetch only 50 commits of history",
            output = "remote: Enumerating objects: 300, done.\nReceiving objects: 100% (300/300)",
        ),
        GitCommand(
            id = "fetch-unshallow",
            name = "git fetch --unshallow",
            category = CommandCategory.FETCH,
            difficulty = Difficulty.ADVANCED,
            summary = "Converts a shallow repository into a full one by fetching the remaining history.",
            syntax = listOf("git fetch --unshallow"),
            example = "Deepen a shallow clone to full history",
            output = "remote: Enumerating objects: 1200, done.\nReceiving objects: 100% (1200/1200)",
        ),
    )
}
