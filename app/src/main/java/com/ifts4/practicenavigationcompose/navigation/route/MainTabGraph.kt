package com.ifts4.practicenavigationcompose.navigation.route

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.ifts4.practicenavigationcompose.screen.home.HomeScreenOwner
import com.ifts4.practicenavigationcompose.screen.workouts.WorkoutHomeScreenOwner

/**
 * ===== DEFINICIÓN DE RUTAS PARA TABS =====
 * 
 * Constantes para los Navigation Graphs anidados (nivel TABS).
 * Cada grafo representa una tab del bottom navigation.
 * 
 * NOMENCLATURA:
 * - *_GRAPH: Ruta del grafo completo (navegación entre tabs)
 * - *_ROUTE: Ruta de pantalla específica dentro del grafo
 * 
 * NOTA: Estas son diferentes a las rutas de nivel APP (ver AppGraph.kt)
 */
// ========== GRAFOS (TABS) ==========
const val HOME_GRAPH = "home_graph"           // Grafo de tab HOME/DIARIO
const val EXERCISES_GRAPH = "exercises_graph" // Grafo de tab EJERCICIOS
const val FOOD_GRAPH = "food_graph"           // Grafo de tab COMIDA
const val SETTINGS_GRAPH = "settings_graph"   // Grafo de tab MÁS/SETTINGS

// ========== RUTAS DENTRO DE CADA GRAFO ==========
// HOME Graph
const val HOME_ROUTE = "home"                 // Pantalla principal de HOME

// EXERCISES Graph
const val EXERCISES_ROUTE = "exercises"       // Pantalla principal de EJERCICIOS

// FOOD Graph
const val FOOD_LIST_ROUTE = "food_list"       // Lista de comidas
const val FOOD_DETAIL_ROUTE = "food_detail/{id}"  // Detalle de comida (con parámetro)

// SETTINGS Graph
const val SETTINGS_ROUTE = "settings"         // Pantalla principal de SETTINGS

/**
 * ===== EXTENSION FUNCTION EN NAVGRAPHBUILDER =====
 * 
 * Similar a addAppGraph(), pero para las tabs.
 * Define todos los Navigation Graphs anidados (uno por tab).
 * 
 * CONCEPTO:
 * - Cada tab tiene su propio grafo con pantallas relacionadas
 * - Permite navegación DENTRO de cada tab
 * - Backstack independiente por tab
 * 
 * ANALOGÍA:
 * - AppGraph = Mapa del país (navegación principal)
 * - MainTabGraph = Mapa de la ciudad (navegación dentro de la app principal)
 */
fun NavGraphBuilder.addMainTabGraph() {
    
    /**
     * ========== GRAFO: HOME/DIARIO ==========
     * 
     * Tab principal donde el usuario ve sus tareas/objetivos del día.
     * 
     * Estructura:
     * - home (pantalla principal)
     * - TODO: Agregar más pantallas si necesitas sub-navegación
     *   Ejemplo: home_detail, home_edit, etc.
     */
    navigation(
        route = HOME_GRAPH,
        startDestination = HOME_ROUTE
    ) {
        composable(HOME_ROUTE) {
            HomeScreenOwner()
        }
        
        // TODO: Agregar más rutas cuando necesites navegación dentro de HOME
        // composable("home_detail/{id}") { backStackEntry ->
        //     val itemId = backStackEntry.arguments?.getString("id") ?: ""
        //     HomeDetailScreen(itemId = itemId)
        // }
    }
    
    /**
     * ========== GRAFO: EJERCICIOS ==========
     * 
     * Tab donde el usuario registra y ve sus ejercicios.
     * 
     * Estructura futura:
     * - exercises (lista de ejercicios)
     * - exercise_detail/{id} (detalle de un ejercicio)
     * - exercise_start/{id} (iniciar sesión de ejercicio)
     */
    navigation(
        route = EXERCISES_GRAPH,
        startDestination = EXERCISES_ROUTE
    ) {
        composable(EXERCISES_ROUTE) {
            // TODO: Crear ExercisesScreenOwner
            WorkoutHomeScreenOwner()
        }
        
        // TODO: Agregar rutas de ejercicios
        // composable("exercise_detail/{id}") { backStackEntry ->
        //     val exerciseId = backStackEntry.arguments?.getString("id") ?: ""
        //     ExerciseDetailScreenOwner(exerciseId = exerciseId)
        // }
    }
    
    /**
     * ========== GRAFO: COMIDA ==========
     * 
     * Tab donde el usuario registra sus comidas y ve su nutrición.
     * 
     * Estructura futura:
     * - food_list (lista de comidas del día)
     * - food_detail/{id} (detalle de una comida)
     * - food_edit/{id} (editar comida)
     * - food_add (agregar nueva comida)
     */
    navigation(
        route = FOOD_GRAPH,
        startDestination = FOOD_LIST_ROUTE
    ) {
        composable(FOOD_LIST_ROUTE) {
            // TODO: Crear FoodListScreenOwner
            FoodPlaceholder()
        }
        
        // TODO: Agregar rutas de comida
        // composable("food_detail/{id}") { backStackEntry ->
        //     val foodId = backStackEntry.arguments?.getString("id") ?: ""
        //     FoodDetailScreenOwner(foodId = foodId)
        // }
        // 
        // composable("food_edit/{id}") { backStackEntry ->
        //     val foodId = backStackEntry.arguments?.getString("id") ?: ""
        //     FoodEditScreenOwner(foodId = foodId)
        // }
        //
        // composable("food_add") {
        //     FoodAddScreenOwner()
        // }
    }
    
    /**
     * ========== GRAFO: MÁS/SETTINGS ==========
     * 
     * Tab de configuración y opciones adicionales.
     * 
     * Estructura futura:
     * - settings (pantalla principal)
     * - profile (perfil del usuario)
     * - notifications (configuración de notificaciones)
     * - about (acerca de la app)
     */
    navigation(
        route = SETTINGS_GRAPH,
        startDestination = SETTINGS_ROUTE
    ) {
        composable(SETTINGS_ROUTE) {
            // TODO: Crear SettingsScreenOwner
            SettingsPlaceholder()
        }
        
        // TODO: Agregar rutas de configuración
        // composable("profile") {
        //     ProfileScreenOwner()
        // }
        //
        // composable("notifications") {
        //     NotificationsScreenOwner()
        // }
    }
}

/**
 * ===== PLACEHOLDERS TEMPORALES =====
 * 
 * Estos @Composables se reemplazarán por Owners reales cuando crees las pantallas.
 */
@Composable
private fun ExercisesPlaceholder() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de EJERCICIOS", fontSize = 24.sp)
    }
}

@Composable
private fun FoodPlaceholder() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de COMIDA", fontSize = 24.sp)
    }
}

@Composable
private fun SettingsPlaceholder() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de MÁS", fontSize = 24.sp)
    }
}

/**
 * ===== HELPER FUNCTION: Construir ruta con parámetros =====
 * 
 * Uso:
 * navController.navigate(buildFoodDetailRoute(foodId = "123"))
 */
fun buildFoodDetailRoute(foodId: String) = "food_detail/$foodId"

/**
 * ===== RESUMEN DEL FLUJO =====
 * 
 * 1. MainScaffoldScreen crea NavController
 * 2. MainScaffoldScreen llama a MainTabNavigation(navController)
 * 3. MainTabNavigation crea NavHost con addMainTabGraph()
 * 4. addMainTabGraph() registra todos los grafos (uno por tab)
 * 5. Usuario presiona tab → navigateToTab() en MainScaffoldScreen
 * 6. NavController navega al grafo correspondiente
 * 7. NavHost muestra la pantalla inicial del grafo
 * 8. Usuario navega dentro del grafo (ej: de food_list a food_detail)
 * 9. Bottom nav y header SIGUEN VISIBLES ✅
 */

