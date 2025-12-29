package com.ifts4.practicenavigationcompose.screen.login.model

import androidx.compose.runtime.Stable


@Stable
sealed interface LoginUiAction {

    data object BtnLoginClick: LoginUiAction

    data object GoToRegister: LoginUiAction

    data class OnUserNameChange(val newName: String): LoginUiAction

    data class OnPasswordChange(val newPassword: String): LoginUiAction

    data object OnCheckFingerPrint: LoginUiAction
}