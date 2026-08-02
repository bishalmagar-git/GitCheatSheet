/**
 * Git Cheat Sheet — Application module.
 *
 * A single, fully offline Compose module. The app ships all of its content as
 * compiled Kotlin objects, so there is no assets pipeline, no serialization
 * and no startup I/O: it launches instantly.
 */
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.gitcheatsheet.app"
    compileSdk = libs.versions.compileSdk.get().toInt()

    // Build outputs live on the Linux filesystem — /mnt/c (drvfs) rejects
    // atomic file operations like aapt2's temp-file renames.
    buildDir = file("/home/kafka/.gradle-builds/GitCheatSheet/app")

    defaultConfig {
        applicationId = "com.gitcheatsheet.app"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0.0"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        debug {
            // Debug builds stay debuggable and skip R8 for fast iteration.
            isMinifyEnabled = false
        }
        release {
            // R8 full mode shrinks the (intentionally small) binary further.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // AndroidX core & splash screen (Android 12+ system splash API, backported).
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.activity.compose)

    // Compose BOM pins all Compose artifact versions to one tested set.
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    // Extended icons used for rich, expressive navigation & feature icons.
    implementation(libs.androidx.compose.material.icons.extended)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Lifecycle: ViewModel, StateFlow collection, viewModel() in Compose.
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Navigation Compose.
    implementation(libs.androidx.navigation.compose)

    // Preferences DataStore: favorites, settings, history — all offline.
    implementation(libs.androidx.datastore.preferences)
}
