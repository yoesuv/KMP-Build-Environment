package com.yoesuv.kmpenvironment.core.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Mirrors Flutter's HomeBloc.
 *
 * Manages HomeUiState and exposes it as a StateFlow for Compose to collect.
 * Initialized with BuildKonfig values passed from the composable.
 *
 * Usage in Composable:
 *   val viewModel: HomeViewModel = viewModel { HomeViewModel(initialState) }
 *   val state by viewModel.uiState.collectAsState()
 */
class HomeViewModel(initialState: HomeUiState) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}