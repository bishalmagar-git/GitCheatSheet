package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Remote commands.
 *
 * Remotes are bookmarks to other repositories. These commands manage
 * remote URLs, nicknames and remote-tracking branches.
 */
object RemoteCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "remote",
            name = "git remote",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.BEGINNER,
            summary = "Lists the names of all configured remotes.",
            syntax = listOf("git remote"),
            example = "Which remotes exist?",
            output = "origin\nupstream",
        ),
        GitCommand(
            id = "remote-verbose",
            name = "git remote -v",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.BEGINNER,
            summary = "Lists remotes with their fetch and push URLs.",
            syntax = listOf("git remote -v"),
            example = "See the URLs behind each remote",
            output = "origin  https://github.com/user/repo.git (fetch)\norigin  https://github.com/user/repo.git (push)\nupstream  https://github.com/original/repo.git (fetch)\nupstream  https://github.com/original/repo.git (push)",
        ),
        GitCommand(
            id = "remote-add",
            name = "git remote add",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.BEGINNER,
            summary = "Adds a new remote with a nickname, e.g. origin for the canonical copy.",
            syntax = listOf("git remote add origin https://github.com/user/repo.git"),
            example = "Point origin at your GitHub repository",
            output = "(no output)",
        ),
        GitCommand(
            id = "remote-remove",
            name = "git remote remove",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Removes a remote and all its remote-tracking branches.",
            syntax = listOf("git remote remove origin"),
            example = "Unlink a remote you no longer use",
            output = "(no output)",
        ),
        GitCommand(
            id = "remote-rename",
            name = "git remote rename",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Renames a remote and updates all tracking branch names accordingly.",
            syntax = listOf("git remote rename origin upstream"),
            example = "Give the remote a clearer name",
            output = "(no output)",
        ),
        GitCommand(
            id = "remote-set-url",
            name = "git remote set-url",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Changes a remote's URL — for example when switching from HTTPS to SSH.",
            syntax = listOf("git remote set-url origin git@github.com:user/repo.git"),
            example = "Switch origin to SSH",
            output = "(no output)",
        ),
        GitCommand(
            id = "remote-show",
            name = "git remote show",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Fetches and displays detailed information about a remote, including its tracked branches.",
            syntax = listOf("git remote show origin"),
            example = "Inspect the remote's state",
            output = "* remote origin\n  Fetch URL: https://github.com/user/repo.git\n  Push  URL: https://github.com/user/repo.git\n  HEAD branch: main\n  Remote branches:\n    main tracked\n    feature/login tracked\n  Local branch configured for 'git pull':\n    main merges with remote main",
        ),
        GitCommand(
            id = "remote-prune",
            name = "git remote prune",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.ADVANCED,
            summary = "Deletes local remote-tracking branches whose remote branch no longer exists.",
            syntax = listOf("git remote prune origin"),
            example = "Clean up stale remote-tracking branches",
            output = "Pruning origin\nURL: https://github.com/user/repo.git\n * [pruned] origin/feature/deleted",
        ),
        GitCommand(
            id = "remote-get-url",
            name = "git remote get-url",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Prints the URL of a remote — handy for scripts and CI.",
            syntax = listOf("git remote get-url origin"),
            example = "Get origin's URL programmatically",
            output = "https://github.com/user/repo.git",
        ),
        GitCommand(
            id = "remote-update",
            name = "git remote update",
            category = CommandCategory.REMOTE,
            difficulty = Difficulty.ADVANCED,
            summary = "Fetches updates from all configured remotes at once.",
            syntax = listOf("git remote update"),
            example = "Refresh every remote-tracking branch",
            output = "Fetching origin\nFetching upstream",
        ),
    )
}
