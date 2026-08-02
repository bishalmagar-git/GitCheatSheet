package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.Difficulty
import com.gitcheatsheet.app.domain.model.InterviewQuestion

/**
 * Git Cheat Sheet — Interview question catalog.
 *
 * Realistic Git interview questions with model answers, grouped by
 * topic and difficulty for structured interview prep.
 */
object InterviewCatalog {

    val all: List<InterviewQuestion> = listOf(
        InterviewQuestion(
            id = "int-1",
            topic = "Basics",
            difficulty = Difficulty.BEGINNER,
            question = "What is the difference between git fetch and git pull?",
            answer = "git fetch downloads new commits and refs from the remote into remote-tracking branches without touching your working tree. git pull is fetch followed by an integration step — by default a merge, or a rebase with --rebase. Use fetch when you want to inspect changes before applying them.",
        ),
        InterviewQuestion(
            id = "int-2",
            topic = "Basics",
            difficulty = Difficulty.BEGINNER,
            question = "Explain the three areas of Git: working directory, staging area, local repository.",
            answer = "The working directory is your checked-out snapshot plus edits. The staging area (index) holds changes selected for the next commit — built with git add. The local repository contains committed history. The typical flow: edit → add → commit → push.",
        ),
        InterviewQuestion(
            id = "int-3",
            topic = "Basics",
            difficulty = Difficulty.BEGINNER,
            question = "What is a commit hash made of?",
            answer = "A commit hash is the SHA-1 (or SHA-256) of the commit object's content: the tree hash, parent hashes, author and committer with timestamps, and the message. Any change to any field changes the hash — this makes Git history tamper-evident and content-addressed.",
        ),
        InterviewQuestion(
            id = "int-4",
            topic = "Branching",
            difficulty = Difficulty.BEGINNER,
            question = "What is a branch, and why are branches cheap in Git?",
            answer = "A branch is a movable pointer to a commit. Creating one just writes a 41-byte ref file; it doesn't copy any content. This makes branching a near-free operation, which is why Git encourages many short-lived branches.",
        ),
        InterviewQuestion(
            id = "int-5",
            topic = "Merging",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What is the difference between a fast-forward merge and a three-way merge?",
            answer = "A fast-forward merge moves the branch pointer forward when the incoming history contains the current tip — no new commit is created. A three-way merge, used when histories diverged, combines the two branch tips and their common ancestor (the merge base), and creates a merge commit. git merge --no-ff forces the latter even when a fast-forward is possible.",
        ),
        InterviewQuestion(
            id = "int-6",
            topic = "Merging",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How do you resolve a merge conflict?",
            answer = "Find conflicted files with git status; they contain markers: <<<<<<< (ours), ======= separator, >>>>>>> (theirs), and with diff3 style also the base. Edit the file to a correct combined version, git add it, then git merge --continue (or git rebase --continue for rebases). git mergetool opens a visual tool, and rerere can record resolutions for reuse.",
        ),
        InterviewQuestion(
            id = "int-7",
            topic = "History",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What is the difference between git reset, git revert and git restore?",
            answer = "git reset moves the current branch pointer, optionally touching index (--mixed) and working tree (--hard) — it rewrites history and is unsafe on shared branches. git revert creates a new commit that undoes a previous one, preserving history. git restore is scoped to files: it discards working-tree or index changes without moving any refs.",
        ),
        InterviewQuestion(
            id = "int-8",
            topic = "History",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How do you recover from a bad git reset --hard?",
            answer = "Use the reflog: git reflog lists every previous HEAD position; find the commit before the reset and run git reset --hard <hash> (or branch from it). If objects were gc'd, git fsck --lost-found may still find dangling commits. That's why the reflog is the first stop for any 'deleted' commit.",
        ),
        InterviewQuestion(
            id = "int-9",
            topic = "Rebase",
            difficulty = Difficulty.INTERMEDIATE,
            question = "Why is rebasing shared history dangerous?",
            answer = "Rebase rewrites commit hashes. Anyone who already pulled the old history will have divergent branches; merging then duplicates commits, and fixing it requires force-push and coordination. Only rebase commits you haven't shared, and use --force-with-lease when you must rewrite a pushed branch.",
        ),
        InterviewQuestion(
            id = "int-10",
            topic = "Rebase",
            difficulty = Difficulty.ADVANCED,
            question = "What does git rebase --onto do?",
            answer = "It transplants commits onto a different base. git rebase --onto <newbase> <oldbase> <branch> takes commits between <oldbase> and <branch> and replays them onto <newbase> — used, for example, to move a branch that was based on another feature branch onto main.",
        ),
        InterviewQuestion(
            id = "int-11",
            topic = "Remotes",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What are remote-tracking branches and why do they matter?",
            answer = "Remote-tracking branches (origin/main) are local read-only mirrors of remote refs, updated by fetch and push. They matter because your local main and origin/main can diverge; comparing them (git log origin/main..HEAD, git status ahead/behind) drives daily sync decisions.",
        ),
        InterviewQuestion(
            id = "int-12",
            topic = "Remotes",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How does a fork differ from a branch?",
            answer = "A fork is a full server-side copy of the entire repository with its own remotes and history — owned by another account. A branch is a lightweight pointer within one repository. Fork + pull request is how you contribute without write access; branches + PRs are how you contribute within a team repo.",
        ),
        InterviewQuestion(
            id = "int-13",
            topic = "Internals",
            difficulty = Difficulty.ADVANCED,
            question = "Describe Git's object model: blob, tree, commit, tag.",
            answer = "Blobs store file content addressed by hash. Trees map names/modes to blobs and subtrees — directory snapshots. Commits reference a root tree, parent(s), author/committer and message. Annotated tag objects reference a commit plus tagger info. All are immutable, content-addressed, and shared across history via deduplication.",
        ),
        InterviewQuestion(
            id = "int-14",
            topic = "Internals",
            difficulty = Difficulty.ADVANCED,
            question = "What is HEAD, and what happens in a detached HEAD state?",
            answer = "HEAD is a symbolic reference to the currently checked-out branch; in detached state it points directly at a commit. Detachment occurs when checking out a raw commit or tag. Work committed there belongs to no branch and can only be recovered via the reflog — hence Git's warning.",
        ),
        InterviewQuestion(
            id = "int-15",
            topic = "Undo",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How would you change the author of the last commit?",
            answer = "git commit --amend --author=\"New Name <email>\" --no-edit replaces the last commit (works because author is part of the commit object). For many commits, interactive rebase with 'reword' or git filter-branch / git filter-repo rewrite history — remembering the pushed-history caveat.",
        ),
        InterviewQuestion(
            id = "int-16",
            topic = "Undo",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How do you discard only the staged changes of one file?",
            answer = "git restore --staged <file> (or git reset HEAD <file>) unstages it, keeping working-tree edits. To also revert the working tree, git restore <file> after unstaging — or git restore --staged --worktree <file> for both.",
        ),
        InterviewQuestion(
            id = "int-17",
            topic = "Stash",
            difficulty = Difficulty.INTERMEDIATE,
            question = "When would you use git stash, and what are its caveats?",
            answer = "Stash shelves uncommitted work to switch branches or pull cleanly: git stash, then git stash pop to restore. Caveats: conflicts can occur on pop, stashes aren't pushed to remotes, and untracked files need -u. For long-lived side work, a branch (git stash branch) is usually better.",
        ),
        InterviewQuestion(
            id = "int-18",
            topic = "Bisect",
            difficulty = Difficulty.INTERMEDIATE,
            question = "Explain how git bisect finds a regression.",
            answer = "You give it a known-good and a known-bad commit; it binary-searches: checking out the midpoint, asking you (or a script via git bisect run) whether the bug exists there, and halving the range each time. N commits need only log2(N) checks, and it reports the first bad commit at the end.",
        ),
        InterviewQuestion(
            id = "int-19",
            topic = "Workflow",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What is the difference between Git Flow and trunk-based development?",
            answer = "Git Flow uses long-lived develop/main branches plus feature, release and hotfix branches, with strict merge rules — structured releases, heavier overhead. Trunk-based development commits small changes directly (or to short-lived branches) on main, with feature flags and CI — faster feedback, simpler history. Modern teams often prefer trunk-based or GitHub Flow (single main + PRs).",
        ),
        InterviewQuestion(
            id = "int-20",
            topic = "Workflow",
            difficulty = Difficulty.INTERMEDIATE,
            question = "How do you keep a feature branch up to date with main?",
            answer = "Two idioms: git merge main into the feature branch (preserves topology, creates merge commits), or git rebase main (linear history, rewrites the branch's hashes). With rebase, update after fetch: git fetch origin && git rebase origin/main, then push --force-with-lease if already published.",
        ),
        InterviewQuestion(
            id = "int-21",
            topic = "Tags",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What is the difference between lightweight and annotated tags?",
            answer = "A lightweight tag is just a ref to a commit. An annotated tag (-a) is a full tag object with a message, tagger name and date, and can be GPG-signed. Annotated tags are the right choice for releases: they carry metadata and are verifiable.",
        ),
        InterviewQuestion(
            id = "int-22",
            topic = "Conflicts",
            difficulty = Difficulty.ADVANCED,
            question = "What is rerere, and when does it help?",
            answer = "rerere ('reuse recorded resolution') remembers how you resolved conflicts per conflict text and replays those resolutions in future merges and rebases. It shines when a long-lived branch keeps hitting the same conflict against main — enable it once globally, and resolutions become automatic.",
        ),
        InterviewQuestion(
            id = "int-23",
            topic = "Performance",
            difficulty = Difficulty.ADVANCED,
            question = "How would you diagnose a slow git operation?",
            answer = "Check repository size (git count-objects -vH, du -sh .git), run git gc, look for huge blobs (git rev-list --objects --all | sort by size, or git verify-pack), check shallow/partial clone status, avoid filters, and profile with GIT_TRACE2 or git -c trace2.perfTarget=...; network slowness is often a missing credential helper or a bloated object pack.",
        ),
        InterviewQuestion(
            id = "int-24",
            topic = "Hooks",
            difficulty = Difficulty.INTERMEDIATE,
            question = "What are Git hooks, and give examples you'd use in a team.",
            answer = "Hooks are local scripts Git runs at lifecycle points; non-zero exit blocks the operation. Useful team examples: pre-commit (lint/format/secret scan), commit-msg (conventional commits), pre-push (tests), pre-receive (server-side policy). They aren't versioned, so teams share them via tools like Husky or a setup script.",
        ),
        InterviewQuestion(
            id = "int-25",
            topic = "GitHub",
            difficulty = Difficulty.BEGINNER,
            question = "What is a pull request, and what happens under the hood when it's merged?",
            answer = "A pull request proposes merging one branch into another with review and CI. Merging performs a real Git merge (merge commit, squash, or rebase depending on the setting) on the server, then the branch can be deleted. It's the same Git merge you'd run locally, wrapped in collaboration tooling.",
        ),
    )
}
