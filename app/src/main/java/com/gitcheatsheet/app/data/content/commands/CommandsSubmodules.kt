package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Submodule commands.
 *
 * Submodules embed another repository inside your own at a pinned
 * commit. These commands add, update and manage them.
 */
object SubmoduleCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "submodule-add",
            name = "git submodule add",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Adds a repository as a submodule at the given path, pinned to its current commit.",
            syntax = listOf("git submodule add https://github.com/user/lib.git vendor/lib"),
            example = "Vendor a library as a submodule",
            output = "Cloning into '/project/vendor/lib'...\nremote: Enumerating objects: 500, done.",
        ),
        GitCommand(
            id = "submodule-init",
            name = "git submodule init",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Registers the submodule's URL from .gitmodules into the local config.",
            syntax = listOf("git submodule init"),
            example = "Prepare a freshly cloned repo's submodules",
            output = "Submodule 'vendor/lib' (https://github.com/user/lib.git) registered for path 'vendor/lib'",
        ),
        GitCommand(
            id = "submodule-update",
            name = "git submodule update",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks out the recorded commit in each initialized submodule.",
            syntax = listOf("git submodule update", "git submodule update --remote"),
            example = "Fetch submodule contents after cloning",
            output = "Cloning into '/project/vendor/lib'...\nSubmodule path 'vendor/lib': checked out '5c9e12a'",
        ),
        GitCommand(
            id = "submodule-status",
            name = "git submodule status",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Shows each submodule's checked-out commit; a leading '-' means uninitialized.",
            syntax = listOf("git submodule status"),
            example = "Check submodule states",
            output = " 5c9e12a8b3f4c5d6e7f8a9b0c1d2e3f4a5b6c7d8 vendor/lib (v1.2.0)",
        ),
        GitCommand(
            id = "submodule-foreach",
            name = "git submodule foreach",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Runs a command inside every submodule.",
            syntax = listOf("git submodule foreach \"git fetch\""),
            example = "Fetch inside all submodules",
            output = "Entering 'vendor/lib'\nEntering 'vendor/tools'",
        ),
        GitCommand(
            id = "submodule-deinit",
            name = "git submodule deinit",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Unregisters a submodule and removes its working tree, keeping .gitmodules.",
            syntax = listOf("git submodule deinit -f vendor/lib"),
            example = "Remove a submodule's checkout",
            output = "Cleared directory 'vendor/lib'\nSubmodule 'vendor/lib' (https://github.com/user/lib.git) unregistered for path 'vendor/lib'",
        ),
        GitCommand(
            id = "submodule-absorbgitdirs",
            name = "git submodule absorbgitdirs",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Moves a submodule's .git directory into its own .git module directory.",
            syntax = listOf("git submodule absorbgitdirs"),
            example = "Clean up after adding submodules manually",
            output = "(gitdirs absorbed)",
        ),
        GitCommand(
            id = "submodule-sync",
            name = "git submodule sync",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Updates each submodule's local URL to match .gitmodules.",
            syntax = listOf("git submodule sync"),
            example = "Fix URLs after a remote moved",
            output = "Synchronizing submodule url for 'vendor/lib'",
        ),
        GitCommand(
            id = "submodule-summary",
            name = "git submodule summary",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Shows a short log of commit changes in submodules.",
            syntax = listOf("git submodule summary"),
            example = "What changed in the submodules?",
            output = "* vendor/lib 8f2c1ab...5c9e12a (1):\n  > Update to v1.2.0",
        ),
        GitCommand(
            id = "submodule-update-remote",
            name = "git submodule update --remote",
            category = CommandCategory.SUBMODULES,
            difficulty = Difficulty.ADVANCED,
            summary = "Updates each submodule to the latest commit of its remote branch, then stages the bump.",
            syntax = listOf("git submodule update --remote vendor/lib"),
            example = "Advance a submodule to its newest commit",
            output = "Submodule path 'vendor/lib': checked out '9d0e1f'",
        ),
    )
}
