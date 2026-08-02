package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.CommonError
import com.gitcheatsheet.app.domain.model.Comparison
import com.gitcheatsheet.app.domain.model.ComparisonRow
import com.gitcheatsheet.app.domain.model.GitAlias
import com.gitcheatsheet.app.domain.model.ShellShortcut

/**
 * Git Cheat Sheet — Tool catalogs.
 *
 * Common error explanations, ready-made aliases, terminal shortcuts and
 * the classic two-way comparisons with decision guidance.
 */
object ToolsCatalog {

    /** Common Git errors, each with cause and solution. */
    val commonErrors: List<CommonError> = listOf(
        CommonError(
            id = "err-1",
            title = "Please tell me who you are",
            message = "fatal: unable to auto-detect email address",
            cause = "No user.name/user.email configured for this repository.",
            solution = "git config --global user.name \"Ada\" && git config --global user.email \"ada@example.com\"",
        ),
        CommonError(
            id = "err-2",
            title = "Non-fast-forward rejected",
            message = "! [rejected] main -> main (non-fast-forward)",
            cause = "The remote has commits you don't have locally.",
            solution = "git pull --rebase (or git fetch && git rebase origin/main), resolve conflicts, then push.",
        ),
        CommonError(
            id = "err-3",
            title = "Failed to push some refs",
            message = "hint: Updates were rejected because the tip of your current branch is behind",
            cause = "Same as non-fast-forward: remote branch advanced since your last fetch.",
            solution = "Rebase onto origin/main, then push. Never --force blindly.",
        ),
        CommonError(
            id = "err-4",
            title = "You are in 'detached HEAD' state",
            message = "HEAD detached at 5c9e12a",
            cause = "You checked out a commit/tag directly instead of a branch.",
            solution = "git switch -c rescue to keep work here, or git switch <branch> to leave.",
        ),
        CommonError(
            id = "err-5",
            title = "Not a git repository",
            message = "fatal: not a git repository (or any of the parent directories)",
            cause = "You're in a directory that isn't inside a repository.",
            solution = "Run git init here (or cd into your repo folder).",
        ),
        CommonError(
            id = "err-6",
            title = "Nothing added to commit",
            message = "nothing added to commit but untracked files present",
            cause = "You ran git commit without staging anything.",
            solution = "git add <files> first — or use git commit -am for tracked modifications.",
        ),
        CommonError(
            id = "err-7",
            title = "Permission denied (publickey)",
            message = "git@github.com: Permission denied (publickey)",
            cause = "SSH key not configured or not registered on the hosting service.",
            solution = "ssh-keygen -t ed25519, add the .pub key to GitHub/GitLab, or switch to HTTPS remote.",
        ),
        CommonError(
            id = "err-8",
            title = "Authentication failed",
            message = "fatal: Authentication failed for 'https://github.com/...'",
            cause = "Wrong credentials, or a personal access token is required instead of a password.",
            solution = "Create a PAT with repo scope and use it as the password, or configure credential.helper.",
        ),
        CommonError(
            id = "err-9",
            title = "Merge conflict",
            message = "CONFLICT (content): Merge conflict in src/index.ts",
            cause = "Both sides changed the same lines.",
            solution = "Edit the file, remove markers, git add it, then git merge --continue / git rebase --continue.",
        ),
        CommonError(
            id = "err-10",
            title = "The following untracked files would be overwritten",
            message = "error: The following untracked working tree files would be overwritten by merge",
            cause = "You have an untracked file that would be replaced by the incoming change.",
            solution = "Move or delete the untracked file, or git stash -u, then retry.",
        ),
        CommonError(
            id = "err-11",
            title = "You have unstaged changes",
            message = "error: Your local changes to the following files would be overwritten by checkout",
            cause = "Switching branches would clobber uncommitted edits.",
            solution = "git stash, switch, then git stash pop — or commit the work first.",
        ),
        CommonError(
            id = "err-12",
            title = "LF will be replaced by CRLF",
            message = "warning: LF will be replaced by CRLF in package-lock.json",
            cause = "Line-ending mismatch between your OS and the repo's normalization.",
            solution = "Set core.autocrlf true (Windows) / input (macOS/Linux) and commit a .gitattributes.",
        ),
        CommonError(
            id = "err-13",
            title = "Pathspec did not match any files",
            message = "fatal: pathspec 'src' did not match any files",
            cause = "You referenced a file/path Git doesn't know.",
            solution = "Check spelling; for new files git add it first, and verify you're in the right directory.",
        ),
        CommonError(
            id = "err-14",
            title = "Unknown commit / bad revision",
            message = "fatal: bad revision '5c9e12a'",
            cause = "The hash doesn't exist locally — maybe it was never fetched.",
            solution = "git fetch --all first, then retry; verify the hash with git log.",
        ),
        CommonError(
            id = "err-15",
            title = "Remote origin already exists",
            message = "fatal: remote origin already exists.",
            cause = "You tried to add a remote with a name that's already configured.",
            solution = "git remote -v to inspect, git remote set-url origin <url> to fix, or remove it first.",
        ),
        CommonError(
            id = "err-16",
            title = "Reference does not exist / branch not found",
            message = "fatal: cannot lock ref ... reference already exists",
            cause = "A local branch name collides with a remote-tracking ref (e.g. branch 'origin').",
            solution = "Rename the local branch or delete the stale ref; avoid naming branches 'origin'.",
        ),
        CommonError(
            id = "err-17",
            title = "Couldn't find remote ref",
            message = "fatal: couldn't find remote ref main",
            cause = "The remote has no such branch — maybe it's named master, or it was deleted.",
            solution = "git ls-remote origin to list remote refs, then fetch the correct branch name.",
        ),
        CommonError(
            id = "err-18",
            title = "Failed to connect",
            message = "fatal: unable to access 'https://...': Could not resolve host",
            cause = "Network/DNS problem, or the repo doesn't exist at that URL.",
            solution = "Check connectivity and the URL; with proxies, configure http.proxy correctly.",
        ),
    )

    /** Ready-made aliases, grouped in the Aliases screen. */
    val aliases: List<GitAlias> = listOf(
        GitAlias("alias-co", "co", "checkout", "Checkout shorthand."),
        GitAlias("alias-br", "br", "branch", "List branches."),
        GitAlias("alias-ci", "ci", "commit", "Commit shorthand."),
        GitAlias("alias-st", "st", "status", "Quick status."),
        GitAlias("alias-stash", "sh", "stash", "Stash shorthand."),
        GitAlias("alias-lg", "lg", "log --graph --oneline --decorate --all", "A beautiful one-line history graph."),
        GitAlias("alias-l1", "l1", "log --oneline -10", "Last ten commits, one line each."),
        GitAlias("alias-unstage", "unstage", "reset HEAD --", "Unstage files safely."),
        GitAlias("alias-last", "last", "log -1 HEAD --stat", "Show the last commit with its stats."),
        GitAlias("alias-amend", "amend", "commit --amend --no-edit", "Amend without opening the editor."),
        GitAlias("alias-squash", "squash", "merge --squash", "Squash-merge the current branch."),
        GitAlias("alias-sync", "sync", "pull --rebase && push", "Sync with the remote in one go."),
    )

    /** Terminal shortcuts every Git user should know. */
    val shortcuts: List<ShellShortcut> = listOf(
        ShellShortcut("sc-1", "Tab", "Autocomplete", "Tab-completes commands, branches and file names in most shells."),
        ShellShortcut("sc-2", "Tab Tab", "Cycle completions", "Press Tab twice to cycle through completion candidates."),
        ShellShortcut("sc-3", "↑ / ↓", "History", "Scroll through previous commands — a big time saver for long git commands."),
        ShellShortcut("sc-4", "Ctrl + R", "Reverse search", "Search your command history interactively (Ctrl + S forwards)."),
        ShellShortcut("sc-5", "Ctrl + W", "Delete word", "Erase the last word without killing the whole line."),
        ShellShortcut("sc-6", "Ctrl + U", "Clear line", "Delete everything from the cursor to the start of the line."),
        ShellShortcut("sc-7", "Ctrl + K", "Kill to end", "Delete everything from the cursor to the end of the line."),
        ShellShortcut("sc-8", "Ctrl + A / Ctrl + E", "Line start / end", "Jump the cursor to the start or end of the line."),
        ShellShortcut("sc-9", "Ctrl + L", "Clear screen", "Clear the terminal while keeping your command history."),
        ShellShortcut("sc-10", "Ctrl + C", "Interrupt", "Cancel the running git command and return to the prompt."),
        ShellShortcut("sc-11", "!!", "Repeat last", "Re-run the previous command: sudo !! is the classic."),
        ShellShortcut("sc-12", "!$", "Last argument", "Expands to the last argument of the previous command."),
        ShellShortcut("sc-13", "git config --global alias", "Aliases", "Set aliases like 'git st' → 'git status' for daily speed."),
        ShellShortcut("sc-14", "git help -a", "List commands", "Show every available git command with a short description."),
        ShellShortcut("sc-15", "git log --oneline | head", "Pipe history", "Combine git with standard shell tools for filtering and counting."),
        ShellShortcut("sc-16", "Ctrl + D", "Exit shell", "Close the shell session (when the prompt is empty)."),
    )

    /** The classic Git comparisons. */
    val comparisons: List<Comparison> = listOf(
        Comparison(
            id = "cmp-merge-rebase",
            title = "Merge vs Rebase",
            subtitle = "Two ways to integrate changes. History style vs history rewriting.",
            rows = listOf(
                ComparisonRow("History shape", "Creates a merge commit; preserves branch topology", "Linear; replays commits onto the new base"),
                ComparisonRow("Commit hashes", "Existing commits keep their hashes", "All replayed commits get new hashes"),
                ComparisonRow("Conflict handling", "One merge-time conflict set", "Conflicts appear per-commit, possibly repeatedly"),
                ComparisonRow("Safety on shared branches", "Safe — never rewrites pushed history", "Dangerous — rewrites history, needs force-push"),
                ComparisonRow("Traceability", "Merge commit records the branch's existence", "No record of the branch after cleanup"),
                ComparisonRow("History readability", "Detailed but cluttered with merge commits", "Clean, easy-to-follow linear story"),
                ComparisonRow("Best for", "Shared branches, long-lived features, releases", "Personal branches before pushing, tidy PRs"),
                ComparisonRow("Undo", "git merge --abort / revert the merge", "git reflog + reset, or rebase --abort"),
            ),
            chooseLeft = listOf(
                "The branch was already pushed and teammates pulled it",
                "You want an explicit record that the feature existed",
                "A merge commit showing 'feature/login merged' is valuable",
                "You prefer solving all conflicts at once",
            ),
            chooseRight = listOf(
                "The branch is local or only yours",
                "You want a clean, linear main history",
                "You're preparing a PR for review",
                "You rebase onto main daily to stay current",
            ),
            verdict = "Default to merge on shared branches; use rebase for local cleanup and before opening a PR. Never rebase history others already have.",
        ),
        Comparison(
            id = "cmp-reset-revert",
            title = "Reset vs Revert",
            subtitle = "Two ways to undo. History rewriting vs history preserving.",
            rows = listOf(
                ComparisonRow("What it does", "Moves the current branch pointer (optionally discards changes)", "Creates a new commit that inverses a previous one"),
                ComparisonRow("History", "Rewrites it — the undone commit disappears", "Preserves it — the undone commit stays visible"),
                ComparisonRow("Safety on shared branches", "Unsafe: others' clones diverge", "Safe: push and everyone updates cleanly"),
                ComparisonRow("Scope", "The whole branch position", "A single commit (or range) of changes"),
                ComparisonRow("Working tree", "--soft keeps, --mixed unstages, --hard discards", "Applied as new working-tree changes, then committed"),
                ComparisonRow("Merge commits", "Resets them trivially", "Reverting merges needs -m <parent>"),
                ComparisonRow("Best for", "Local cleanup, unstaging, rewriting history", "Undoing pushed work, fixing production issues"),
                ComparisonRow("Recovery", "Reflog + git fsck --lost-found", "Revert the revert"),
            ),
            chooseLeft = listOf(
                "The commits you want to undo were never pushed",
                "You need to unstage files or rewind the branch",
                "You're doing interactive history cleanup",
            ),
            chooseRight = listOf(
                "The commit is already on a shared remote",
                "Teammates have pulled the history",
                "You want an auditable 'undid X' trail in the log",
            ),
            verdict = "Rule of thumb: local work → reset; pushed work → revert. Reset rewrites, revert records.",
        ),
        Comparison(
            id = "cmp-switch-checkout",
            title = "Switch vs Checkout",
            subtitle = "The modern focused command vs the classic Swiss-army knife.",
            rows = listOf(
                ComparisonRow("Purpose", "Switching branches only (with -c to create)", "Branches, files, commits — a general tool"),
                ComparisonRow("File restore", "Not supported — that's git restore's job", "git checkout -- <file> discards file changes"),
                ComparisonRow("Safety", "Refuses operations that lose changes", "Can overwrite working tree in some paths"),
                ComparisonRow("Detach", "Explicit: git switch --detach", "Automatic when checking out a commit"),
                ComparisonRow("Previous branch", "git switch - — one step", "git checkout - — one step"),
                ComparisonRow("Create + switch", "git switch -c <branch>", "git checkout -b <branch>"),
                ComparisonRow("Remote branch checkout", "git switch --track origin/x", "git checkout --track origin/x"),
                ComparisonRow("Best for", "Daily branch hopping on modern codebases", "Legacy habits, scripts, file restores"),
            ),
            chooseLeft = listOf(
                "You just want to change branches",
                "You like explicit, single-purpose commands",
                "You want protection against losing changes",
            ),
            chooseRight = listOf(
                "You're restoring files from the index or a commit",
                "You work on scripts written years ago",
                "You want one command for every job",
            ),
            verdict = "Prefer git switch for branches and git restore for files; keep checkout in your toolbox for scripts and legacy muscle memory.",
        ),
    )
}
