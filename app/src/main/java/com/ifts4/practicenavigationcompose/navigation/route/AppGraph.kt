package com.ifts4.practicenavigationcompose.navigation.route

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ifts4.practicenavigationcompose.screen.home.HomeScreenOwner
import com.ifts4.practicenavigationcompose.screen.login.LoginScreenOwner
import com.ifts4.practicenavigationcompose.screen.main.MainScaffoldScreen
import com.ifts4.practicenavigationcompose.screen.registry.RegisterScreenOwner
import com.ifts4.practicenavigationcompose.screen.splash.SplashScreenOwner

/**
 * ===== DEFINICIÓN DE RUTAS DE NIVEL APP =====
 * 
 * Rutas principales de la aplicación (nivel superior).
 * Estas rutas controlan la navegación entre Splash, Login, Register y la pantalla principal.
 * 
 * NOTA: Estas son diferentes a las rutas de TABS (ver MainTabGraph.kt)
 */
const val SPLASH_ROUTE = "splash"       // Pantalla inicial de carga
const val LOGIN_ROUTE = "login"         // Pantalla de inicio de sesión
const val REGISTER_ROUTE = "register"   // Pantalla de registro
const val MAIN_ROUTE = "main"           // Pantalla principal (MainScaffoldScreen con tabs)

/**
 * ===== EXTENSION FUNCTION EN NAVGRAPHBUILDER =====
 * 
 * Esta función extiende NavGraphBuilder para agregar todas las rutas de la app.
 * 
 * Por qué es una extension function:
 * - Permite usar la sintaxis "limpia" dentro de NavHost { addAppGraph() }
 * - Accede directamente a las funciones de NavGraphBuilder (como composable())
 * - Organiza todas las rutas en un solo lugar
 * 
 * ANALOGÍA:
 * NavGraphBuilder = Libro de direcciones
 * addAppGraph() = Añadir todas las direcciones al libro
 * composable() = Agregar una dirección específica
 * 
 * FLUJO:
 * 1. NavHost llama a addAppGraph()
 * 2. addAppGraph() define cada ruta con composable()
 * 3. composable() asocia una ruta (String) con una Screen (@Composable)
 * 4. Cuando navController.navigate("login") se llama, NavHost busca la ruta
 *    y muestra el @Composable correspondiente
 */
fun NavGraphBuilder.addAppGraph() {
    
    /**
     * ===== PATRÓN OWNER IMPLEMENTADO =====
     * 
     * Cada composable() define:
     * - route: String identificador único ("splash", "login", etc.)
     * - content: @Composable Owner que orquesta la Screen
     * 
     * FLUJO DEL PATRÓN OWNER:
     * 1. AppGraph llama al Owner (ej: SplashScreenOwner)
     * 2. Owner obtiene el ViewModel de Koin
     * 3. Owner pasa el ViewModel y callbacks a la Screen
     * 4. Screen es UI pura sin dependencias
     * 
     * BENEFICIOS:
     * - Separación de responsabilidades
     * - Testing más fácil
     * - Previews funcionales sin dependencias
     * - ViewModels desacoplados de las Screens
     */
    
    composable(SPLASH_ROUTE) {
        SplashScreenOwner()
    }

    composable(LOGIN_ROUTE) {
        LoginScreenOwner()
    }

    composable(REGISTER_ROUTE) {
        RegisterScreenOwner()
    }

    composable(MAIN_ROUTE) {
        // ✅ MainScaffoldScreen contiene:
        // - Header (siempre visible)
        // - Bottom Navigation (siempre visible)
        // - NavHost interno (cambia según tab)
        // - Modal (siempre disponible sobre cualquier pantalla)
        MainScaffoldScreen()
    }
}

/**
 * ===== RESUMEN DEL FLUJO COMPLETO =====
 * 
 * 1. MainActivity crea NavController
 * 2. MainActivity llama a AppNavigation(navController)
 * 3. AppNavigation crea NavHost con addAppGraph()
 * 4. addAppGraph() registra todas las rutas
 * 5. ViewModel llama a callbackManager.notifyAction(NAVIGATE_TO_LOGIN)
 * 6. CallbackManager ejecuta MainActivity.onNavigateToLogin()
 * 7. MainActivity llama a navController.navigate(LOGIN_ROUTE)
 * 8. NavHost busca LOGIN_ROUTE en el graph
 * 9. NavHost muestra LoginScreen
 */

