package com.yoesuv.kmpenvironment.core.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yoesuv.kmpenvironment.core.ui.AppColors
import com.yoesuv.kmpenvironment.getPlatform

@Composable
fun HomeScreen(state: HomeUiState) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        EnvironmentLabel(state)
        Spacer(modifier = Modifier.height(16.dp))
        BaseUrlSection(state)
        Spacer(modifier = Modifier.height(16.dp))
        PackageNameSection(state)
        Spacer(modifier = Modifier.height(16.dp))
        VersionSection()
    }
}

@Composable
private fun EnvironmentLabel(state: HomeUiState) {
    Text(
        text = state.environment,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = when (state.environment) {
            "DEVELOPMENT" -> AppColors.Green500
            "STAGING" -> AppColors.Amber500
            else -> AppColors.Blue500
        },
    )
}

@Composable
private fun BaseUrlSection(state: HomeUiState) {
    Text(
        text = "Base url :",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
    )
    Text(
        text = state.baseUrl,
        fontSize = 16.sp,
    )
}

@Composable
private fun PackageNameSection(state: HomeUiState) {
    Text(
        text = "Package/Bundle Name :",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
    )
    Text(
        text = state.packageName,
        fontSize = 18.sp,
    )
}

@Composable
private fun VersionSection() {
    Text(
        text = "Version :",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
    )
    Text(
        text = getPlatform().versionName,
        fontSize = 18.sp,
    )
}