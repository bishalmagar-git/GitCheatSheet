package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.GitTip

/**
 * Git Cheat Sheet — Tips catalog.
 *
 * Short pieces of wisdom for the Random Tip card and the Learn hub.
 */
object TipsCatalog {

    val all: List<GitTip> = listOf(
        GitTip("tip-1", "Commit early and often — small commits are easy to review, revert and bisect."),
        GitTip("tip-2", "Write commit messages that explain WHY, not just what changed."),
        GitTip("tip-3", "Use git commit --amend --no-edit to fold small fixes into your last commit."),
        GitTip("tip-4", "Never force-push to a shared branch — use --force-with-lease if you must."),
        GitTip("tip-5", "git stash -u also stashes untracked files; git stash -a includes ignored ones."),
        GitTip("tip-6", "git reflog is your undo for almost anything — even deleted branches."),
        GitTip("tip-7", "git bisect run with a test script finds a bug's commit automatically."),
        GitTip("tip-8", "Aliases pay off: co, ci, st, br, lg are enough for a decade of daily use."),
        GitTip("tip-9", "git diff --check before committing catches trailing whitespace."),
        GitTip("tip-10", "Use diff3 conflict style to see the base version inside conflict markers."),
        GitTip("tip-11", "git pull --rebase keeps history linear — but never rebase shared branches."),
        GitTip("tip-12", "A shallow clone (--depth 1) is perfect for quick CI-style checkouts."),
        GitTip("tip-13", "git branch --merged lists branches safe to delete."),
        GitTip("tip-14", "Set rerere.enabled true once; Git then auto-resolves repeated conflicts."),
        GitTip("tip-15", "git log --oneline --graph --all shows the full branch topology at a glance."),
        GitTip("tip-16", "git status --short shows a compact state; '??' means untracked."),
        GitTip("tip-17", "Never commit credentials — test with git check-ignore before pushing."),
        GitTip("tip-18", "git switch - returns to your previous branch instantly."),
        GitTip("tip-19", "Fix the message of the last commit with git commit --amend, not a new commit."),
        GitTip("tip-20", "git reset --hard is destructive — double-check HEAD before running it."),
        GitTip("tip-21", "Use --depth and --shallow-since for partial clones of huge repositories."),
        GitTip("tip-22", "git blame -L 10,20 file shows exactly who changed the lines that matter."),
        GitTip("tip-23", "Annotated tags (-a) carry messages and are the right tool for releases."),
        GitTip("tip-24", "git merge --no-ff keeps feature branches visible in history."),
        GitTip("tip-25", "git worktree add lets you check out another branch without stashing."),
        GitTip("tip-26", "grep inside Git with git grep — it only searches tracked files."),
        GitTip("tip-27", "git log -S\"symbol\" finds commits that added or removed that string."),
        GitTip("tip-28", "Autostash: git pull --autostash pulls cleanly over uncommitted work."),
        GitTip("tip-29", "git cherry-pick -x records where a commit came from in its message."),
        GitTip("tip-30", "git archive -o release.zip HEAD ships clean source without .git."),
        GitTip("tip-31", "Set core.editor to your favorite editor once, and enjoy it everywhere."),
        GitTip("tip-32", "git shortlog -sn is the fastest way to build contribution stats."),
        GitTip("tip-33", "Squash fixup commits with git commit --fixup and rebase --autosquash."),
        GitTip("tip-34", "git revert is the safe way to undo pushed work — it never rewrites history."),
        GitTip("tip-35", "Check where you are in release history with git describe."),
        GitTip("tip-36", "git clean -n previews deletions; only -f actually deletes."),
        GitTip("tip-37", "Keep your fork current: fetch upstream and merge into main regularly."),
        GitTip("tip-38", "A good commit message reads like a sentence: 'Fix token refresh on expiry'."),
        GitTip("tip-39", "git log --follow tracks a file across renames."),
        GitTip("tip-40", "Hooks are per-machine — commit them via a manager like Husky so the team shares them."),
    )
}
