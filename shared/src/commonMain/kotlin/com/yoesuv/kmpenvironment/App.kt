package com.yoesuv.kmpenvironment

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yoesuv.kmpenvironment.core.home.HomeScreen
import com.yoesuv.kmpenvironment.core.home.HomeUiState
import com.yoesuv.kmpenvironment.core.home.HomeViewModel
import com.yoesuv.kmpenvironment.environment.Environment
import com.yoesuv.kmpenvironment.shared.BuildKonfig

@Composable
@Preview
fun App() {
    val platform = getPlatform()
    val viewModel: HomeViewModel = viewModel {
        HomeViewModel(
            HomeUiState(
                environment = Environment.from(BuildKonfig.ENVIRONMENT).value.uppercase(),
                baseUrl = BuildKonfig.BASE_URL,
                packageName = platform.packageName,
                isLoggingEnabled = BuildKonfig.IS_LOGGING_ENABLED,
                isCrashReportingEnabled = BuildKonfig.IS_CRASH_REPORTING_ENABLED,
            )
        )
    }
    val state by viewModel.uiState.collectAsState()

    MaterialTheme {
        Scaffold { padding ->
            HomeScreen(state = state)
        }
    }
}