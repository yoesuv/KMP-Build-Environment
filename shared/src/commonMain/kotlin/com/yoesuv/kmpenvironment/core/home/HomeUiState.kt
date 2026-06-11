package com.yoesuv.kmpenvironment.core.home

/**
 * Mirrors Flutter's HomeState.
 *
 * Holds all data displayed on the home screen.
 * Populated once at construction from BuildKonfig values,
 * ready for future expansion (e.g., loading states from API calls).
 */
data class HomeUiState(
    val environment: String,
    val baseUrl: String,
    val packageName: String,
    val isLoggingEnabled: Boolean,
    val isCrashReportingEnabled: Boolean,
)