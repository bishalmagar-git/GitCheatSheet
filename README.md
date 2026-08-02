# Git Cheat Sheet

A fully offline Git learning app for Android, built with Jetpack Compose and Kotlin.

## Features

- **Commands** — a hand-curated reference of 290+ Git commands, grouped by category with syntax, examples and real output
- **Basics** — fundamental Git concepts explained simply, with analogies and common mistakes
- **Workflows** — step-by-step end-to-end Git workflows
- **Learn** — quiz, flashcards, interview Q&A, pro tips, shortcuts, common errors, aliases, comparison tables and a one-page cheat poster
- **Search** — instant full-catalog search with recent-search history
- **Favorites, recents & copy history** — all stored on-device with Preferences DataStore
- **Theming** — light/dark/system modes, font scaling, and an optional Android 12+ dynamic-color mode
- **100% offline** — no network access, no analytics, no tracking

## Tech stack

- Kotlin 2.3, Jetpack Compose (Material 3), Navigation Compose
- ViewModel + StateFlow, Preferences DataStore
- minSdk 26, targetSdk/compileSdk 36

## Build

Requires JDK 17+, the Android SDK (see `local.properties`), and Gradle 8.13.

```bash
gradle :app:assembleDebug
```

The debug APK is written to `build/outputs/apk/debug/` (per this project's `buildDir` override, the Gradle output lives on the Linux side of a WSL setup).

## License

MIT
