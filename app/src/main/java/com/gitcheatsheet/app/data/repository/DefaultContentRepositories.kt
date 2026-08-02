package com.gitcheatsheet.app.data.repository

import com.gitcheatsheet.app.data.content.ConceptsCatalog
import com.gitcheatsheet.app.data.content.InterviewCatalog
import com.gitcheatsheet.app.data.content.QuizCatalog
import com.gitcheatsheet.app.data.content.TipsCatalog
import com.gitcheatsheet.app.data.content.ToolsCatalog
import com.gitcheatsheet.app.data.content.WorkflowsCatalog
import com.gitcheatsheet.app.data.content.commands.CommandCatalog
import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.domain.repository.CommandRepository
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import com.gitcheatsheet.app.domain.repository.WorkflowRepository

/**
 * Git Cheat Sheet — Content repository implementations.
 *
 * The catalogs are compiled Kotlin objects, so every repository is
 * instant, allocation-free after first access and fully offline.
 */

/** Command catalog implementation. */
class DefaultCommandRepository : CommandRepository {

    override val all: List<GitCommand> = CommandCatalog.all

    override val grouped: List<Pair<CommandCategory, List<GitCommand>>> = CommandCatalog.grouped

    override fun byId(id: String): GitCommand? = CommandCatalog.byId(id)

    override val size: Int get() = CommandCatalog.size
}

/** Concept catalog implementation. */
class DefaultConceptRepository : ConceptRepository {

    override val all: List<GitConcept> = ConceptsCatalog.all

    private val byId = ConceptsCatalog.all.associateBy { it.id }

    override fun byId(id: String): GitConcept? = byId[id]
}

/** Workflow catalog implementation. */
class DefaultWorkflowRepository : WorkflowRepository {

    override val zones: List<com.gitcheatsheet.app.domain.model.GitFlowZone> = WorkflowsCatalog.zones

    override val workflows: List<GitWorkflow> = WorkflowsCatalog.workflows

    private val byId = WorkflowsCatalog.workflows.associateBy { it.id }

    override fun byId(id: String): GitWorkflow? = byId[id]
}

/** Learn content catalog implementation. */
class DefaultLearnContentRepository : LearnContentRepository {

    override val tips: List<com.gitcheatsheet.app.domain.model.GitTip> = TipsCatalog.all

    override val quizQuestions: List<com.gitcheatsheet.app.domain.model.QuizQuestion> = QuizCatalog.all

    override val interviewQuestions: List<com.gitcheatsheet.app.domain.model.InterviewQuestion> = InterviewCatalog.all

    override val commonErrors: List<com.gitcheatsheet.app.domain.model.CommonError> = ToolsCatalog.commonErrors

    override val aliases: List<com.gitcheatsheet.app.domain.model.GitAlias> = ToolsCatalog.aliases

    override val shortcuts: List<com.gitcheatsheet.app.domain.model.ShellShortcut> = ToolsCatalog.shortcuts

    override val comparisons: List<com.gitcheatsheet.app.domain.model.Comparison> = ToolsCatalog.comparisons

    private val comparisonById = ToolsCatalog.comparisons.associateBy { it.id }

    override fun comparisonById(id: String): com.gitcheatsheet.app.domain.model.Comparison? = comparisonById[id]
}
