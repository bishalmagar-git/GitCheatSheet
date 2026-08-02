package com.gitcheatsheet.app.domain.repository

import com.gitcheatsheet.app.domain.model.GitFlowZone
import com.gitcheatsheet.app.domain.model.GitWorkflow

/**
 * Git Cheat Sheet — Workflow repository contract.
 *
 * Provides the four flow zones and the step-by-step workflow recipes shown
 * on the Workflow screen.
 */
interface WorkflowRepository {

    /** The four data-flow zones in display order. */
    val zones: List<GitFlowZone>

    /** All workflow recipes in display order. */
    val workflows: List<GitWorkflow>

    /** A single workflow by [id], or null when unknown. */
    fun byId(id: String): GitWorkflow?
}
