package com.gitcheatsheet.app.domain.model

import androidx.compose.runtime.Immutable

/**
 * Git Cheat Sheet — Command category.
 *
 * Every command belongs to exactly one category. Categories power the filter
 * chips on the Commands screen and the grouping of the sticky list headers.
 * [label] is user-facing; [ordinal] drives default sort order.
 */
@Immutable
enum class CommandCategory(val label: String) {
    GETTING_STARTED("Getting Started"),
    REPOSITORY("Repository"),
    CONFIGURATION("Configuration"),
    STAGING("Staging"),
    BRANCH("Branch"),
    COMMIT("Commit"),
    MERGE("Merge"),
    REMOTE("Remote"),
    PUSH("Push"),
    PULL("Pull"),
    CLONE("Clone"),
    FETCH("Fetch"),
    LOG("Log"),
    DIFF("Diff"),
    RESET("Reset"),
    RESTORE("Restore"),
    CHECKOUT("Checkout"),
    SWITCH("Switch"),
    CHERRY_PICK("Cherry Pick"),
    REBASE("Rebase"),
    TAG("Tag"),
    STASH("Stash"),
    CONFLICT("Conflict"),
    UNDO("Undo"),
    ALIASES("Aliases"),
    SUBMODULES("Submodules"),
    WORKTREE("Worktree"),
    BISECT("Bisect"),
    REFLOG("Reflog"),
    ADVANCED("Advanced"),
}

/** Learning effort of a command or concept. */
@Immutable
enum class Difficulty(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced"),
}
