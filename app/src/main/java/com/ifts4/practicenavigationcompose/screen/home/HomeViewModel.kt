package com.ifts4.practicenavigationcompose.screen.home

import androidx.lifecycle.ViewModel
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Loading)
    val uiState: StateFlow<LoginUiState> get() = _uiState.asStateFlow()

}