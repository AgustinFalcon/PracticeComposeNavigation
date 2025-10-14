package com.ifts4.practicenavigationcompose.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackAction
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ===== SPLASH VIEWMODEL =====
 * 
 * Maneja la lógica del splash screen:
 * 1. Espera 5 segundos
 * 2. Navega automáticamente al Login
 * 
 * Recibe AppCallbackManager por constructor (inyectado por Koin)
 */
class SplashViewModel(
    private val callbackManager: AppCallbackManager
) : ViewModel() {

    /**
     * Inicia el temporizador cuando se crea el ViewModel.
     * Usa viewModelScope para que se cancele automáticamente si el ViewModel se destruye.
     */
    fun startSplashTimer() {
        viewModelScope.launch {
            delay(500)
            
            // Navega al login usando el callback manager
            callbackManager.notifyAction(AppCallbackAction.NAVIGATE_TO_LOGIN)
        }
    }
}