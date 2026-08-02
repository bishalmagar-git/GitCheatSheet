/**
 * Git Cheat Sheet — Project settings.
 *
 * Declares the Gradle plugin repositories, the dependency resolution repositories
 * and the project modules. Only the single "app" module exists; the whole
 * application is a small, fully offline Compose app.
 */
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "GitCheatSheet"
include(":app")
