package com.ifts4.practicenavigationcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackAction
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import com.ifts4.practicenavigationcompose.navigation.route.AppNavigation
import com.ifts4.practicenavigationcompose.navigation.route.LOGIN_ROUTE
import com.ifts4.practicenavigationcompose.navigation.route.MAIN_ROUTE
import com.ifts4.practicenavigationcompose.navigation.route.REGISTER_ROUTE
import com.ifts4.practicenavigationcompose.navigation.route.SPLASH_ROUTE
import com.ifts4.practicenavigationcompose.ui.theme.PracticeNavigationComposeTheme
import org.koin.android.ext.android.inject

/**
 * ===== MAIN ACTIVITY - COORDINADORA DE NAVEGACIÓN =====
 * 
 * Esta Activity tiene 2 roles principales:
 * 
 * 1. SETUP: Inicializa el NavController y el sistema de navegación Compose
 * 2. OBSERVADORA: Implementa los callbacks de navegación
 * 
 * FLUJO DE NAVEGACIÓN COMPLETO:
 * 
 * ViewModel/Screen
 *       ↓
 * callbackManager.notifyAction(NAVIGATE_TO_HOME)
 *       ↓
 * AppCallbackManagerImpl busca callbacks registrados
 *       ↓
 * MainActivity.onNavigateToHome() se ejecuta
 *       ↓
 * navController.navigate(HOME_ROUTE)
 *       ↓
 * NavHost muestra HomeScreen
 * 
 * NOTA: MainActivity implementa 4 interfaces (fun interface) para recibir callbacks
 */
class MainActivity :
    ComponentActivity(),
    // Implementa las 4 interfaces de callback para escuchar eventos de navegación
    AppCallbackManager.OnNavigateToHomeAction,        // Escucha NAVIGATE_TO_HOME
    AppCallbackManager.OnNavigateToRegisterAction,    // Escucha NAVIGATE_TO_REGISTER
    AppCallbackManager.OnNavigateBackAction,          // Escucha NAVIGATE_BACK
    AppCallbackManager.OnNavigateToLoginAction {      // Escucha NAVIGATE_TO_LOGIN

    /**
     * Inyección de dependencias con Koin.
     * callbackManager es el intermediario entre screens y navegación.
     */
    private val callbackManager: AppCallbackManager by inject()
    
    /**
     * NavController de Jetpack Compose.
     * Es el que realmente navega entre pantallas.
     */
    private lateinit var navController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // PASO 1: Registrar esta Activity como observador de acciones de navegación
        registerCallbacks()

        setContent {
            PracticeNavigationComposeTheme {
                // PASO 2: Crear el NavController
                val controller = rememberNavController()
                navController = controller

                // PASO 3: Iniciar el NavHost con la ruta inicial (SPLASH)
                AppNavigation(
                    navController = navController,
                    startDestination = SPLASH_ROUTE
                )
            }
        }
    }

    /**
     * Registra MainActivity como callback para todas las acciones de navegación.
     * 
     * Esto dice: "Cuando alguien notifique NAVIGATE_TO_HOME, ejecuta 
     * onNavigateToHome() en esta Activity"
     * 
     * El "this" funciona porque MainActivity implementa las interfaces OnNavigateToXxxAction
     */
    private fun registerCallbacks() {
        // Registra esta Activity para escuchar cada acción
        callbackManager.registerAction(AppCallbackAction.NAVIGATE_BACK, this)
        callbackManager.registerAction(AppCallbackAction.NAVIGATE_TO_LOGIN, this)
        callbackManager.registerAction(AppCallbackAction.NAVIGATE_TO_REGISTER, this)
        callbackManager.registerAction(AppCallbackAction.NAVIGATE_TO_HOME, this)
    }

    /**
     * ===== IMPLEMENTACIÓN DE LOS CALLBACKS =====
     * 
     * Cada método corresponde a una interfaz implementada.
     * Estos métodos se ejecutan cuando callbackManager.notifyAction() se llama
     * desde cualquier parte de la app.
     */

    /**
     * Callback: Navegar a Main (pantalla principal con tabs)
     * 
     * popUpTo(0) { inclusive = true }:
     * - Limpia TODO el backstack hasta el inicio (0)
     * - inclusive = true significa que también elimina el destino 0
     * - Resultado: Main es la única pantalla en el stack (no puedes volver atrás)
     * - Uso típico: Después de login exitoso
     */
    override fun onNavigateToHome() {
        navController.navigate(MAIN_ROUTE) {
            popUpTo(0) { inclusive = true }
        }
    }

    /**
     * Callback: Navegar a Register
     * Navegación simple sin limpiar el stack.
     * El usuario puede volver atrás.
     */
    override fun onNavigateToRegister() {
        navController.navigate(REGISTER_ROUTE)
    }

    /**
     * Callback: Navegar hacia atrás
     * Usa el sistema de back press de Android (respeta gestos y botón físico)
     */
    override fun onNavigateBack() {
        onBackPressedDispatcher.onBackPressed()
    }

    /**
     * Callback: Navegar a Login
     * 
     * popUpTo(SPLASH_ROUTE) { inclusive = true }:
     * - Elimina todo el stack hasta SPLASH_ROUTE (incluido)
     * - Resultado: Login es la única pantalla en el stack
     * - Uso típico: Después del splash cuando no hay sesión activa
     */
    override fun onNavigateToLogin() {
        navController.navigate(LOGIN_ROUTE) {
            popUpTo(SPLASH_ROUTE) { inclusive = true }
        }
    }

    /**
     * Limpieza: Des-registra todos los callbacks para evitar memory leaks.
     * 
     * Si no haces esto, MainActivity quedaría referenciada en el callbackManager
     * incluso después de destruirse, causando un memory leak.
     */
    override fun onDestroy() {
        super.onDestroy()
        callbackManager.unRegisterActions(this)
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PracticeNavigationComposeTheme {
        Greeting("Android")
    }
}