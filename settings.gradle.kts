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
    }
}

rootProject.name = "Android RecruitmentTest App"
include(":app")

// Dependencies flow inward: presentation/application/infrastructure -> domain; app composes concrete adapters.
include(":domain:albums:model")
include(":domain:albums:core")
include(":domain:tracking:model")
include(":domain:tracking:core")
include(":domain:common")
include(":application:albums")
include(":infrastructure:albums:album-remote-datasource")
include(":infrastructure:albums:album-local-datasource")
include(":infrastructure:albums:album-data")
include(":presentation:ui-kit")
include(":presentation:albums:presenter")
include(":presentation:albums:ui")
include(":infrastructure:http-client")
