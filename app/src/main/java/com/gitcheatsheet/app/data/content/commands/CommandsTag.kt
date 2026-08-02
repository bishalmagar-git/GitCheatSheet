package com.gitcheatsheet.app.data.content.commands

import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Tag commands.
 *
 * Tags name specific commits, usually releases. Lightweight tags are
 * plain pointers; annotated tags carry a message, author and date.
 */
object TagCommands {

    val commands: List<GitCommand> = listOf(
        GitCommand(
            id = "tag",
            name = "git tag",
            category = CommandCategory.TAG,
            difficulty = Difficulty.BEGINNER,
            summary = "Lists all tags in the repository.",
            syntax = listOf("git tag", "git tag -l \"v1.*\""),
            example = "List every release tag",
            output = "v1.3.0\nv1.4.0\nv1.4.1",
        ),
        GitCommand(
            id = "tag-list",
            name = "git tag -l",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists tags, optionally filtered with a glob pattern.",
            syntax = listOf("git tag -l \"v2.*\"", "git tag --list"),
            example = "List only v2 tags",
            output = "v2.0.0\nv2.1.0",
        ),
        GitCommand(
            id = "tag-annotated",
            name = "git tag -a",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Creates an annotated tag, storing a message, tagger name and date.",
            syntax = listOf("git tag -a v1.4.0 -m \"Release 1.4\""),
            example = "Tag the release with a message",
            output = "(tag created)",
        ),
        GitCommand(
            id = "tag-message",
            name = "git tag -m",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Creates an annotated tag with an inline message.",
            syntax = listOf("git tag -m \"Bugfix release\" v1.4.1"),
            example = "Annotate a bugfix release",
            output = "(tag created)",
        ),
        GitCommand(
            id = "tag-delete",
            name = "git tag -d",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Deletes a local tag.",
            syntax = listOf("git tag -d v1.4.0"),
            example = "Remove a mistagged version",
            output = "Deleted tag 'v1.4.0' (was 5c9e12a)",
        ),
        GitCommand(
            id = "tag-force",
            name = "git tag -f",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Moves an existing tag to a new commit (force).",
            syntax = listOf("git tag -f v1.4.0 4c5d6e"),
            example = "Re-point a tag after a fix",
            output = "Updated tag 'v1.4.0' (was 5c9e12a)",
        ),
        GitCommand(
            id = "tag-contains",
            name = "git tag --contains",
            category = CommandCategory.TAG,
            difficulty = Difficulty.ADVANCED,
            summary = "Lists tags whose history contains the given commit.",
            syntax = listOf("git tag --contains 4c5d6e"),
            example = "Which releases include this fix?",
            output = "v1.4.0\nv1.4.1",
        ),
        GitCommand(
            id = "tag-sort",
            name = "git tag --sort",
            category = CommandCategory.TAG,
            difficulty = Difficulty.ADVANCED,
            summary = "Sorts tags by version, date or other fields.",
            syntax = listOf("git tag --sort=-version:refname"),
            example = "List tags newest version first",
            output = "v2.1.0\nv2.0.0\nv1.4.1",
        ),
        GitCommand(
            id = "tag-notes",
            name = "git tag -n",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Lists tags with the first line of each annotated tag's message.",
            syntax = listOf("git tag -n"),
            example = "See what each tag is about",
            output = "v1.4.0 Release 1.4\nv1.4.1 Bugfix release",
        ),
        GitCommand(
            id = "describe",
            name = "git describe",
            category = CommandCategory.TAG,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Names the closest tag to the current commit plus distance, e.g. v1.4.0-3-g5c9e12a.",
            syntax = listOf("git describe", "git describe --tags", "git describe --always"),
            example = "Where in release history am I?",
            output = "v1.4.0-3-g5c9e12a",
        ),
    )
}
