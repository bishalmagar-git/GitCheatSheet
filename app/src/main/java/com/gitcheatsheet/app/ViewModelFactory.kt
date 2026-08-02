package com.gitcheatsheet.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import com.gitcheatsheet.app.features.about.AboutViewModel
import com.gitcheatsheet.app.features.basics.BasicsViewModel
import com.gitcheatsheet.app.features.commands.CommandsViewModel
import com.gitcheatsheet.app.features.favorites.FavoritesViewModel
import com.gitcheatsheet.app.features.home.HomeViewModel
import com.gitcheatsheet.app.features.learn.flashcards.FlashcardsViewModel
import com.gitcheatsheet.app.features.learn.interview.InterviewViewModel
import com.gitcheatsheet.app.features.learn.quiz.QuizViewModel
import com.gitcheatsheet.app.features.learn.tips.TipsViewModel
import com.gitcheatsheet.app.features.learn.tools.CheatPosterViewModel
import com.gitcheatsheet.app.features.learn.tools.ComparisonDetailViewModel
import com.gitcheatsheet.app.features.learn.tools.ToolsViewModel
import com.gitcheatsheet.app.features.search.SearchViewModel
import com.gitcheatsheet.app.features.settings.SettingsViewModel
import com.gitcheatsheet.app.features.workflow.WorkflowDetailViewModel
import com.gitcheatsheet.app.features.workflow.WorkflowViewModel

/**
 * Git Cheat Sheet — ViewModel factory.
 *
 * Constructs every ViewModel with its repository dependencies from the
 * shared [AppContainer]. Kept in one place so adding a screen is a
 * one-line change.
 */
class ViewModelFactory(private val container: AppContainer) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val viewModel: ViewModel = when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(
                commandRepository = container.commandRepository,
                conceptRepository = container.conceptRepository,
                workflowRepository = container.workflowRepository,
                learnContentRepository = container.learnContentRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(CommandsViewModel::class.java) -> CommandsViewModel(
                commandRepository = container.commandRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(BasicsViewModel::class.java) -> BasicsViewModel(
                conceptRepository = container.conceptRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(WorkflowViewModel::class.java) -> WorkflowViewModel(
                workflowRepository = container.workflowRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(WorkflowDetailViewModel::class.java) -> WorkflowDetailViewModel(
                savedStateHandle = extras.createSavedStateHandle(),
                workflowRepository = container.workflowRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(SearchViewModel::class.java) -> SearchViewModel(
                commandRepository = container.commandRepository,
                conceptRepository = container.conceptRepository,
                workflowRepository = container.workflowRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(FavoritesViewModel::class.java) -> FavoritesViewModel(
                commandRepository = container.commandRepository,
                conceptRepository = container.conceptRepository,
                workflowRepository = container.workflowRepository,
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> SettingsViewModel(
                preferencesRepository = container.preferencesRepository,
            )
            modelClass.isAssignableFrom(AboutViewModel::class.java) -> AboutViewModel()
            modelClass.isAssignableFrom(QuizViewModel::class.java) -> QuizViewModel(
                learnContentRepository = container.learnContentRepository,
            )
            modelClass.isAssignableFrom(FlashcardsViewModel::class.java) -> FlashcardsViewModel(
                conceptRepository = container.conceptRepository,
            )
            modelClass.isAssignableFrom(InterviewViewModel::class.java) -> InterviewViewModel(
                learnContentRepository = container.learnContentRepository,
            )
            modelClass.isAssignableFrom(TipsViewModel::class.java) -> TipsViewModel(
                learnContentRepository = container.learnContentRepository,
            )
            modelClass.isAssignableFrom(ToolsViewModel::class.java) -> ToolsViewModel(
                learnContentRepository = container.learnContentRepository,
            )
            modelClass.isAssignableFrom(CheatPosterViewModel::class.java) -> CheatPosterViewModel(
                commandRepository = container.commandRepository,
            )
            modelClass.isAssignableFrom(ComparisonDetailViewModel::class.java) -> ComparisonDetailViewModel(
                savedStateHandle = extras.createSavedStateHandle(),
                learnContentRepository = container.learnContentRepository,
            )
            else -> error("Unknown ViewModel class: ${modelClass.name}")
        }
        @Suppress("UNCHECKED_CAST")
        return viewModel as T
    }
}
