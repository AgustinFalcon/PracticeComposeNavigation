package com.ifts4.practicenavigationcompose.screen.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

/**
 * Owner de la pantalla Home
 * 
 * Siguiendo el patrón Owner del proyecto:
 * - Maneja el ViewModel con Hilt/Koin
 * - Conecta el ViewModel con la UI
 * - Es el punto de entrada de la pantalla
 */
@Composable
fun HomeScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {
    // Observar el estado del ViewModel
    val uiState by viewModel.uiState.collectAsState()

    // Renderizar la pantalla pasándole el estado y las acciones
    HomeScreen(
        modifier = modifier,
        uiState = uiState,
        onUiAction = viewModel::onUiAction
    )
}
