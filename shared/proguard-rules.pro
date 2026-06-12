# ── KMP Shared Module ─────────────────────────
# Consumer rules: keep the shared module's public API
# so Android apps using this module don't lose symbols.
-keep class com.yoesuv.kmpenvironment.shared.** { *; }