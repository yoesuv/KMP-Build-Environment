import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    base
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}
dependencies {
    implementation(projects.shared)

    implementation(libs.androidx.activity.compose)

    implementation(libs.compose.uiToolingPreview)
    debugImplementation(libs.compose.uiTooling)
}

android {
    namespace = "com.yoesuv.kmpenvironment"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.yoesuv.kmpenvironment"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    // ──────────────────────────────────────────────
    // Product flavors for side-by-side installation.
    //
    // Environment config values (BASE_URL, IS_LOGGING_ENABLED, etc.)
    // are handled by BuildKonfig in the shared module — NOT here.
    // This only handles:
    //   - applicationIdSuffix (distinct package per flavor)
    //   - versionNameSuffix (visible in apps list)
    //   - Per-flavor Android resources (app name, icon)
    // ──────────────────────────────────────────────
    flavorDimensions += "environment"

    productFlavors {
        create("development") {
            dimension = "environment"
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-DEV"
        }
        create("staging") {
            dimension = "environment"
            applicationIdSuffix = ".staging"
            versionNameSuffix = "-STAGING"
        }
        create("production") {
            dimension = "environment"
            // No suffix — this is the release identity
        }
    }

    buildTypes {
        debug {
            // Debug builds: no minification
        }
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

androidComponents {
    onVariants(selector().all()) { variant ->
        variant.outputs.forEach { output ->
            val packageName = variant.applicationId.get()
            val versionName = output.versionName.orNull ?: variant.name
            val fileName = "$packageName-v$versionName"
            base {
                archivesName.set(fileName)
            }
        }
    }
}