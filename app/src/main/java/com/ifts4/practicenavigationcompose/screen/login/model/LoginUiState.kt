package com.ifts4.practicenavigationcompose.screen.login.model

import androidx.compose.runtime.Stable


@Stable
sealed interface LoginUiState {

    data object Loading: LoginUiState

    data class Content(
        val userName: String,
        val password: String,
        val fingerPrint: Boolean = false,
        val isUserNameError: Boolean = false,
        val isPasswordError: Boolean = false,
    ): LoginUiState

    data object Error: LoginUiState

    data object Success: LoginUiState

}