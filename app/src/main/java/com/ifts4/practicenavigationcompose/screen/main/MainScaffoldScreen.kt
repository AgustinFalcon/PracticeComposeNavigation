package com.ifts4.practicenavigationcompose.screen.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ifts4.practicenavigationcompose.component.AddTaskModalComponent
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavigationComponent
import com.ifts4.practicenavigationcompose.component.BottomNavigationParams
import com.ifts4.practicenavigationcompose.navigation.route.EXERCISES_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.FOOD_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.HOME_GRAPH
import com.ifts4.practicenavigationcompose.navigation.route.MainTabNavigation
import com.ifts4.practicenavigationcompose.navigation.route.SETTINGS_GRAPH
import org.koin.androidx.compose.koinViewModel


/**
 * ===== SCREEN (obtiene ViewModels y datos) =====
 * Responsabilidad: Obtener estado del ViewModel y pasarlo al Content
 */
@Composable
fun MainScaffoldScreen(
    modifier: Modifier = Modifier,
    viewModel: MainScaffoldViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val tabNavController = rememberNavController()
    
    MainScaffoldContent(
        modifier = modifier,
        uiState = uiState,
        tabNavController = tabNavController,
        onTabSelected = { option ->
            viewModel.onTabSelected(option)
            navigateToTab(tabNavController, option)
        },
        onCentralButtonClick = {
            viewModel.onCentralButtonClick()
        },
        onModalDismiss = {
            viewModel.onModalDismiss()
        }
    )
}


/**
 * ===== CONTENT (UI pura, sin dependencias) =====
 * Responsabilidad: Solo renderizar UI basado en parámetros
 * 
 * ✅ Ventajas:
 * - Componentes sin Hilt, sin ViewModel
 * - Fáciles de testear
 * - Funcionan con Previews
 */
@Composable
private fun MainScaffoldContent(
    modifier: Modifier = Modifier,
    uiState: MainScaffoldUiState,
    tabNavController: NavHostController,
    onTabSelected: (BottomMenuOption) -> Unit,
    onCentralButtonClick: () -> Unit,
    onModalDismiss: () -> Unit
) {
    // Crear params para BottomNavigationComponent
    val bottomNavParams = BottomNavigationParams(
        items = uiState.bottomNavItems,
        selectedOption = uiState.selectedOption,
        isMenuOpen = uiState.isModalOpen
    )
    
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        bottomBar = {
            BottomNavigationComponent(
                params = bottomNavParams,
                onItemClick = onTabSelected,
                centralButtonSize = 64.dp,
                onCentralButtonClick = onCentralButtonClick
            )
        }
    ) { paddingValues ->
        MainTabNavigation(
            navController = tabNavController,
            startDestination = HOME_GRAPH,
            paddingValues = paddingValues
        )
        
        AddTaskModalComponent(
            isVisible = uiState.isModalOpen,
            onDismiss = onModalDismiss
        )
    }
}


private fun navigateToTab(
    navController: NavHostController,
    option: BottomMenuOption
) {
    val route = when (option) {
        BottomMenuOption.HOME -> HOME_GRAPH
        BottomMenuOption.EXERCISES -> EXERCISES_GRAPH
        BottomMenuOption.FOOD -> FOOD_GRAPH
        BottomMenuOption.SETTINGS -> SETTINGS_GRAPH
        BottomMenuOption.MODAL_OPTIONS -> return
    }
    
    navController.navigate(route) {
        popUpTo(navController.graph.startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

