package com.ifts4.practicenavigationcompose.screen.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ifts4.practicenavigationcompose.component.AddTaskModalComponent
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavigationComponent
import com.ifts4.practicenavigationcompose.component.HeaderDateComponent
import com.ifts4.practicenavigationcompose.navigation.route.EXERCISES_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.FOOD_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.HOME_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.MainTabNavigation
import com.ifts4.practicenavigationcompose.navigation.route.SETTINGS_GRAPH
import org.koin.androidx.compose.koinViewModel

/**
 * ===== MAIN SCAFFOLD SCREEN - VERSIÓN LIMPIA =====
 * 
 * RESPONSABILIDAD ÚNICA:
 * - Mostrar el Scaffold con header, bottom nav y modal
 * - Delegar la navegación de tabs a MainTabNavigation
 * 
 * ARQUITECTURA:
 * MainScaffoldScreen (Scaffold + UI)
 *     ↓ delega navegación a
 * MainTabNavigation (NavHost)
 *     ↓ delega definición de rutas a
 * MainTabGraph (navigation graphs)
 *     ↓ usa
 * Screens individuales (Owners)
 * 
 * SEPARACIÓN DE RESPONSABILIDADES:
 * ✅ MainScaffoldScreen: UI y estructura
 * ✅ MainTabNavigation: Contenedor de navegación
 * ✅ MainTabGraph: Definición de rutas
 * ✅ Screens: Contenido específico
 * 
 * PATRÓN CONSISTENTE CON:
 * - MainActivity (UI) → AppNavigation (NavHost) → AppGraph (rutas)
 */
@Composable
fun MainScaffoldScreen(
    modifier: Modifier = Modifier,
    viewModel: MainScaffoldViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // NavController para las tabs (navegación interna)
    val tabNavController = rememberNavController()
    
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        topBar = {
            HeaderDateComponent(
                disabledLastOne = !uiState.canNavigateNext
            )
        },
        bottomBar = {
            BottomNavigationComponent(
                items = uiState.bottomNavItems,
                selectedOption = uiState.selectedOption,
                isMenuOpen = uiState.isModalOpen,
                onItemClick = { option ->
                    // Actualizar estado en ViewModel
                    viewModel.onTabSelected(option)
                    
                    // Navegar al grafo correspondiente
                    navigateToTab(tabNavController, option)
                },
                onCentralButtonClick = {
                    viewModel.onCentralButtonClick()
                }
            )
        }
    ) { paddingValues ->
        // ========== NAVEGACIÓN DE TABS ==========
        // ✅ Delegado a MainTabNavigation (igual que AppNavigation)
        // ✅ Mantiene la consistencia arquitectónica
        MainTabNavigation(
            navController = tabNavController,
            startDestination = HOME_GRAPH,
            paddingValues = paddingValues
        )
        
        // ========== MODAL (se muestra SOBRE todo) ==========
        // ✅ Siempre disponible sin importar en qué grafo/pantalla estés
        AddTaskModalComponent(
            isVisible = uiState.isModalOpen,
            onDismiss = {
                viewModel.onModalDismiss()
            }
        )
    }
}

/**
 * Función helper para navegar entre tabs (grafos)
 * 
 * RESPONSABILIDAD:
 * - Mapear BottomMenuOption a la ruta del grafo correspondiente
 * - Configurar la navegación con saveState/restoreState
 * 
 * COMPORTAMIENTO:
 * - saveState = true: Guarda el backstack y estado del grafo actual
 * - restoreState = true: Restaura el backstack al volver a este grafo
 * - launchSingleTop = true: Evita duplicar la misma pantalla
 * 
 * EJEMPLO:
 * Usuario está en: food_graph → food_list → food_detail/3
 * Presiona tab EJERCICIOS → Estado de food_graph se GUARDA
 * Presiona tab COMIDA → Estado de food_graph se RESTAURA (sigue en food_detail/3) ✅
 */
private fun navigateToTab(
    navController: NavHostController,
    option: BottomMenuOption
) {
    // Mapear opción del bottom nav a ruta del grafo
    val route = when (option) {
        BottomMenuOption.HOME -> HOME_GRAPH
        BottomMenuOption.EXERCISES -> EXERCISES_GRAPH
        BottomMenuOption.FOOD -> FOOD_GRAPH
        BottomMenuOption.SETTINGS -> SETTINGS_GRAPH
        BottomMenuOption.MODAL_OPTIONS -> return  // No navega, solo abre modal
    }
    
    navController.navigate(route) {
        // Limpia el backstack hasta la primera pantalla (home_graph)
        popUpTo(navController.graph.startDestinationId) {
            saveState = true  // ✅ Guarda el estado del grafo actual
        }
        launchSingleTop = true  // ✅ Evita duplicar la misma pantalla
        restoreState = true  // ✅ Restaura el estado del grafo de destino
    }
}

