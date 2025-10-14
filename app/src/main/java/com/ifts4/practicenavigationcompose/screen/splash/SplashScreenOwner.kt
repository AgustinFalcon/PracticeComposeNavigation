package com.ifts4.practicenavigationcompose.screen.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

/**
 * ===== SPLASH SCREEN OWNER - ORQUESTADOR =====
 * 
 * El Owner es el puente entre la navegación y la Screen.
 * 
 * RESPONSABILIDADES:
 * 1. Obtener el ViewModel de Koin (con koinViewModel())
 * 2. Iniciar el temporizador del splash
 * 3. La Screen solo muestra la UI
 * 
 * PATRÓN:
 * AppGraph → Owner → Screen
 *            (VM)     (UI pura)
 * 
 * LaunchedEffect con Unit:
 * - Se ejecuta UNA SOLA VEZ cuando el Owner se crea
 * - Inicia el temporizador de 5 segundos
 * - Después de 5 segundos, el ViewModel navega al Login
 */
@Composable
fun SplashScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = koinViewModel()  // Inyección de Koin idiomática
) {
    // LaunchedEffect con key = Unit se ejecuta solo una vez
    // cuando el composable entra en composición
    LaunchedEffect(Unit) {
        viewModel.startSplashTimer()
    }
    
    // Screen solo muestra la UI (loading y texto)
    SplashScreen(modifier = modifier)
}
