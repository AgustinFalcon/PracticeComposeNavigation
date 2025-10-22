package com.ifts4.practicenavigationcompose.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackAction
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiAction
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ===== LOGIN VIEWMODEL =====
 * 
 * TODO: Implementar la lógica de Login
 * 
 * PASOS A SEGUIR:
 * 1. Crear StateFlow con LoginState
 * 2. Crear función onEvent() que procese LoginEvent
 * 3. Implementar validaciones
 * 4. Usar callbackManager para navegar
 */
class LoginViewModel(
    private val callbackManager: AppCallbackManager
) : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Loading)
    val uiState: StateFlow<LoginUiState> get() = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(2000)
            
            // Cambia a Content para mostrar la pantalla de login
            _uiState.value = LoginUiState.Content(
                userName = "",
                password = "",
                fingerPrint = false,
                isUserNameError = false,
                isPasswordError = false
            )
        }
    }

    val onUiAction: (LoginUiAction) -> Unit = { action ->
        when(action) {
            is LoginUiAction.BtnLoginClick -> {
                // ✅ Lee los datos del estado actual
                val currentState = _uiState.value
                if (currentState is LoginUiState.Content) {
                    validateDataLogin(currentState.userName, currentState.password)
                }
            }

            is LoginUiAction.GoToRegister -> {
                callbackManager.notifyAction(action = AppCallbackAction.NAVIGATE_TO_REGISTER)
            }

            is LoginUiAction.OnUserNameChange -> {
                updateUserName(action.newName)
            }

            is LoginUiAction.OnPasswordChange -> {
                updatePassword(action.newPassword)
            }

            is LoginUiAction.OnCheckFingerPrint -> {
                updateFingerPrint()
            }
        }
    }

    private fun updateFingerPrint() {
        val currentState = _uiState.value
        if (currentState is LoginUiState.Content) {
            _uiState.value = currentState.copy(
                fingerPrint = !currentState.fingerPrint
            )
        }
    }

    private fun updateUserName(newValue: String) {
        val currentState = _uiState.value
        if (currentState is LoginUiState.Content) {
            _uiState.value = currentState.copy(
                userName = newValue,
                isUserNameError = false // Limpia el error cuando el usuario escribe
            )
        }
    }

    private fun updatePassword(newValue: String) {
        val currentState = _uiState.value
        if (currentState is LoginUiState.Content) {
            _uiState.value = currentState.copy(
                password = newValue,
                isPasswordError = false // Limpia el error cuando el usuario escribe
            )
        }
    }

    private fun validateDataLogin(name: String, password: String) {
        val myName = "agustin"
        val myPass = "1234"
        
        // ✅ Validar campos vacíos
        val isUserNameEmpty = name.isBlank()
        val isPasswordEmpty = password.isBlank()
        
        if (isUserNameEmpty || isPasswordEmpty) {
            // Marcar los campos vacíos con error
            val currentState = _uiState.value
            if (currentState is LoginUiState.Content) {
                _uiState.value = currentState.copy(
                    isUserNameError = isUserNameEmpty,
                    isPasswordError = isPasswordEmpty
                )
            }
            return
        }
        
        // ✅ Validar credenciales - usar OR (||) no AND (&&)
        if (name != myName || password != myPass) {
            // Credenciales incorrectas - marcar ambos campos con error
            val currentState = _uiState.value
            if (currentState is LoginUiState.Content) {
                _uiState.value = currentState.copy(
                    isUserNameError = true,
                    isPasswordError = true
                )
            }
        } else {
            // ✅ Login exitoso
            _uiState.value = LoginUiState.Success
            // Aquí podrías navegar a la siguiente pantalla
            // callbackManager.notifyAction(AppCallbackAction.NAVIGATE_TO_HOME)
        }
    }
    
}


