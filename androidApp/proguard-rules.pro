# ── Kotlin / Kotlin Coroutines ────────────────
-keepattributes *Annotation*
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**
-keepclassmembers class ** {
    ** Companion;
}

# ── BuildKonfig (generated config) ────────────
-keep class com.yoesuv.kmpenvironment.shared.BuildKonfig { *; }

# ── KMP Shared Module ─────────────────────────
-keep class com.yoesuv.kmpenvironment.shared.** { *; }

# ── Compose ───────────────────────────────────
-dontwarn androidx.compose.**