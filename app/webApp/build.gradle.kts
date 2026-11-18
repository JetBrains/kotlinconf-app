import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.metro)
}

// CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
fun hasWebA11yActivationApi(version: String): Boolean {
    val (major, minor, patch) = version.substringBefore('+').substringBefore('-').split('.').map { it.toInt() }
    return major > 1 || (major == 1 && (minor > 13 || (minor == 13 && patch >= 10)))
}

// CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
val webA11yEager = hasWebA11yActivationApi(libs.plugins.composeMultiplatform.get().version.requiredVersion)

kotlin {
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        binaries.executable()
        browser {
            commonWebpackConfig {
                outputFileName = "kotlinconf-app.js"
            }
        }
    }

    js {
        binaries.executable()
        browser {
            commonWebpackConfig {
                outputFileName = "kotlinconf-app.js"
            }
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":app:shared"))
            implementation(libs.compose.components.resources)
        }

        // CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
        configureEach {
            if (name == "webMain") {
                if (webA11yEager) kotlin.srcDir("src/a11yNew/kotlin") else kotlin.srcDir("src/a11yOld/kotlin")
            }
        }
    }
}

compose.resources {
    packageOfResClass = "org.jetbrains.kotlinconf.web.generated.resources"
}
