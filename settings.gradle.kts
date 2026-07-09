@file:Suppress("UnstableApiUsage")

rootProject.name = "KotlinConfApp"

pluginManagement {
    val kotlinRepoUrl: String? = providers.gradleProperty("kotlin_repo_url").orNull

    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")

            }
        }
        gradlePluginPortal()
        mavenCentral()

        kotlinRepoUrl?.also { maven(it) }
    }
}

dependencyResolutionManagement {
    val kotlinVersion: String? = providers.gradleProperty("kotlin_version").orNull
    val kotlinRepoUrl: String? = providers.gradleProperty("kotlin_repo_url").orNull

    versionCatalogs {
        create("libs") {
            kotlinVersion?.let {
                version("kotlin", it)
            }
        }
    }

    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()

        kotlinRepoUrl?.also { maven(it) }
    }
}

include(":core")

include(":backend")

include(":app:shared")
include(":app:ui-components")
include(":app:androidApp")
include(":app:desktopApp")
include(":app:webApp")
include(":app:adminApp")
