package com.ifts4.practicenavigationcompose.screen.login.model



sealed interface LoginUiAction {
    data class BtnLoginClick(val name: String, val password: String): LoginUiAction

    data object GoToRegister: LoginUiAction

    data class OnUserNameChange(val newValue: String): LoginUiAction

    data class OnPasswordChange(val newValue: String): LoginUiAction

    data object OnCheckFingerPrint: LoginUiAction
}