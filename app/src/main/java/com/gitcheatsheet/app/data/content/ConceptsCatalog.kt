package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.GitConcept

/**
 * Git Cheat Sheet — Concept catalog.
 *
 * The fundamental ideas behind Git, explained in plain language with
 * analogies, notes, mistakes and cross-links. Powers the Git Basics
 * screen and the Flashcard deck.
 */
object ConceptsCatalog {

    val all: List<GitConcept> = listOf(
        GitConcept(
            id = "repository",
            name = "Repository",
            definition = "A repository (repo) is the data structure Git uses to track the history of a project: all commits, branches, tags and objects, stored in the .git folder.",
            analogy = "Like a complete scrapbook of your project — every photo (commit), page (branch) and caption (message), kept in one box.",
            notes = listOf(
                "The .git directory contains the entire history; delete it and Git forgets everything.",
                "A repository can be local, remote, bare (no working tree, servers only), or shallow (partial history).",
            ),
            commonMistakes = listOf(
                "Deleting the .git folder thinking it's clutter — it is the repository.",
                "Nesting a repository inside another without submodules.",
            ),
            example = "git init creates a new repository.",
            relatedIds = listOf("working-directory", "clone", "remote"),
        ),
        GitConcept(
            id = "working-directory",
            name = "Working Directory",
            definition = "The set of files you currently see and edit in your editor — one checked-out snapshot plus your uncommitted changes.",
            analogy = "Your actual desk: papers (files) are laid out for editing; what's on the desk isn't necessarily archived yet.",
            notes = listOf(
                "Git tracks the working directory's state compared to the index and HEAD.",
                "Untracked files live only here until added.",
            ),
            commonMistakes = listOf(
                "Assuming all files in the folder are tracked — untracked and ignored files are not.",
            ),
            example = "Editing src/index.ts changes the working directory, visible with git status.",
            relatedIds = listOf("index", "head", "commit"),
        ),
        GitConcept(
            id = "index",
            name = "Index (Staging Area)",
            definition = "A middle ground between your working directory and the repository: the set of changes you have told Git to include in the next commit.",
            analogy = "A tray next to your desk where you sort which papers go into the next archive folder.",
            notes = listOf(
                "git add moves changes into the index; git commit locks them into history.",
                "The index can hold a mix: some files staged, some not.",
                "It's also called the staging area.",
            ),
            commonMistakes = listOf(
                "Forgetting to git add and committing nothing.",
                "Committing too much at once because everything was staged together.",
            ),
            example = "git add README.md then git commit -m \"Update readme\".",
            relatedIds = listOf("working-directory", "commit", "head"),
        ),
        GitConcept(
            id = "head",
            name = "HEAD",
            definition = "A special pointer to the commit you currently have checked out — usually the tip of your current branch. When detached, it points directly at a commit.",
            analogy = "A bookmark that shows exactly where you are in the book (history).",
            notes = listOf(
                "HEAD moves with every commit, checkout, merge and reset.",
                "The reflog records every move of HEAD — your safety net.",
                "HEAD~1 means the parent of HEAD; HEAD@{2} means HEAD two moves ago.",
            ),
            commonMistakes = listOf(
                "Committing in detached HEAD state and losing the commit's branch reference.",
            ),
            example = "git log shows the commits reachable from HEAD.",
            relatedIds = listOf("branch", "detached-head", "reflog", "commit"),
        ),
        GitConcept(
            id = "branch",
            name = "Branch",
            definition = "A lightweight, movable pointer to a commit. Branching lets you develop features in isolation and merge them back later.",
            analogy = "A bookmark at a specific page; moving the bookmark along the book is how the branch advances.",
            notes = listOf(
                "Creating a branch is instant — it just writes a pointer.",
                "Branches only track where they point; they record no separate copy.",
                "The default branch is usually called main (formerly master).",
            ),
            commonMistakes = listOf(
                "Confusing branches with copies of files.",
                "Working on main for everything and never branching.",
            ),
            example = "git switch -c feature/login creates and checks out a new branch.",
            relatedIds = listOf("head", "merge", "checkout", "commit"),
        ),
        GitConcept(
            id = "remote",
            name = "Remote",
            definition = "A named bookmark to another repository, usually hosted on a server. Remotes let you fetch and push commits between repositories.",
            analogy = "The address of another office where a second copy of the scrapbook lives; 'origin' is the main office.",
            notes = listOf(
                "origin is the conventional name for the primary remote after clone.",
                "A repo can have many remotes (origin, upstream, backup…).",
                "Remote-tracking branches (origin/main) record what the remote last reported.",
            ),
            commonMistakes = listOf(
                "Thinking a remote is a branch — it's a whole repository.",
                "Pushing to someone else's remote without a fork or permission.",
            ),
            example = "git remote add origin https://github.com/user/repo.git",
            relatedIds = listOf("clone", "push", "fetch", "origin"),
        ),
        GitConcept(
            id = "merge",
            name = "Merge",
            definition = "Combining two lines of history into one: the changes from another branch are integrated into the current branch, typically producing a merge commit.",
            analogy = "Glueing two alternate endings of a story into one final version — where both changed the same page, a human must decide.",
            notes = listOf(
                "Fast-forward merges need no commit when the other branch is ahead.",
                "Conflicts happen when both sides changed the same lines.",
                "Merging does not destroy either branch.",
            ),
            commonMistakes = listOf(
                "Merging without pulling latest main first, creating repeated conflicts.",
                "Using --force to 'fix' merge problems instead of resolving conflicts.",
            ),
            example = "git switch main && git merge feature/login",
            relatedIds = listOf("branch", "merge-conflict", "fast-forward", "rebase"),
        ),
        GitConcept(
            id = "commit",
            name = "Commit",
            definition = "A snapshot of the staged changes, permanently recorded with a message, author, timestamp and unique hash. Commits form Git's history.",
            analogy = "A dated page in the project diary that says 'this is how things looked, and here's why I changed them'.",
            notes = listOf(
                "A commit records changes, not whole files — but the snapshot is complete.",
                "Commit messages should explain the why, not just the what.",
                "Small, focused commits are far easier to review, revert and bisect.",
            ),
            commonMistakes = listOf(
                "Huge 'WIP' commits that mix many unrelated changes.",
                "Committing secrets, build output or credentials.",
                "Writing commit messages like 'fix stuff'.",
            ),
            example = "git add . && git commit -m \"Add search feature\"",
            relatedIds = listOf("index", "head", "log", "sha"),
        ),
        GitConcept(
            id = "tag",
            name = "Tag",
            definition = "A permanent, named pointer to a specific commit, usually used to mark release versions. Annotated tags carry a message and signature.",
            analogy = "A red ribbon tied into a page of the book: 'this is version 1.4 right here'.",
            notes = listOf(
                "Lightweight tags are just names; annotated tags store extra data.",
                "Tags do not move as branches do — they pin one commit forever.",
                "Push tags explicitly: git push --tags.",
            ),
            commonMistakes = listOf(
                "Forgetting that tags are not pushed automatically.",
                "Tagging before all release work is merged.",
            ),
            example = "git tag -a v1.4.0 -m \"Release 1.4\"",
            relatedIds = listOf("branch", "commit", "describe"),
        ),
        GitConcept(
            id = "rebase",
            name = "Rebase",
            definition = "Reapplying your branch's commits on top of another branch's latest commits, creating a linear history without merge commits.",
            analogy = "Rewriting your diary entries so they read as if they were written after the new facts — same content, different ordering.",
            notes = listOf(
                "Rebase rewrites history — never rebase shared, pushed branches.",
                "Interactive rebase (-i) can reorder, squash, reword and drop commits.",
                "The result is identical content with different hashes.",
            ),
            commonMistakes = listOf(
                "Rebasing public history and force-pushing over teammates' work.",
                "Rebasing during a long session without resolving conflicts carefully.",
            ),
            example = "git switch feature/login && git rebase main",
            relatedIds = listOf("merge", "squash", "cherry-pick", "push"),
        ),
        GitConcept(
            id = "cherry-pick",
            name = "Cherry-pick",
            definition = "Copying the changes of a specific commit onto your current branch, creating a new commit with the same changes but a new hash.",
            analogy = "Plucking one solved puzzle piece from another puzzle and fitting it into yours.",
            notes = listOf(
                "Useful for porting bugfixes across release branches.",
                "The original commit remains untouched.",
                "Conflicts are resolved exactly like a merge.",
            ),
            commonMistakes = listOf(
                "Cherry-picking a whole series when a merge would be simpler.",
            ),
            example = "git cherry-pick 5c9e12a",
            relatedIds = listOf("merge", "commit", "rebase"),
        ),
        GitConcept(
            id = "detached-head",
            name = "Detached HEAD",
            definition = "The state where HEAD points directly at a commit instead of a branch. Commits made here are not referenced by any branch.",
            analogy = "Standing on a specific page of the book instead of at a bookmark — safe to look around, but new notes written there aren't pinned to a bookmark.",
            notes = listOf(
                "You get there by checking out a commit, tag or SHA directly.",
                "Git warns you; the reflog can still recover lost commits.",
                "Create a branch to keep work done in detached HEAD: git switch -c rescue.",
            ),
            commonMistakes = listOf(
                "Making commits in detached HEAD and switching away — losing them from view.",
            ),
            example = "git checkout 4c5d6e  →  HEAD is now in 'detached HEAD' state",
            relatedIds = listOf("head", "branch", "checkout", "reflog"),
        ),
        GitConcept(
            id = "merge-conflict",
            name = "Merge Conflict",
            definition = "What happens when two branches changed the same lines differently and Git cannot decide which version to keep — a human must resolve it.",
            analogy = "Two editors rewrote the same paragraph differently; the chief editor must pick, blend or rewrite.",
            notes = listOf(
                "Conflict markers (<<<<<<<, =======, >>>>>>>) show both versions and the merge base.",
                "Resolve by editing, staging with git add, then continuing the merge/rebase.",
                "Conflicts are not errors — they are normal collaboration.",
                "diff3-style markers show the base version too: merge.conflictStyle diff3.",
            ),
            commonMistakes = listOf(
                "Resolving by deleting everything.",
                "Forgetting to git add resolved files before continuing.",
                "Panicking and resetting away valuable work from both sides.",
            ),
            example = "After git merge: git mergetool or edit conflict markers, then git add and git merge --continue.",
            relatedIds = listOf("merge", "rebase", "checkout", "commit"),
        ),
        GitConcept(
            id = "origin",
            name = "Origin",
            definition = "The conventional name Git gives to the remote you cloned from — the primary remote of the project.",
            analogy = "The address of headquarters, kept in your contacts under the name 'origin'.",
            notes = listOf(
                "origin/main means 'the main branch as last fetched from origin'.",
                "You can rename or add remotes; origin is just a convention.",
            ),
            commonMistakes = listOf(
                "Pushing to origin when you should push to your fork's remote first.",
            ),
            example = "git remote -v shows origin's fetch and push URLs.",
            relatedIds = listOf("remote", "clone", "fork", "push"),
        ),
        GitConcept(
            id = "fork",
            name = "Fork",
            definition = "A personal server-side copy of someone else's repository, used to contribute without direct write access. You push to your fork and send a pull request.",
            analogy = "Taking a photocopy of a colleague's binder so you can add your pages; the owner then decides which pages to include.",
            notes = listOf(
                "Forking happens on the hosting service (GitHub, GitLab…), not in Git itself.",
                "Keep your fork in sync by fetching from the original (upstream) repo.",
                "A fork is a full remote repository — not a branch.",
            ),
            commonMistakes = listOf(
                "Trying to push directly to the original repository without permission.",
                "Never syncing the fork, so it drifts from upstream.",
            ),
            example = "On GitHub: Fork → git clone <your-fork-url> → git remote add upstream <original-url>",
            relatedIds = listOf("remote", "clone", "pull-request", "origin"),
        ),
        GitConcept(
            id = "clone",
            name = "Clone",
            definition = "Creating a local copy of a repository, including its full history, and wiring up the source as the origin remote.",
            analogy = "Renting the full archives of a project — every version of every file, plus a hotline to the original office.",
            notes = listOf(
                "A normal clone has a working tree; --bare and --mirror clones don't.",
                "Shallow clones (--depth 1) copy limited history for speed.",
            ),
            commonMistakes = listOf(
                "Assuming clones copy the server's branches as local branches.",
                "Cloning with HTTPS and being asked for credentials constantly.",
            ),
            example = "git clone https://github.com/user/repo.git",
            relatedIds = listOf("remote", "origin", "repository"),
        ),
        GitConcept(
            id = "pull-request",
            name = "Pull Request",
            definition = "A proposal on a hosting platform to merge changes from one branch (often in a fork) into another, with review, discussion and CI checks.",
            analogy = "Submitting a written proposal with your pages attached; the maintainers review, request edits, and approve or reject.",
            notes = listOf(
                "The underlying Git operation is a merge (or rebase).",
                "Reviewers comment on lines; CI can block merging.",
                "Merge conflict? Update your branch with main and resolve.",
            ),
            commonMistakes = listOf(
                "Opening a giant PR that is impossible to review.",
                "Not keeping the PR branch updated with main.",
            ),
            example = "git push -u origin feature/login → open PR on GitHub → merge",
            relatedIds = listOf("fork", "merge", "push", "remote"),
        ),
        GitConcept(
            id = "fetch",
            name = "Fetch",
            definition = "Downloading new commits and refs from a remote into your repository — updating origin/* branches — without touching your working files.",
            analogy = "Checking the mail for new letters and filing them into your archive, without moving your furniture.",
            notes = listOf(
                "git fetch is always safe — it changes nothing you work on.",
                "git pull = git fetch + merge (or rebase).",
                "Remote-tracking branches update on fetch.",
            ),
            commonMistakes = listOf(
                "Confusing fetch with pull — fetch alone never updates your branch.",
            ),
            example = "git fetch origin  →  git log origin/main..HEAD",
            relatedIds = listOf("pull", "remote", "remote-tracking-branch", "push"),
        ),
        GitConcept(
            id = "push",
            name = "Push",
            definition = "Uploading your local commits to a remote branch. Non-fast-forward pushes are rejected unless you force them.",
            analogy = "Mailing your new pages to the archive office; the office rejects mail that would overwrite newer pages.",
            notes = listOf(
                "git push -u origin <branch> also sets upstream tracking.",
                "--force-with-lease is the safe force: it refuses if the remote moved.",
                "Pushing rewrites nothing locally; force-push can rewrite remotely.",
            ),
            commonMistakes = listOf(
                "Force-pushing over teammates' work.",
                "Pushing after committing secrets or build files.",
            ),
            example = "git push -u origin feature/login",
            relatedIds = listOf("fetch", "remote", "pull", "origin"),
        ),
        GitConcept(
            id = "blob",
            name = "Blob",
            definition = "A binary large object: the content of one file at one point in history, stored compressed and identified by its SHA-1 hash.",
            analogy = "A single page of the scrapbook stored in the archive — pages are shared and reused across versions.",
            notes = listOf(
                "Blobs store content only — no filename. Trees map names to blobs.",
                "Identical content is stored once (deduplication).",
                "Inspect with git cat-file -p <hash>.",
            ),
            commonMistakes = listOf(
                "Assuming Git stores files as 'whole copies per version' — it deduplicates.",
            ),
            example = "git hash-object file.txt shows the blob's hash.",
            relatedIds = listOf("tree", "commit-object", "sha"),
        ),
        GitConcept(
            id = "tree",
            name = "Tree",
            definition = "A directory snapshot: a list of names, modes and hashes pointing to blobs (files) and other trees (subdirectories).",
            analogy = "A table of contents page listing every page (blob) and chapter (subdirectory) and where to find each.",
            notes = listOf(
                "Every commit points to exactly one root tree.",
                "Trees, like blobs, are immutable and content-addressed.",
            ),
            commonMistakes = listOf(
                "Forgetting file modes (executable bit) are part of the tree.",
            ),
            example = "git ls-tree -r HEAD lists the whole tree at HEAD.",
            relatedIds = listOf("blob", "commit-object", "sha"),
        ),
        GitConcept(
            id = "commit-object",
            name = "Commit Object",
            definition = "A Git object holding metadata: the tree hash, parent commit hash(es), author, committer, timestamp and message.",
            analogy = "The archive's index card for one snapshot: which pages (tree), which previous snapshot (parent), who and when, and a note (message).",
            notes = listOf(
                "A commit's hash covers all its metadata — change anything, and the hash changes.",
                "Merges have two parents; the root commit has none.",
                "git cat-file -p HEAD shows a commit object's internals.",
            ),
            commonMistakes = listOf(
                "Thinking a commit stores a diff — it stores a snapshot (the tree).",
            ),
            example = "git cat-file -p 5c9e12a",
            relatedIds = listOf("tree", "sha", "commit", "parent"),
        ),
        GitConcept(
            id = "sha",
            name = "SHA (Commit Hash)",
            definition = "The 40-character (now 64 for SHA-256 repos) hex identifier of a Git object, computed from its full content. Short hashes like 5c9e12a are unambiguous abbreviations.",
            analogy = "A fingerprint: unique to the exact content, unforgeable in practice, and the same everywhere in the world.",
            notes = listOf(
                "The hash is content-addressed — identical content always yields the same hash.",
                "Any edit creates a brand-new hash, which is how history integrity works.",
                "Use 7-12 character short hashes in daily work.",
            ),
            commonMistakes = listOf(
                "Googling a commit hash — hashes are repo-specific.",
            ),
            example = "git log --oneline shows short hashes like 5c9e12a.",
            relatedIds = listOf("commit-object", "blob", "tree"),
        ),
        GitConcept(
            id = "fast-forward",
            name = "Fast-forward",
            definition = "When the current branch's history is fully contained in the incoming branch, Git can simply move the pointer forward — no merge commit needed.",
            analogy = "Your bookmark moves forward along already-written pages; nothing needs stitching together.",
            notes = listOf(
                "git merge --ff-only enforces this behavior.",
                "git merge --no-ff forces a merge commit even when a fast-forward is possible.",
                "Fast-forwards cannot happen when the branches diverged.",
            ),
            commonMistakes = listOf(
                "Being confused why 'git pull' sometimes merges and sometimes fast-forwards.",
            ),
            example = "git switch main && git merge feature/login → 'Fast-forward'",
            relatedIds = listOf("merge", "branch", "pull"),
        ),
        GitConcept(
            id = "squash",
            name = "Squash",
            definition = "Combining several commits into one. git merge --squash folds a branch's commits into a single staged change; interactive rebase can squash arbitrarily.",
            analogy = "Crushing a week of diary entries into one page: 'Week 3 — built the login page'.",
            notes = listOf(
                "Squashing loses individual history but keeps the net change.",
                "Prefer squashing feature work before merging to main for a clean log.",
                "Rebase --autosquash automates folding fixup commits.",
            ),
            commonMistakes = listOf(
                "Squashing after the branch was shared with others (rewrites history).",
            ),
            example = "git rebase -i HEAD~3 → change 'pick' to 'squash' for the last two commits",
            relatedIds = listOf("rebase", "merge", "commit"),
        ),
        GitConcept(
            id = "revert",
            name = "Revert",
            definition = "Creating a new commit that undoes another commit's changes, leaving history untouched — the safe way to reverse shared work.",
            analogy = "Issuing a correction note instead of tearing out the page: the original stays, and everyone can see what was undone and why.",
            notes = listOf(
                "Revert never rewrites history, so it is safe on shared branches.",
                "Reverting a merge needs -m to choose the parent to keep.",
                "You can revert a revert to re-apply changes.",
            ),
            commonMistakes = listOf(
                "Using reset --hard on shared branches instead of revert.",
            ),
            example = "git revert 5c9e12a",
            relatedIds = listOf("commit", "reset", "merge", "undo"),
        ),
        GitConcept(
            id = "reset",
            name = "Reset",
            definition = "Moving the current branch pointer to another commit, optionally unstaging changes (--mixed, default) or discarding working-tree changes too (--hard).",
            analogy = "Rewinding your bookmark to an earlier page; the pages you skip are only 'unpinned' — soft/mixed keep your notes, hard throws them away.",
            notes = listOf(
                "--soft keeps changes staged; --mixed unstages them; --hard discards them.",
                "Reset moves the current branch only — it doesn't touch other branches or remotes.",
                "Recoverable via reflog, unless you ran git gc.",
            ),
            commonMistakes = listOf(
                "git reset --hard on shared branches — it rewrites their history.",
                "Forgetting that reset changes the working tree with --hard.",
            ),
            example = "git reset --soft HEAD~1",
            relatedIds = listOf("revert", "reflog", "restore", "undo"),
        ),
        GitConcept(
            id = "hooks",
            name = "Hooks",
            definition = "Scripts in .git/hooks that Git runs at key moments — pre-commit, commit-msg, pre-push, post-merge and more — to automate checks and policies.",
            analogy = "Checklists taped to the archive room door: no entry without lint passing.",
            notes = listOf(
                "Hooks are per-repository and not versioned; teams share them via tools like Husky.",
                "Exit code non-zero blocks the operation.",
                "Common uses: linting, tests, secret scanning, message conventions.",
            ),
            commonMistakes = listOf(
                "Committing with --no-verify to skip the hook, then wondering why CI fails.",
            ),
            example = "#!/bin/sh\nnpm run lint",
            relatedIds = listOf("commit", "push", "workflow"),
        ),
        GitConcept(
            id = "submodules",
            name = "Submodules",
            definition = "Embedding another repository inside yours at a pinned commit, so it can evolve independently while your repo records exactly which version you use.",
            analogy = "A binder that includes another binder wholesale, with a sticky note recording its edition number.",
            notes = listOf(
                "The parent records a commit hash, not the submodule's files.",
                "Cloning requires --recursive (or git submodule update --init).",
                "Update submodule pointers explicitly and commit the bump.",
            ),
            commonMistakes = listOf(
                "Forgetting --recursive when cloning and seeing empty folders.",
                "Committing inside a submodule without pushing it.",
            ),
            example = "git submodule add https://github.com/user/lib.git vendor/lib",
            relatedIds = listOf("repository", "clone", "remote"),
        ),
        GitConcept(
            id = "gitignore",
            name = ".gitignore",
            definition = "A file listing patterns Git should ignore: build output, secrets, local config and other files that must never be committed.",
            analogy = "A 'do not archive' label list for the desk: coffee cups, sticky notes and rough drafts stay out of the archive.",
            notes = listOf(
                "Already-tracked files are NOT ignored until untracked with git rm --cached.",
                "Patterns: *.log, build/, node_modules/, !keep.me, secrets.*.",
                "Global ignores via core.excludesFile cover every repo on your machine.",
            ),
            commonMistakes = listOf(
                "Committing .env or credentials because they weren't ignored yet.",
                "Ignoring files by pattern that is too broad (e.g. *.txt).",
            ),
            example = "node_modules/\n*.log\n.env",
            relatedIds = listOf("repository", "working-directory", "commit"),
        ),
        GitConcept(
            id = "lfs",
            name = "LFS (Large File Storage)",
            definition = "An extension that stores large binary files outside the repository (on an LFS server), keeping Git fast while tracking pointers in the repo.",
            analogy = "The archive stores a slip saying 'original kept in the big storage building' instead of hauling the heavy crate into the office.",
            notes = listOf(
                "Use for binaries, assets, models, datasets — not for text or code.",
                "Requires the git-lfs extension and a hosting service that supports it.",
                "Tracking happens through .gitattributes.",
            ),
            commonMistakes = listOf(
                "Adding large files to Git first and migrating later — that bloats history forever.",
            ),
            example = "git lfs track \"*.psd\"",
            relatedIds = listOf("repository", "blob", "gitignore"),
        ),
        GitConcept(
            id = "remote-tracking-branch",
            name = "Remote-tracking branch",
            definition = "A local record of a remote branch's last-known state, named like origin/main. Updated by fetch and push; read-only to you.",
            analogy = "A letter from the office updating the status of their archive — informational, not your own notes.",
            notes = listOf(
                "You cannot check out remote-tracking branches directly; create a local branch instead.",
                "git fetch updates them; git status compares your branch against them.",
                "git branch -r lists them.",
            ),
            commonMistakes = listOf(
                "Editing 'origin/main' — it's a mirror, not a branch of yours.",
            ),
            example = "git log origin/main..HEAD shows commits you have but the remote doesn't.",
            relatedIds = listOf("fetch", "push", "remote", "branch"),
        ),
        GitConcept(
            id = "upstream",
            name = "Upstream",
            definition = "The remote you track (origin, or the canonical repo for a fork). 'Setting upstream' wires your branch to a remote branch for push/pull.",
            analogy = "Your designated supplier of updates: the source you keep in sync with.",
            notes = listOf(
                "git push -u sets the upstream; git branch --set-upstream-to fixes it later.",
                "In forks, 'upstream' is often the original repo while origin is your fork.",
                "Git status says 'ahead of/behind' relative to your upstream.",
            ),
            commonMistakes = listOf(
                "Naming confusion: upstream can mean 'the original project' or 'your tracked remote'.",
            ),
            example = "git push -u origin main",
            relatedIds = listOf("remote", "origin", "push", "pull"),
        ),
        GitConcept(
            id = "reflog",
            name = "Reflog",
            definition = "Git's local log of every move of HEAD and other refs, including resets, rebases, checkouts and even branch deletions — your rescue map.",
            analogy = "A flight recorder: it remembers every position the bookmark has ever been at, even ones now erased.",
            notes = listOf(
                "Reflog entries expire after ~90 days by default (gc.reflogExpire).",
                "git reflog finds the commit before a bad reset; then git reset --hard <hash>.",
                "Reflog is local — clones and teammates never see it.",
            ),
            commonMistakes = listOf(
                "Forgetting the reflog exists and giving up on 'lost' commits.",
            ),
            example = "git reflog → git reset --hard HEAD@{1}",
            relatedIds = listOf("reset", "head", "undo", "gc"),
        ),
        GitConcept(
            id = "bisect",
            name = "Bisect",
            definition = "Git's binary search across history to find the exact commit that introduced a bug, by repeatedly marking commits as good or bad.",
            analogy = "The 'divide and conquer' way to find a page with a typo: check the middle, halve the search, repeat.",
            notes = listOf(
                "git bisect run automates it with a test command.",
                "Needs a known good and a known bad commit.",
                "Logarithmic: 1000 commits ≈ 10 tests.",
            ),
            commonMistakes = listOf(
                "Forgetting git bisect reset when done, staying in bisect mode.",
            ),
            example = "git bisect start; git bisect bad; git bisect good v1.0; git bisect run npm test",
            relatedIds = listOf("log", "commit", "reflog"),
        ),
        GitConcept(
            id = "working-tree",
            name = "Working tree",
            definition = "The checked-out files you edit — the union of the current snapshot and your uncommitted changes.",
            analogy = "The current desk layout, differing from the archived snapshot until you file things.",
            notes = listOf(
                "git status compares working tree ↔ index ↔ HEAD.",
                "Untracked files are part of the working tree but not of Git.",
            ),
            commonMistakes = listOf(
                "Using 'working tree' and 'repository' interchangeably.",
            ),
            example = "git diff compares working tree changes against the index.",
            relatedIds = listOf("working-directory", "index", "head"),
        ),
        GitConcept(
            id = "orid-head",
            name = "ORIG_HEAD",
            definition = "A special ref storing the previous HEAD when you run commands that move it (merge, rebase, reset) — a quick 'before' snapshot.",
            analogy = "An automatic 'last position' sticky note placed on the page before the bookmark jumps.",
            notes = listOf(
                "git reset --hard ORIG_HEAD undoes a just-finished merge.",
                "The reflog provides a richer version of the same idea.",
            ),
            commonMistakes = listOf(
                "Assuming ORIG_HEAD survives indefinitely — it's overwritten often.",
            ),
            example = "git merge --abort is a simpler alternative; otherwise git reset --hard ORIG_HEAD",
            relatedIds = listOf("head", "reflog", "merge", "reset"),
        ),
        GitConcept(
            id = "parent",
            name = "Parent commit",
            definition = "The previous commit(s) a commit descends from. Ordinary commits have one parent; merges have two or more; the root commit has none.",
            analogy = "The 'previous version' reference on a document: merge documents reference both prior versions.",
            notes = listOf(
                "HEAD~1 is the first parent; HEAD^2 is the second (merge) parent.",
                "Walking parents is how git log traverses history.",
            ),
            commonMistakes = listOf(
                "Mixing up ~ (generations back) and ^ (parent selector).",
            ),
            example = "git show HEAD~1 shows the commit before HEAD.",
            relatedIds = listOf("commit-object", "head", "merge"),
        ),
        GitConcept(
            id = "shallow-clone",
            name = "Shallow clone",
            definition = "A clone with truncated history (git clone --depth N), fetching only recent commits to save time and space.",
            analogy = "Buying only the latest chapters of the archive instead of the whole set.",
            notes = listOf(
                "Many operations (merge-base, blame across depths) can fail on shallow clones.",
                "git fetch --unshallow converts to a full clone.",
            ),
            commonMistakes = listOf(
                "Shallow-cloning for full development and hitting surprising limits.",
            ),
            example = "git clone --depth 1 https://github.com/user/repo.git",
            relatedIds = listOf("clone", "repository"),
        ),
        GitConcept(
            id = "bare-repository",
            name = "Bare repository",
            definition = "A repository without a working tree — only .git contents, created with git init --bare. This is what servers and push targets use.",
            analogy = "The archive office itself: it stores everything but nobody works at a desk there.",
            notes = listOf(
                "You never edit files in a bare repo; you push to it.",
                "git clone --bare / --mirror produce bare copies.",
                "Remote servers like GitHub host bare repositories.",
            ),
            commonMistakes = listOf(
                "Trying to work in a bare repo directly (there are no files).",
            ),
            example = "git init --bare project.git",
            relatedIds = listOf("repository", "remote", "push"),
        ),
        GitConcept(
            id = "octopus",
            name = "Octopus merge",
            definition = "A merge that combines more than two branches at once. Git supports it for simple cases but it's rarely seen in practice.",
            analogy = "One ceremony that fuses several parallel storylines into a single chapter.",
            notes = listOf(
                "Only possible when there are no conflicts.",
                "Complex to review; most teams merge branches one at a time.",
            ),
            commonMistakes = listOf(
                "Expecting octopus merges to resolve conflicts — they can't.",
            ),
            example = "git merge feature-a feature-b",
            relatedIds = listOf("merge", "branch", "commit-object"),
        ),
    )
}
