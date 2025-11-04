package com.ifts4.practicenavigationcompose.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavItemModel
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiAction
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiState

/**
 * Screen principal (sin ViewModel)
 * Usa el patrón de separación UI-Dependencias
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onUiAction: (HomeUiAction) -> Unit
) {
    when (uiState) {
        is HomeUiState.Loading -> {
            // Mostrar loading
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        
        is HomeUiState.Content -> {
            // Contenido principal
            HomeScreenContent(
                modifier = modifier,
                state = uiState,
                onAction = onUiAction
            )
        }
        
        is HomeUiState.Error -> {
            // Mostrar error
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Error: ${uiState.message}",
                    color = Color.Red,
                    fontSize = 16.sp
                )
            }
        }
    }
}

/**
 * Contenido de la pantalla (UI pura sin dependencias)
 * 
 * ✅ IMPORTANTE: HomeScreen ahora es SOLO el contenido
 * El Scaffold, Header, Bottom Nav y Modal están en MainScaffoldScreen
 * 
 * Esto facilita previews y testing
 */
@Composable
private fun HomeScreenContent(
    modifier: Modifier = Modifier,
    state: HomeUiState.Content,
    onAction: (HomeUiAction) -> Unit
) {
    // ========== SOLO EL CONTENIDO ==========
    // Sin Scaffold, sin topBar, sin bottomBar, sin modal
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),  // Fondo gris claro
        contentAlignment = Alignment.Center
    ) {
        // TODO: Aquí irá el contenido principal de la pantalla HOME
        // Por ahora mostramos un texto de ejemplo
        Text(
            text = "Pantalla de DIARIO",
            fontSize = 24.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenContentPreview() {
    val sampleState = HomeUiState.Content(
        bottomNavItems = listOf(
            BottomNavItemModel(
                label = "Diario",
                icon = Icons.Default.Home,
                option = BottomMenuOption.HOME,
                contentDescription = "Ir a diario"
            ),
            BottomNavItemModel(
                label = "Ejercicios",
                icon = Icons.Default.DirectionsRun,
                option = BottomMenuOption.EXERCISES,
                contentDescription = "Ir a ejercicios"
            ),
            BottomNavItemModel(
                label = "Comida",
                icon = Icons.Default.Fastfood,
                option = BottomMenuOption.FOOD,
                contentDescription = "Ir a comida"
            ),
            BottomNavItemModel(
                label = "Más",
                icon = Icons.Default.MoreHoriz,
                option = BottomMenuOption.SETTINGS,
                contentDescription = "Más opciones"
            )
        ),
        selectedOption = BottomMenuOption.HOME,
        isModalOpen = false,
        currentDay = 31,
        currentDayOfWeek = "Viernes",
        currentMonth = "Octubre",
        currentYear = 2025,
        isToday = true,
        canNavigateNext = true
    )

    HomeScreen(
        uiState = sampleState,
        onUiAction = { action ->
            println("Preview action: $action")
        }
    )
}
