package com.gitcheatsheet.app.domain.repository

import com.gitcheatsheet.app.domain.model.CommonError
import com.gitcheatsheet.app.domain.model.Comparison
import com.gitcheatsheet.app.domain.model.GitAlias
import com.gitcheatsheet.app.domain.model.GitTip
import com.gitcheatsheet.app.domain.model.InterviewQuestion
import com.gitcheatsheet.app.domain.model.QuizQuestion
import com.gitcheatsheet.app.domain.model.ShellShortcut

/**
 * Git Cheat Sheet — Learning content repository contract.
 *
 * Bundles the static content behind the Learn hub: tips, quiz, interview
 * questions, common errors, aliases, terminal shortcuts and comparisons.
 */
interface LearnContentRepository {

    /** Short wisdom snippets (Random Tip / Home). */
    val tips: List<GitTip>

    /** Quiz questions in fixed order. */
    val quizQuestions: List<QuizQuestion>

    /** Interview questions in fixed order. */
    val interviewQuestions: List<InterviewQuestion>

    /** Common error reference cards. */
    val commonErrors: List<CommonError>

    /** Ready-made aliases. */
    val aliases: List<GitAlias>

    /** Terminal shortcuts useful for Git users. */
    val shortcuts: List<ShellShortcut>

    /** Two-way comparisons (Merge vs Rebase, Reset vs Revert, …). */
    val comparisons: List<Comparison>

    /** A comparison by [id], or null when unknown. */
    fun comparisonById(id: String): Comparison?
}
