package com.gitcheatsheet.app.domain.model

import androidx.compose.runtime.Immutable

/**
 * Git Cheat Sheet — Workflow.
 *
 * A step-by-step, timeline-style recipe for a real-world Git task
 * (create a repo, fix a merge conflict, release a version…). Each step
 * carries an optional command to run and a short explanation.
 */
@Immutable
data class GitWorkflow(
    val id: String,
    val title: String,
    val description: String,
    val steps: List<WorkflowStep>,
)

/** A single step inside a [GitWorkflow]. */
@Immutable
data class WorkflowStep(
    val title: String,
    val explanation: String,
    val command: String? = null,
)

/**
 * The four zones of the Git data flow, visualized on the Workflow screen:
 * Working Directory → Staging Area → Local Repository → Remote Repository.
 */
@Immutable
data class GitFlowZone(
    val id: String,
    val name: String,
    val description: String,
    val commands: List<String>,
    val details: String,
)
