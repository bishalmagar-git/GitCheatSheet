package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.QuizQuestion

/**
 * Git Cheat Sheet — Quiz catalog.
 *
 * Multiple-choice questions for the quiz feature. Each question carries
 * an explanation so wrong answers teach rather than frustrate.
 */
object QuizCatalog {

    val all: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "quiz-1",
            question = "What does git status show?",
            options = listOf(
                "The state of the working directory and index",
                "All commits in the repository",
                "The remote branches",
                "Your Git configuration",
            ),
            answerIndex = 0,
            explanation = "git status compares the working directory against the index and HEAD, showing modified, staged and untracked files.",
        ),
        QuizQuestion(
            id = "quiz-2",
            question = "Which command stages changes for the next commit?",
            options = listOf("git commit", "git add", "git push", "git stage"),
            answerIndex = 1,
            explanation = "git add moves changes into the index (staging area). git commit then records them into history.",
        ),
        QuizQuestion(
            id = "quiz-3",
            question = "What is HEAD?",
            options = listOf(
                "The most recent commit ever made in the repo",
                "A pointer to the currently checked-out commit",
                "The first commit of the repository",
                "The remote branch with the newest changes",
            ),
            answerIndex = 1,
            explanation = "HEAD points at the commit you currently have checked out — usually the tip of your current branch.",
        ),
        QuizQuestion(
            id = "quiz-4",
            question = "Which command creates a new branch and switches to it?",
            options = listOf(
                "git branch new-branch",
                "git switch -c new-branch",
                "git clone -b new-branch",
                "git fork new-branch",
            ),
            answerIndex = 1,
            explanation = "git switch -c creates and checks out a branch. git branch alone only creates it.",
        ),
        QuizQuestion(
            id = "quiz-5",
            question = "What is a fast-forward merge?",
            options = listOf(
                "A merge that requires resolving conflicts",
                "Moving a branch pointer forward without a merge commit",
                "A merge that keeps both parents' content",
                "A merge performed by the server",
            ),
            answerIndex = 1,
            explanation = "When the current branch's history is contained in the incoming branch, Git just moves the pointer — no commit is needed.",
        ),
        QuizQuestion(
            id = "quiz-6",
            question = "How do you undo the last commit while keeping the changes staged?",
            options = listOf(
                "git revert HEAD",
                "git reset --soft HEAD~1",
                "git reset --hard HEAD~1",
                "git checkout HEAD",
            ),
            answerIndex = 1,
            explanation = "--soft keeps changes in the index. --hard would discard them; revert creates a new commit instead.",
        ),
        QuizQuestion(
            id = "quiz-7",
            question = "Which command downloads remote changes WITHOUT applying them?",
            options = listOf("git pull", "git fetch", "git clone", "git sync"),
            answerIndex = 1,
            explanation = "git fetch updates remote-tracking branches only. git pull = fetch + merge/rebase.",
        ),
        QuizQuestion(
            id = "quiz-8",
            question = "What does git stash do?",
            options = listOf(
                "Deletes uncommitted changes permanently",
                "Saves uncommitted changes and cleans the working tree",
                "Copies changes to another branch",
                "Compresses the repository",
            ),
            answerIndex = 1,
            explanation = "Stashing shelves your work-in-progress so you can switch context, and restores it later with git stash pop.",
        ),
        QuizQuestion(
            id = "quiz-9",
            question = "What is the index?",
            options = listOf(
                "A log of every commit",
                "The staging area between working directory and repository",
                "The remote's branch listing",
                "A file of ignore rules",
            ),
            answerIndex = 1,
            explanation = "The index holds the set of changes selected for the next commit — the staging area.",
        ),
        QuizQuestion(
            id = "quiz-10",
            question = "Which command reverts working-tree changes to a file?",
            options = listOf(
                "git restore <file>",
                "git reset --soft HEAD",
                "git checkout -b <file>",
                "git clean <file>",
            ),
            answerIndex = 0,
            explanation = "git restore <file> discards working-tree changes, restoring the version from the index.",
        ),
        QuizQuestion(
            id = "quiz-11",
            question = "What does origin/main refer to?",
            options = listOf(
                "A local branch named origin",
                "The main branch as last known on the origin remote",
                "The main branch of your fork",
                "A tag on the origin server",
            ),
            answerIndex = 1,
            explanation = "origin/main is a remote-tracking branch: your local record of the remote's main branch, updated on fetch/push.",
        ),
        QuizQuestion(
            id = "quiz-12",
            question = "Which is the SAFEST way to force-push?",
            options = listOf(
                "git push --force",
                "git push --force-with-lease",
                "git push -f",
                "git push --hard",
            ),
            answerIndex = 1,
            explanation = "--force-with-lease refuses to overwrite the remote if it has moved since your last fetch.",
        ),
        QuizQuestion(
            id = "quiz-13",
            question = "What is a detached HEAD state?",
            options = listOf(
                "HEAD points directly at a commit, not a branch",
                "HEAD points at the remote",
                "The repository has no commits",
                "A branch was deleted",
            ),
            answerIndex = 0,
            explanation = "Detached HEAD happens when you check out a commit or tag directly. Commits made here belong to no branch.",
        ),
        QuizQuestion(
            id = "quiz-14",
            question = "Which command finds the commit that introduced a bug?",
            options = listOf("git blame -L", "git bisect", "git search", "git log -p"),
            answerIndex = 1,
            explanation = "git bisect binary-searches history between a good and a bad commit, usually automated with git bisect run.",
        ),
        QuizQuestion(
            id = "quiz-15",
            question = "What do conflict markers look like?",
            options = listOf(
                ">>> and <<<",
                "<<<<<<<, =======, >>>>>>>",
                "[[[ ]]",
                "#### ####",
            ),
            answerIndex = 1,
            explanation = "Three-way markers show the two versions (and with diff3 style, the merge base) inside the conflicted file.",
        ),
        QuizQuestion(
            id = "quiz-16",
            question = "Which command copies a specific commit onto your current branch?",
            options = listOf("git merge", "git cherry-pick", "git transplant", "git apply"),
            answerIndex = 1,
            explanation = "git cherry-pick <commit> applies that commit's changes as a new commit on the current branch.",
        ),
        QuizQuestion(
            id = "quiz-17",
            question = "What does git revert do?",
            options = listOf(
                "Rewrites history to remove a commit",
                "Creates a new commit undoing another commit",
                "Deletes a branch",
                "Restores a deleted file",
            ),
            answerIndex = 1,
            explanation = "Revert records an inverse change as a new commit — history stays intact and shared branches stay safe.",
        ),
        QuizQuestion(
            id = "quiz-18",
            question = "How do you rename a branch?",
            options = listOf(
                "git rename <new>",
                "git branch -m <new>",
                "git branch --edit <new>",
                "git mv <new>",
            ),
            answerIndex = 1,
            explanation = "git branch -m renames the current branch; git branch -m <old> <new> renames any branch.",
        ),
        QuizQuestion(
            id = "quiz-19",
            question = "What is a blob in Git?",
            options = listOf(
                "A file's content stored by hash",
                "A directory listing",
                "A commit's message",
                "A remote repository",
            ),
            answerIndex = 0,
            explanation = "Blobs store file content, deduplicated and addressed by content hash. Trees map names to blobs.",
        ),
        QuizQuestion(
            id = "quiz-20",
            question = "Which command creates an annotated tag?",
            options = listOf(
                "git tag v1.0",
                "git tag -a v1.0 -m \"Release\"",
                "git tag --light v1.0",
                "git tag -s v1.0 -m",
            ),
            answerIndex = 1,
            explanation = "-a creates an annotated tag with a message. Plain git tag v1.0 creates a lightweight pointer.",
        ),
        QuizQuestion(
            id = "quiz-21",
            question = "What does git clean do?",
            options = listOf(
                "Removes untracked files",
                "Deletes local branches",
                "Clears the reflog",
                "Unstages all files",
            ),
            answerIndex = 0,
            explanation = "git clean removes untracked files (and with -d, directories). Preview first with -n.",
        ),
        QuizQuestion(
            id = "quiz-22",
            question = "Which command shows the difference between two branches?",
            options = listOf(
                "git log main",
                "git diff main feature",
                "git compare main feature",
                "git status --branches",
            ),
            answerIndex = 1,
            explanation = "git diff A B compares any two commits or branches; git diff A...B compares against the merge base.",
        ),
        QuizQuestion(
            id = "quiz-23",
            question = "What happens on git push when your local branch is behind the remote?",
            options = listOf(
                "It merges automatically",
                "It is rejected as non-fast-forward",
                "It overwrites the remote",
                "It creates a backup branch",
            ),
            answerIndex = 1,
            explanation = "Git refuses to overwrite history. Pull or rebase first, then push.",
        ),
        QuizQuestion(
            id = "quiz-24",
            question = "What is a submodule?",
            options = listOf(
                "A branch inside a branch",
                "Another repository embedded at a pinned commit",
                "A hook script",
                "A remote alias",
            ),
            answerIndex = 1,
            explanation = "Submodules pin another repo's commit inside yours, letting dependencies evolve independently.",
        ),
        QuizQuestion(
            id = "quiz-25",
            question = "Which command lists only your unpushed commits?",
            options = listOf(
                "git log origin/main..HEAD",
                "git log --unpushed",
                "git push --list",
                "git status --remote",
            ),
            answerIndex = 0,
            explanation = "The range A..B shows commits reachable from B but not A — i.e. yours alone.",
        ),
        QuizQuestion(
            id = "quiz-26",
            question = "What is the reflog?",
            options = listOf(
                "A log of remote activity",
                "A local record of every HEAD move",
                "A log of commit messages",
                "A log of file changes",
            ),
            answerIndex = 1,
            explanation = "The reflog records every ref movement locally — the basis for recovering from resets, rebases and deletions.",
        ),
        QuizQuestion(
            id = "quiz-27",
            question = "Which git command moves a file within the repository?",
            options = listOf(
                "git move",
                "git mv",
                "git rename",
                "git reloc",
            ),
            answerIndex = 1,
            explanation = "git mv stages the rename, which Git detects as a rename rather than delete+add.",
        ),
        QuizQuestion(
            id = "quiz-28",
            question = "What does -u do in git push -u origin main?",
            options = listOf(
                "Forces the push",
                "Sets the upstream tracking reference",
                "Pushes all branches",
                "Updates tags",
            ),
            answerIndex = 1,
            explanation = "-u (--set-upstream) records origin/main as the tracking branch for future pull/push without arguments.",
        ),
        QuizQuestion(
            id = "quiz-29",
            question = "Which command rewrites commit history interactively?",
            options = listOf(
                "git rebase -i HEAD~3",
                "git commit --interactive",
                "git log --edit",
                "git history --squash",
            ),
            answerIndex = 0,
            explanation = "Interactive rebase lets you reword, reorder, squash, split and drop commits.",
        ),
        QuizQuestion(
            id = "quiz-30",
            question = "What does git describe do?",
            options = listOf(
                "Shows the nearest tag to the current commit",
                "Describes the repository configuration",
                "Lists file descriptions",
                "Shows commit statistics",
            ),
            answerIndex = 0,
            explanation = "git describe names the closest tag plus distance, e.g. v1.4.0-3-g5c9e12a — a human-readable version identifier.",
        ),
    )
}
