enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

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

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "NotesList"
include(":app")
include(":domain-notes")
include(":data-notes")
include(":feature-notes")
include(":shared-note-view")
include(":shared-note-stack-view")
include(":shared-compose")
include(":shared-ui")
include(":database-notes")
include(":shared-di")
include(":datastore-settings")
include(":domain-settings")
include(":data-settings")
