package com.ifts4.practicenavigationcompose.screen.registry.model

import androidx.compose.runtime.Stable


@Stable
sealed interface RegisterUiState {

    data object Loading: RegisterUiState

    data class Content(
        val name: String,
        val email: String,
        val password: String,
        val confirmPassword: String,
        val acceptTermsAndConditions: Boolean,
        val isNameError: Boolean,
        val isEmailError: Boolean,
        val isPasswordError: Boolean,
        val isConfirmPasswordError: Boolean,
        val passwordsAreTheSame: Boolean,
    ): RegisterUiState

    data object Error: RegisterUiState

    data object Success: RegisterUiState

}