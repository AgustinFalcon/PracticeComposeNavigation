package com.ifts4.practicenavigationcompose.screen.registry.model

import androidx.compose.runtime.Stable


@Stable
sealed interface RegisterUiAction {

    data class OnUserNameChange(val newName: String): RegisterUiAction

    data class OnEmailChange(val newEmail: String): RegisterUiAction

    data class OnPasswordChange(val newPass: String): RegisterUiAction

    data class OnConfirmPasswordChange(val newConfPass: String): RegisterUiAction

    data object OnBtnRegister: RegisterUiAction

    data object TermsAndConditions: RegisterUiAction

    data object GoToLogin: RegisterUiAction

}
