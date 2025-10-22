package com.ifts4.practicenavigationcompose.screen.registry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackAction
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiState
import com.ifts4.practicenavigationcompose.screen.registry.model.RegisterUiAction
import com.ifts4.practicenavigationcompose.screen.registry.model.RegisterUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class RegisterViewModel(
    private val callbackManager: AppCallbackManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<RegisterUiState>(RegisterUiState.Loading)
    val uiState: StateFlow<RegisterUiState> get() = _uiState.asStateFlow()


    init {
        _uiState.value = RegisterUiState.Content(
            name = "",
            email = "",
            password = "",
            confirmPassword = "",
            acceptTermsAndConditions = false,
            isNameError = false,
            isEmailError = false,
            isPasswordError = false,
            isConfirmPasswordError = false,
            passwordsAreTheSame = true,
        )
    }


    val onUiAction: (RegisterUiAction) -> Unit = { action ->
        when (action) {
            is RegisterUiAction.OnUserNameChange -> {
                updateUserName(newName = action.newName)
            }
            is RegisterUiAction.OnEmailChange -> {
                updateEmail(newEmail = action.newEmail)
            }
            is RegisterUiAction.OnPasswordChange -> {
                updatePassword(newPass = action.newPass)
            }
            is RegisterUiAction.OnConfirmPasswordChange -> {
                updateConfirmPass(newConfirmPass = action.newConfPass)
            }
            is RegisterUiAction.TermsAndConditions -> {
                updateTermsAndCond()
            }
            is RegisterUiAction.OnBtnRegister -> {
                callbackManager.notifyAction(AppCallbackAction.NAVIGATE_TO_LOGIN)
            }
            is RegisterUiAction.GoToLogin -> {
                callbackManager.notifyAction(AppCallbackAction.NAVIGATE_TO_LOGIN)
            }
        }
    }

    private fun updateUserName(newName: String) {
        val currentState = _uiState.value
        if (currentState is RegisterUiState.Content) {
            _uiState.value = currentState.copy(
                name = newName,
                isNameError = newName.isEmpty()
            )
        }
    }

    private fun updateEmail(newEmail: String) {
        val currentState = _uiState.value
        if (currentState is RegisterUiState.Content) {
            _uiState.value = currentState.copy(
                email = newEmail,
                isEmailError = newEmail.isEmpty()
            )
        }
    }

    private fun updatePassword(newPass: String) {
        val currentState = _uiState.value
        if (currentState is RegisterUiState.Content) {
            _uiState.value = currentState.copy(
                password = newPass,
                isPasswordError = newPass.isEmpty()
            )
        }
    }

    private fun updateConfirmPass(newConfirmPass: String) {
        val currentState = _uiState.value
        if (currentState is RegisterUiState.Content) {
            _uiState.value = currentState.copy(
                confirmPassword = newConfirmPass,
                isConfirmPasswordError = currentState.password != newConfirmPass,
                passwordsAreTheSame = currentState.password == newConfirmPass
            )
        }
    }

    private fun updateTermsAndCond() {
        val currentState = _uiState.value
        if (currentState is RegisterUiState.Content) {
            _uiState.value = currentState.copy(
                acceptTermsAndConditions = !currentState.acceptTermsAndConditions
            )
        }
    }

}