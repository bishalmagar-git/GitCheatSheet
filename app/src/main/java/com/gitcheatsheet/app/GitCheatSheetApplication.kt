package com.gitcheatsheet.app

import android.app.Application
import android.content.Context
import com.gitcheatsheet.app.data.datastore.UserPreferencesDataSource
import com.gitcheatsheet.app.data.repository.DefaultCommandRepository
import com.gitcheatsheet.app.data.repository.DefaultConceptRepository
import com.gitcheatsheet.app.data.repository.DefaultLearnContentRepository
import com.gitcheatsheet.app.data.repository.DefaultUserPreferencesRepository
import com.gitcheatsheet.app.data.repository.DefaultWorkflowRepository
import com.gitcheatsheet.app.domain.repository.CommandRepository
import com.gitcheatsheet.app.domain.repository.ConceptRepository
import com.gitcheatsheet.app.domain.repository.LearnContentRepository
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import com.gitcheatsheet.app.domain.repository.WorkflowRepository

/**
 * Git Cheat Sheet — Application class.
 *
 * Owns the [AppContainer], a plain manual dependency graph. The app is
 * deliberately framework-free: no DI library, no database, no network —
 * repositories are compiled-in catalogs plus one DataStore.
 */
class GitCheatSheetApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

/**
 * Manual dependency container. Screens receive their dependencies through
 * a shared [ViewModelFactory], keeping every ViewModel testable and the
 * graph trivially replaceable.
 */
class AppContainer(context: Context) {

    /** Single DataStore-backed preferences source. */
    private val preferencesDataSource = UserPreferencesDataSource(context.applicationContext)

    /** Repository interfaces exposed to the presentation layer. */
    val commandRepository: CommandRepository = DefaultCommandRepository()
    val conceptRepository: ConceptRepository = DefaultConceptRepository()
    val workflowRepository: WorkflowRepository = DefaultWorkflowRepository()
    val learnContentRepository: LearnContentRepository = DefaultLearnContentRepository()
    val preferencesRepository: UserPreferencesRepository = DefaultUserPreferencesRepository(preferencesDataSource)

    /** Shared ViewModel factory used by all screens. */
    val viewModelFactory: ViewModelFactory = ViewModelFactory(this)
}
