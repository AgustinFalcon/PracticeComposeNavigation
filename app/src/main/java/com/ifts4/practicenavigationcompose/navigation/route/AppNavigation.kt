package com.ifts4.practicenavigationcompose.navigation.route

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

/**
 * ===== APP NAVIGATION - CONTENEDOR PRINCIPAL DE NAVEGACIÓN =====
 * 
 * Este es el punto de entrada del sistema de navegación de Compose.
 * NavHost es como un "frame" donde se muestran las diferentes pantallas.
 * 
 * CONCEPTOS:
 * - NavController: El "cerebro" que decide qué mostrar y maneja el backstack
 * - NavHost: El "contenedor" donde se renderizan las pantallas
 * - NavGraphBuilder: El "mapa" que define todas las rutas disponibles
 * 
 * ANALOGÍA:
 * - NavController = GPS (decide a dónde ir)
 * - NavHost = Ventana del auto (donde ves el destino)
 * - NavGraphBuilder = Mapa (todas las rutas disponibles)
 */
@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String = SPLASH_ROUTE  // Primera pantalla al abrir la app
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        
        // Animaciones de transición entre pantallas
        enterTransition = { fadeIn(animationSpec = tween(300)) },   // Fade in al entrar
        exitTransition = { fadeOut(animationSpec = tween(300)) },   // Fade out al salir
    ) {
        // Lambda con receiver (this = NavGraphBuilder)
        // Agrega todas las rutas/pantallas de la app al NavHost
        addAppGraph()
    }
}
