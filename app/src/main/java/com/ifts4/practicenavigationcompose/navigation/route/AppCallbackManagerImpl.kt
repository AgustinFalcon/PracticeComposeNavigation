package com.ifts4.practicenavigationcompose.navigation.route

import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackAction
import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager

/**
 * ===== IMPLEMENTACIÓN DEL CALLBACK MANAGER =====
 * 
 * Esta clase mantiene un mapa de acciones → lista de callbacks registrados.
 * Es el "cerebro" que coordina quién escucha qué acción.
 * 
 * ESTRUCTURA INTERNA:
 * actionsMap = {
 *   NAVIGATE_TO_HOME: [mainActivity, otrosObservadores],
 *   NAVIGATE_TO_LOGIN: [mainActivity],
 *   ...
 * }
 */
class AppCallbackManagerImpl : AppCallbackManager {

    /**
     * Mapa que asocia cada acción con una lista de callbacks que la escuchan.
     * 
     * Ejemplo:
     * NAVIGATE_TO_HOME → [MainActivity, HomeViewModel, ...]
     * NAVIGATE_TO_LOGIN → [MainActivity]
     */
    private val actionsMap = mutableMapOf<AppCallbackAction, MutableList<AppCallbackManager.Callback>>()

    /**
     * Registra un callback para escuchar una acción específica.
     * 
     * Ejemplo:
     * registerAction(NAVIGATE_TO_HOME, mainActivity)
     * 
     * Esto agrega mainActivity a la lista de callbacks de NAVIGATE_TO_HOME.
     * Si la lista no existe, la crea con getOrPut().
     */
    override fun registerAction(
        action: AppCallbackAction,
        callback: AppCallbackManager.Callback
    ) {
        // getOrPut: Si no existe la key (action), crea una lista vacía
        // Luego agrega el callback a esa lista
        actionsMap.getOrPut(action) {
            mutableListOf()
        }.add(callback)
    }

    /**
     * Remueve un callback de una acción específica.
     */
    override fun unRegisterAction(
        action: AppCallbackAction,
        callback: AppCallbackManager.Callback
    ) {
        actionsMap[action]?.remove(callback)
    }

    /**
     * Remueve un callback de TODAS las acciones.
     * Útil en onDestroy() para limpiar todas las referencias.
     */
    override fun unRegisterActions(callback: AppCallbackManager.Callback) {
        actionsMap.values.forEach { it.remove(callback) }
    }

    /**
     * FUNCIÓN CLAVE: Notifica/dispara una acción.
     * 
     * FLUJO:
     * 1. Recibe una acción (ej: NAVIGATE_TO_HOME)
     * 2. Obtiene la lista de callbacks registrados para esa acción
     * 3. Hace un CAST al tipo correcto de callback
     * 4. Ejecuta el método correspondiente
     * 
     * El CAST es necesario porque:
     * - actionsMap guarda callbacks como tipo base (AppCallbackManager.Callback)
     * - Para ejecutar onNavigateToHome(), necesitamos el tipo específico (OnNavigateToHomeAction)
     * 
     * IMPORTANTE: Si el cast falla, lanzará ClassCastException. 
     * Esto pasa si registras un callback del tipo incorrecto para una acción.
     */
    override fun notifyAction(action: AppCallbackAction, vararg params: Any) {
        // Obtenemos todos los callbacks registrados para esta acción
        actionsMap[action]?.forEach { callback ->
            // Según la acción, hacemos cast al tipo correcto y ejecutamos su método
            when(action) {

                AppCallbackAction.NAVIGATE_BACK -> {
                    // Cast de Callback → OnNavigateBackAction
                    // Luego ejecuta onNavigateBack()
                    (callback as AppCallbackManager.OnNavigateBackAction).onNavigateBack()
                }

                AppCallbackAction.NAVIGATE_TO_LOGIN -> {
                    (callback as AppCallbackManager.OnNavigateToLoginAction).onNavigateToLogin()
                }

                AppCallbackAction.NAVIGATE_TO_REGISTER -> {
                    (callback as AppCallbackManager.OnNavigateToRegisterAction).onNavigateToRegister()
                }

                AppCallbackAction.NAVIGATE_TO_HOME -> {
                    (callback as AppCallbackManager.OnNavigateToHomeAction).onNavigateToHome()
                }
            }
        }
    }
}