package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Repository commands.
 *
 * Commands that operate on the repository as a whole: maintenance,
 * integrity checks, archiving and plumbing-level references.
 */
object RepositoryCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "archive",
            name = "git archive",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Exports a tarball or zip of a commit's tree — great for shipping source without a .git folder.",
            syntax = listOf("git archive --format=zip -o release.zip HEAD"),
            example = "Package the current commit as a zip",
            output = "(writes release.zip)",
        ),
        GitCommand(
            id = "gc",
            name = "git gc",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Runs housekeeping: compresses objects, prunes unreachable ones and packs refs.",
            syntax = listOf("git gc", "git gc --aggressive --prune=now"),
            example = "Tidy up a repository that has grown bloated",
            output = "Enumerating objects: 1200, done.\nCounting objects: 100% (1200/1200), done.\nCompressing objects: 100% (900/900), done.",
        ),
        GitCommand(
            id = "fsck",
            name = "git fsck",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Verifies object integrity and finds dangling commits and blobs that gc has not removed yet.",
            syntax = listOf("git fsck", "git fsck --full"),
            example = "Check repository health",
            output = "Checking object directories: 100% (256/256), done.\ndangling commit 4f0a2b1c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8a",
        ),
        GitCommand(
            id = "prune",
            name = "git prune",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Deletes unreachable, unreferenced objects. Usually run automatically by git gc.",
            syntax = listOf("git prune", "git prune --expire=2.weeks"),
            example = "Safely remove objects no longer reachable from any ref",
            output = "(removes dangling objects)",
        ),
        GitCommand(
            id = "count-objects",
            name = "git count-objects",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Counts loose objects and disk usage — a quick check of repository size.",
            syntax = listOf("git count-objects", "git count-objects -v"),
            example = "How much space does this repo use?",
            output = "count: 42\nsize: 130\nin-pack: 1200\npacks: 3\nsize-pack: 8500\nprune-packable: 0\ngarbage: 0",
        ),
        GitCommand(
            id = "bundle",
            name = "git bundle",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Packs a repository (or part of it) into a single file, transferable by USB stick or email.",
            syntax = listOf("git bundle create repo.bundle --all", "git bundle verify repo.bundle", "git clone repo.bundle target/"),
            example = "Send a repo to an offline machine",
            output = "Enumerating objects: 500, done.\nWriting objects: 100% (500/500), done.",
        ),
        GitCommand(
            id = "replace",
            name = "git replace",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Swaps one object for another during reading — used to rewrite history without rewriting anything.",
            syntax = listOf("git replace <old-commit> <new-commit>", "git replace -d <old-commit>"),
            example = "Make Git see commit A wherever commit B is referenced",
            output = "(registers the replacement)",
        ),
        GitCommand(
            id = "symbolic-ref",
            name = "git symbolic-ref",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.ADVANCED,
            summary = "Reads or sets a symbolic reference such as HEAD, plumbing-level access to where a ref points.",
            syntax = listOf("git symbolic-ref HEAD", "git symbolic-ref HEAD refs/heads/main"),
            example = "Which branch does HEAD point at?",
            output = "refs/heads/main",
        ),
        GitCommand(
            id = "check-ignore",
            name = "git check-ignore",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Checks whether paths are ignored by ignore rules — ideal for debugging .gitignore patterns.",
            syntax = listOf("git check-ignore -v <path>"),
            example = "Why is build/ not tracked?",
            output = ".gitignore:3:build/    build/output.txt",
        ),
        GitCommand(
            id = "clean",
            name = "git clean",
            category = CommandCategory.REPOSITORY,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Removes untracked files and directories from the working tree. Use -n to preview first.",
            syntax = listOf("git clean -n", "git clean -fd"),
            example = "Preview what would be deleted",
            output = "Would remove notes.txt\nWould remove tmp/",
        ),
    )
}
