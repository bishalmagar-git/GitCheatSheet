package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Push commands.
 *
 * Pushing publishes local commits to a remote. These commands control
 * what gets uploaded, and how forcefully.
 */
object PushCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "push",
            name = "git push",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.BEGINNER,
            summary = "Uploads the current branch's commits to its configured upstream remote branch.",
            syntax = listOf("git push"),
            example = "Publish your commits to origin/main",
            output = "To https://github.com/user/repo.git\n   5c9e12a..8d3f2b  main -> main",
        ),
        GitCommand(
            id = "push-upstream",
            name = "git push -u origin <branch>",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.BEGINNER,
            summary = "Pushes the branch and sets the upstream relationship so future push/pull need no arguments.",
            syntax = listOf("git push -u origin feature/login"),
            example = "Push a new branch and remember the remote",
            output = "Branch 'feature/login' set up to track remote branch 'feature/login' from 'origin'.",
        ),
        GitCommand(
            id = "push-branch",
            name = "git push origin <branch>",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.BEGINNER,
            summary = "Pushes a specific local branch to the matching remote branch.",
            syntax = listOf("git push origin feature/login"),
            example = "Publish the feature branch",
            output = "To https://github.com/user/repo.git\n * [new branch]      feature/login -> feature/login",
        ),
        GitCommand(
            id = "push-force",
            name = "git push --force",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.ADVANCED,
            summary = "Overwrites the remote branch's history — use with care; prefer --force-with-lease.",
            syntax = listOf("git push --force origin feature/login"),
            example = "Replace remote history after a rebase",
            output = "To https://github.com/user/repo.git\n + 5c9e12a...8d3f2b feature/login -> feature/login (forced update)",
        ),
        GitCommand(
            id = "push-force-with-lease",
            name = "git push --force-with-lease",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.ADVANCED,
            summary = "Force-pushes only if the remote matches your last fetched state — refuses to clobber others' work.",
            syntax = listOf("git push --force-with-lease origin feature/login"),
            example = "Force push but never overwrite new remote work",
            output = "To https://github.com/user/repo.git\n + 5c9e12a...8d3f2b feature/login -> feature/login (forced update)",
        ),
        GitCommand(
            id = "push-tags",
            name = "git push --tags",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Uploads all tags that are not already on the remote.",
            syntax = listOf("git push --tags"),
            example = "Publish all local tags",
            output = "To https://github.com/user/repo.git\n * [new tag]         v1.4.0 -> v1.4.0\n * [new tag]         v1.4.1 -> v1.4.1",
        ),
        GitCommand(
            id = "push-delete",
            name = "git push --delete origin <branch>",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Deletes a branch on the remote (equivalent to pushing an empty ref).",
            syntax = listOf("git push --delete origin feature/old"),
            example = "Remove the feature branch from GitHub",
            output = "To https://github.com/user/repo.git\n - [deleted]         feature/old",
        ),
        GitCommand(
            id = "push-all",
            name = "git push --all",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Pushes all local branches (that match remote names) to the remote.",
            syntax = listOf("git push --all origin"),
            example = "Publish every branch at once",
            output = "To https://github.com/user/repo.git\n * [new branch]      feature/login -> feature/login",
        ),
        GitCommand(
            id = "push-dry-run",
            name = "git push --dry-run",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Simulates the push and reports what would happen without sending anything.",
            syntax = listOf("git push --dry-run origin main"),
            example = "Check a push is safe before sending",
            output = "To https://github.com/user/repo.git\n   5c9e12a..8d3f2b  main -> main",
        ),
        GitCommand(
            id = "push-follow-tags",
            name = "git push --follow-tags",
            category = CommandCategory.PUSH,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Pushes the branch plus any annotated tags pointing at the commits being pushed.",
            syntax = listOf("git push --follow-tags origin main"),
            example = "Publish branch and its release tags together",
            output = "To https://github.com/user/repo.git\n   5c9e12a..8d3f2b  main -> main\n * [new tag]         v1.4.0 -> v1.4.0",
        ),
    )
}
