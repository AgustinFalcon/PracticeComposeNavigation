package com.ifts4.practicenavigationcompose.screen.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiState
import org.koin.androidx.compose.koinViewModel

/**
 * ===== LOGIN SCREEN OWNER - ORQUESTADOR =====
 * 
 * ✅ RESPONSABILIDADES DEL OWNER:
 * 1. Manejar navegación entre pantallas diferentes
 * 2. Reaccionar a estados de navegación (Success, Error crítico)
 * 3. Coordinar flujos entre múltiples screens
 * 
 * ❌ NO ES RESPONSABILIDAD DEL OWNER:
 * - Manejar estados internos de UI (loading, validaciones)
 * - Esos los maneja cada Screen individualmente
 */
@Composable
fun LoginScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        // Estados de UI → Delegar a la Screen
        is LoginUiState.Loading,
        is LoginUiState.Content,
        is LoginUiState.Error -> {
            LoginScreen(
                viewModel = viewModel,
                modifier = modifier
            )
        }
        
        // Estados de navegación → Owner decide qué mostrar
        is LoginUiState.Success -> {
            // Opción 1: Mostrar pantalla de éxito temporal
            LoginSuccessScreen(modifier = modifier)
            
            // Opción 2: Navegar inmediatamente a Home
            // LaunchedEffect(Unit) {
            //     navController.navigate("home") {
            //         popUpTo("login") { inclusive = true }
            //     }
            // }
        }
    }
}

/**
 * ✅ SCREEN SEPARADA PARA SUCCESS
 * Permite animaciones y transiciones más complejas
 */
@Composable
private fun LoginSuccessScreen(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "✅ Login Exitoso!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        // TODO: Agregar Lottie animation o AnimatedVisibility
    }
}