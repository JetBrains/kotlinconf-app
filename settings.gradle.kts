@file:Suppress("UnstableApiUsage")

rootProject.name = "KotlinConfApp"

pluginManagement {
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
        // Mirrors first to avoid HTTP 429 from repo.maven.apache.org on CI; mavenCentral() stays as fallback.
        // Dev builds (e.g. Kotlin 2.x-dev-N) are not on Central, so never ask it (a 429 on HEAD would fail resolution).
        maven("https://cache-redirector.jetbrains.com/repo.maven.apache.org/maven2") {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        maven("https://maven-central.storage-download.googleapis.com/maven2/") {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        mavenCentral {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        maven("https://packages.jetbrains.team/maven/p/firework/dev")
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
        maven("https://packages.jetbrains.team/maven/p/kt/dev")
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        // Mirrors first to avoid HTTP 429 from repo.maven.apache.org on CI; mavenCentral() stays as fallback.
        // Dev builds (e.g. Kotlin 2.x-dev-N) are not on Central, so never ask it (a 429 on HEAD would fail resolution).
        maven("https://cache-redirector.jetbrains.com/repo.maven.apache.org/maven2") {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        maven("https://maven-central.storage-download.googleapis.com/maven2/") {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        mavenCentral {
            content { excludeVersionByRegex(".*", ".*", ".*[-+]dev.*") }
        }
        maven("https://maven.pkg.jetbrains.space/public/p/ktor/eap")
        maven("https://packages.jetbrains.team/maven/p/firework/dev")
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
        maven("https://packages.jetbrains.team/maven/p/kt/dev")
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
