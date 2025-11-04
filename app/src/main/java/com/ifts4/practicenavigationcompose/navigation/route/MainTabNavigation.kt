package com.ifts4.practicenavigationcompose.navigation.route

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

/**
 * ===== MAIN TAB NAVIGATION - CONTENEDOR DE NAVEGACIÓN DE TABS =====
 * 
 * Similar a AppNavigation, pero para las tabs del bottom navigation.
 * 
 * DIFERENCIAS CON APPNAVIGATION:
 * - AppNavigation: Navegación de nivel app (Splash, Login, Home)
 * - MainTabNavigation: Navegación DENTRO de la app principal (tabs)
 * 
 * RESPONSABILIDAD:
 * - Crear el NavHost para las tabs
 * - Configurar animaciones de transición
 * - Delegar la definición de rutas a MainTabGraph
 * 
 * ANALOGÍA:
 * - AppNavigation = Carreteras entre ciudades
 * - MainTabNavigation = Calles dentro de una ciudad
 * 
 * PATRÓN:
 * MainScaffoldScreen
 *     ↓ (crea NavController)
 * MainTabNavigation
 *     ↓ (define NavHost)
 * MainTabGraph
 *     ↓ (define navigation graphs anidados)
 * Screens individuales
 */
@Composable
fun MainTabNavigation(
    navController: NavHostController,
    startDestination: String = HOME_GRAPH,  // Primera tab al abrir la app (HOME)
    paddingValues: androidx.compose.foundation.layout.PaddingValues = androidx.compose.foundation.layout.PaddingValues(0.dp)
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        
        // Animaciones de transición entre grafos (tabs)
        // Fade suave para que no sea muy agresivo al cambiar de tab
        enterTransition = { fadeIn(animationSpec = tween(200)) },
        exitTransition = { fadeOut(animationSpec = tween(200)) },
    ) {
        // Lambda con receiver (this = NavGraphBuilder)
        // Agrega todos los grafos de tabs (HOME, EXERCISES, FOOD, SETTINGS)
        addMainTabGraph()
    }
}

/**
 * ===== FLUJO COMPLETO =====
 * 
 * 1. MainScaffoldScreen crea tabNavController con rememberNavController()
 * 2. MainScaffoldScreen llama a MainTabNavigation(tabNavController, paddingValues)
 * 3. MainTabNavigation crea NavHost con el controller
 * 4. NavHost llama a addMainTabGraph() para registrar todos los grafos
 * 5. addMainTabGraph() define 4 grafos (HOME, EXERCISES, FOOD, SETTINGS)
 * 6. Cada grafo define sus propias rutas con composable()
 * 7. Usuario presiona tab → navigateToTab() en MainScaffoldScreen
 * 8. navController.navigate("food_graph")
 * 9. NavHost busca "food_graph" y muestra su startDestination ("food_list")
 * 10. FoodListScreen se renderiza DENTRO del Scaffold
 * 11. Bottom nav y header siguen visibles ✅
 */




