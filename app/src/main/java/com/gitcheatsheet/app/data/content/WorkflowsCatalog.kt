package com.gitcheatsheet.app.data.content

import com.gitcheatsheet.app.domain.model.GitFlowZone
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.domain.model.WorkflowStep

/**
 * Git Cheat Sheet — Workflow catalog.
 *
 * The four data-flow zones and eight end-to-end workflow recipes shown
 * as timelines on the Workflow screen.
 */
object WorkflowsCatalog {

    /** The four zones of Git's data flow, in order. */
    val zones: List<GitFlowZone> = listOf(
        GitFlowZone(
            id = "zone-working",
            name = "Working Directory",
            description = "The files you edit in your editor. Git watches them but doesn't touch them until you ask.",
            commands = listOf(
                "git status",
                "git diff",
                "git add <file>",
            ),
            details = "Every change you make lives here first. Git compares these files against the index to show what's new, modified or deleted. Untracked files are the ones Git has never seen.",
        ),
        GitFlowZone(
            id = "zone-staging",
            name = "Staging Area",
            description = "The Index: your curated set of changes selected for the next commit.",
            commands = listOf(
                "git add .",
                "git add -p",
                "git restore --staged",
                "git diff --staged",
            ),
            details = "Staging lets you build a precise commit: stage only related changes, review them with git diff --staged, and commit. Use git add -p to stage individual hunks of a file.",
        ),
        GitFlowZone(
            id = "zone-local",
            name = "Local Repository",
            description = "Your history: all commits and branches stored in .git on your machine.",
            commands = listOf(
                "git commit -m \"...\"",
                "git log --oneline",
                "git branch",
            ),
            details = "A commit permanently records the staged snapshot with a message, author and timestamp. Your local repository is fully functional offline — branches, tags and history all work with no network.",
        ),
        GitFlowZone(
            id = "zone-remote",
            name = "Remote Repository",
            description = "A shared copy on a server (GitHub, GitLab…) that your team pushes to and pulls from.",
            commands = listOf(
                "git push",
                "git pull",
                "git fetch",
            ),
            details = "Remotes are how teams synchronize. Fetch brings changes in without applying them; pull fetches and integrates; push uploads your commits. Remote-tracking branches (origin/main) mirror the remote's state locally.",
        ),
    )

    /** End-to-end workflow recipes, shown as timelines. */
    val workflows: List<GitWorkflow> = listOf(
        GitWorkflow(
            id = "workflow-create",
            title = "Create Repository",
            description = "Turn a new or existing folder into a Git repository.",
            steps = listOf(
                WorkflowStep(
                    title = "Initialize",
                    explanation = "Create the repository and its .git directory.",
                    command = "git init",
                ),
                WorkflowStep(
                    title = "Set identity",
                    explanation = "Ensure your name and email are configured — they go on every commit.",
                    command = "git config user.name \"Ada\" && git config user.email \"ada@example.com\"",
                ),
                WorkflowStep(
                    title = "Prepare ignore rules",
                    explanation = "Add a .gitignore so build output and secrets never enter history.",
                    command = "echo \"node_modules/\" > .gitignore",
                ),
                WorkflowStep(
                    title = "First commit",
                    explanation = "Stage everything and create the initial commit.",
                    command = "git add . && git commit -m \"Initial commit\"",
                ),
                WorkflowStep(
                    title = "Add a remote (optional)",
                    explanation = "Link a hosted repository if you plan to share or back up.",
                    command = "git remote add origin https://github.com/user/repo.git",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-clone",
            title = "Clone Project",
            description = "Get a local copy of an existing repository, ready to work on.",
            steps = listOf(
                WorkflowStep(
                    title = "Clone",
                    explanation = "Download the repository with full history; origin points at the source.",
                    command = "git clone https://github.com/user/repo.git",
                ),
                WorkflowStep(
                    title = "Enter the project",
                    explanation = "Move into the new directory.",
                    command = "cd repo",
                ),
                WorkflowStep(
                    title = "Verify",
                    explanation = "Confirm the remote and the current branch.",
                    command = "git remote -v && git status",
                ),
                WorkflowStep(
                    title = "Create your branch",
                    explanation = "Never commit directly on main — branch for your work.",
                    command = "git switch -c feature/my-work",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-feature",
            title = "Feature Branch Workflow",
            description = "The classic recipe for building a feature without disturbing main.",
            steps = listOf(
                WorkflowStep(
                    title = "Start from up-to-date main",
                    explanation = "Fetch the latest and switch to main.",
                    command = "git fetch origin && git switch main && git pull --ff-only",
                ),
                WorkflowStep(
                    title = "Create the feature branch",
                    explanation = "New branch with a descriptive name.",
                    command = "git switch -c feature/payments",
                ),
                WorkflowStep(
                    title = "Work in small commits",
                    explanation = "Stage logically related changes and commit with clear messages.",
                    command = "git add src/ && git commit -m \"Add payment flow\"",
                ),
                WorkflowStep(
                    title = "Stay in sync",
                    explanation = "Rebase onto main regularly to keep conflicts small.",
                    command = "git fetch origin && git rebase origin/main",
                ),
                WorkflowStep(
                    title = "Publish",
                    explanation = "Push and set the upstream for the first time.",
                    command = "git push -u origin feature/payments",
                ),
                WorkflowStep(
                    title = "Merge",
                    explanation = "After review, merge back into main (on GitHub via PR, or locally).",
                    command = "git switch main && git merge --no-ff feature/payments",
                ),
                WorkflowStep(
                    title = "Clean up",
                    explanation = "Delete the finished branch.",
                    command = "git branch -d feature/payments",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-oss",
            title = "Open Source Contribution",
            description = "Contribute to a project you don't own, via a fork and a pull request.",
            steps = listOf(
                WorkflowStep(
                    title = "Fork",
                    explanation = "Fork the project on GitHub to create your own server-side copy.",
                ),
                WorkflowStep(
                    title = "Clone your fork",
                    explanation = "Clone your fork locally.",
                    command = "git clone https://github.com/you/repo.git && cd repo",
                ),
                WorkflowStep(
                    title = "Add upstream",
                    explanation = "Link the original repository to stay in sync.",
                    command = "git remote add upstream https://github.com/original/repo.git",
                ),
                WorkflowStep(
                    title = "Sync main",
                    explanation = "Pull the latest original main into your fork's main.",
                    command = "git fetch upstream && git switch main && git merge upstream/main",
                ),
                WorkflowStep(
                    title = "Branch and implement",
                    explanation = "Create a branch, implement, commit.",
                    command = "git switch -c fix/issue-42 && git commit -m \"Fix issue 42\"",
                ),
                WorkflowStep(
                    title = "Push to fork",
                    explanation = "Publish the branch on your fork.",
                    command = "git push -u origin fix/issue-42",
                ),
                WorkflowStep(
                    title = "Open a pull request",
                    explanation = "On GitHub, open a PR from your fork's branch to the original main.",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-conflict",
            title = "Fix a Merge Conflict",
            description = "Resolve conflicting changes calmly and correctly.",
            steps = listOf(
                WorkflowStep(
                    title = "Start the merge",
                    explanation = "Merging produces conflict markers when both sides changed the same lines.",
                    command = "git merge feature/login",
                ),
                WorkflowStep(
                    title = "List conflicted files",
                    explanation = "Conflicted files are marked in git status.",
                    command = "git status",
                ),
                WorkflowStep(
                    title = "Open each conflict",
                    explanation = "Edit the <<<<<<< / ======= / >>>>>>> markers and choose or blend both versions.",
                    command = "git mergetool",
                ),
                WorkflowStep(
                    title = "Stage the resolution",
                    explanation = "Tell Git the file is resolved.",
                    command = "git add src/index.ts",
                ),
                WorkflowStep(
                    title = "Finish",
                    explanation = "Complete the merge commit.",
                    command = "git merge --continue",
                ),
                WorkflowStep(
                    title = "Abort if needed",
                    explanation = "You can always bail out and return to the pre-merge state.",
                    command = "git merge --abort",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-pr",
            title = "GitHub Pull Request Workflow",
            description = "Ship reviewed, tested code through pull requests.",
            steps = listOf(
                WorkflowStep(
                    title = "Branch off main",
                    explanation = "Fresh branch from up-to-date main.",
                    command = "git fetch origin && git switch -c feature/xyz origin/main",
                ),
                WorkflowStep(
                    title = "Develop and commit",
                    explanation = "Keep commits small and messages descriptive.",
                    command = "git commit -m \"Implement xyz\"",
                ),
                WorkflowStep(
                    title = "Push and open the PR",
                    explanation = "Push, then open a pull request on GitHub.",
                    command = "git push -u origin feature/xyz",
                ),
                WorkflowStep(
                    title = "Respond to reviews",
                    explanation = "Push follow-up commits; reply to comments.",
                    command = "git commit -m \"Address review feedback\" && git push",
                ),
                WorkflowStep(
                    title = "Update with main",
                    explanation = "Keep the PR branch current to avoid conflicts.",
                    command = "git fetch origin && git rebase origin/main && git push --force-with-lease",
                ),
                WorkflowStep(
                    title = "Merge the PR",
                    explanation = "Squash-merge or merge once CI is green and reviews pass.",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-release",
            title = "Release Workflow",
            description = "Tag and ship a stable release from a release branch.",
            steps = listOf(
                WorkflowStep(
                    title = "Create the release branch",
                    explanation = "A frozen line where only fixes land.",
                    command = "git switch -c release/1.4 origin/main",
                ),
                WorkflowStep(
                    title = "Stabilize",
                    explanation = "Apply bugfixes as commits on the release branch.",
                    command = "git commit -m \"Fix release blocker\"",
                ),
                WorkflowStep(
                    title = "Bump the version",
                    explanation = "Update the version number and commit it.",
                    command = "git commit -m \"Bump version to 1.4.0\"",
                ),
                WorkflowStep(
                    title = "Tag the release",
                    explanation = "Annotated tag with release notes.",
                    command = "git tag -a v1.4.0 -m \"Release 1.4.0\"",
                ),
                WorkflowStep(
                    title = "Push branch and tag",
                    explanation = "Publish both to the remote.",
                    command = "git push origin release/1.4 --tags",
                ),
                WorkflowStep(
                    title = "Merge back",
                    explanation = "Fold fixes back into main so they aren't lost.",
                    command = "git switch main && git merge release/1.4",
                ),
            ),
        ),
        GitWorkflow(
            id = "workflow-hotfix",
            title = "Hotfix Workflow",
            description = "Fix a production bug fast, from a branch off the release tag.",
            steps = listOf(
                WorkflowStep(
                    title = "Branch from the tag",
                    explanation = "Hotfixes start from the release, not from main.",
                    command = "git switch -c hotfix/1.4.1 v1.4.0",
                ),
                WorkflowStep(
                    title = "Fix and test",
                    explanation = "Apply the smallest possible fix; verify thoroughly.",
                    command = "git commit -m \"Fix production crash\"",
                ),
                WorkflowStep(
                    title = "Release the hotfix",
                    explanation = "Tag the new patch version.",
                    command = "git tag -a v1.4.1 -m \"Hotfix 1.4.1\"",
                ),
                WorkflowStep(
                    title = "Push",
                    explanation = "Ship it.",
                    command = "git push origin hotfix/1.4.1 --tags",
                ),
                WorkflowStep(
                    title = "Merge into main",
                    explanation = "Make sure the fix reaches the next release.",
                    command = "git switch main && git merge hotfix/1.4.1",
                ),
            ),
        ),
    )
}
