import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.BOOLEAN
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.buildKonfig)
}

// ──────────────────────────────────────────────────────
// Auto-sync BuildKonfig flavor with Android product flavor.
//
// When building from Android Studio or CLI (e.g. assembleStagingDebug),
// this detects the flavor from the task name and sets buildkonfig.flavor
// so the shared module's BuildKonfig generates the correct values.
//
// Priority:
//   1. CLI override:      -Pbuildkonfig.flavor=staging
//   2. Auto-detected:     from task name (assembleProductionRelease → "production")
//   3. gradle.properties: buildkonfig.flavor=development (fallback)
// ──────────────────────────────────────────────────────
val detectedFlavor: String? = project.gradle.startParameter.taskNames
    .flatMap { taskName ->
        // Handle both ":androidApp:assembleStagingDebug" and "assembleStagingDebug"
        val lower = taskName.lowercase()
        listOfNotNull(
            if (lower.contains("production")) "production" else null,
            if (lower.contains("staging")) "staging" else null,
            if (lower.contains("development") || lower.contains("devdebug") || lower == "debug" && !lower.contains("staging") && !lower.contains("production")) "development" else null,
        )
    }
    .firstOrNull()

if (detectedFlavor != null) {
    project.extensions.extraProperties["buildkonfig.flavor"] = detectedFlavor
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    androidLibrary {
       namespace = "com.yoesuv.kmpenvironment.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}

// ──────────────────────────────────────────────────────
// BuildKonfig: generates BuildKonfig object in commonMain
// One source of truth for environment config across ALL platforms.
//
// Usage in shared code:
//   import com.yoesuv.kmpenvironment.shared.BuildKonfig
//   BuildKonfig.ENVIRONMENT      // "development" | "staging" | "production"
//   BuildKonfig.BASE_URL         // the base URL for the current flavor
//   BuildKonfig.IS_LOGGING_ENABLED
//
// Flavor switching (automatic from Android Studio variant selection):
//   Dev:     ./gradlew assembleDevelopmentDebug
//   Staging: ./gradlew assembleStagingDebug
//   Prod:    ./gradlew assembleProductionRelease
//
// The flavor is auto-detected from the task name above.
// Manual override: -Pbuildkonfig.flavor=staging
// Fallback: gradle.properties → buildkonfig.flavor=development
// ──────────────────────────────────────────────────────
buildkonfig {
    packageName = "com.yoesuv.kmpenvironment.shared"
    // Make BuildKonfig public so androidApp and iosApp can also read env config
    exposeObjectWithName = "BuildKonfig"

    // Default config — used as fallback, overridden by flavor-specific configs
    defaultConfigs {
        buildConfigField(STRING, "ENVIRONMENT", "development")
        buildConfigField(STRING, "BASE_URL", "https://development.kmpenvironment.com")
        buildConfigField(BOOLEAN, "IS_LOGGING_ENABLED", "true")
        buildConfigField(BOOLEAN, "IS_CRASH_REPORTING_ENABLED", "false")
    }

    // Development flavor
    defaultConfigs("development") {
        buildConfigField(STRING, "ENVIRONMENT", "development")
        buildConfigField(STRING, "BASE_URL", "https://development.kmpenvironment.com")
        buildConfigField(BOOLEAN, "IS_LOGGING_ENABLED", "true")
        buildConfigField(BOOLEAN, "IS_CRASH_REPORTING_ENABLED", "false")
    }

    // Staging flavor
    defaultConfigs("staging") {
        buildConfigField(STRING, "ENVIRONMENT", "staging")
        buildConfigField(STRING, "BASE_URL", "https://staging.kmpenvironment.com")
        buildConfigField(BOOLEAN, "IS_LOGGING_ENABLED", "true")
        buildConfigField(BOOLEAN, "IS_CRASH_REPORTING_ENABLED", "false")
    }

    // Production flavor
    defaultConfigs("production") {
        buildConfigField(STRING, "ENVIRONMENT", "production")
        buildConfigField(STRING, "BASE_URL", "https://production.kmpenvironment.com")
        buildConfigField(BOOLEAN, "IS_LOGGING_ENABLED", "false")
        buildConfigField(BOOLEAN, "IS_CRASH_REPORTING_ENABLED", "true")
    }
}