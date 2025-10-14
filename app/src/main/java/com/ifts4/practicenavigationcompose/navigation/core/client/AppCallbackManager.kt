package com.ifts4.practicenavigationcompose.navigation.core.client

/**
 * ===== PATRÓN OBSERVER PARA NAVEGACIÓN =====
 * 
 * Este manager implementa el patrón Observer/PubSub para desacoplar
 * la lógica de navegación de las screens/viewmodels.
 * 
 * FLUJO:
 * 1. MainActivity se REGISTRA como observador de acciones específicas
 * 2. ViewModel/Screen NOTIFICA una acción (ej: NAVIGATE_TO_HOME)
 * 3. El manager EJECUTA el callback correspondiente en MainActivity
 * 4. MainActivity navega usando navController
 * 
 * Beneficio: Las screens no necesitan conocer el NavController directamente
 */
interface AppCallbackManager {
    
    /**
     * Registra un callback para escuchar una acción específica.
     * Ej: registerAction(NAVIGATE_TO_HOME, mainActivity)
     */
    fun registerAction(action: AppCallbackAction, callback: Callback)
    
    /**
     * Des-registra un callback de una acción específica
     */
    fun unRegisterAction(action: AppCallbackAction, callback: Callback)
    
    /**
     * Des-registra un callback de TODAS las acciones
     * Usado en onDestroy() para evitar memory leaks
     */
    fun unRegisterActions(callback: Callback)
    
    /**
     * Notifica/dispara una acción desde cualquier parte de la app.
     * Ej: callbackManager.notifyAction(AppCallbackAction.NAVIGATE_TO_HOME)
     * Esto ejecutará onNavigateToHome() en todos los callbacks registrados
     */
    fun notifyAction(action: AppCallbackAction, vararg params: Any)

    /**
     * Interfaz marcadora base para todos los callbacks.
     * Es como un "tag" que identifica que algo puede ser un callback.
     */
    interface Callback


    /**
     * ===== FUN INTERFACE - INTERFAZ SAM (Single Abstract Method) =====
     * 
     * La palabra clave "fun interface" define una interfaz con UN SOLO método abstracto.
     * Kotlin permite implementarlas usando lambdas directamente.
     * 
     * EJEMPLO SIN fun interface:
     * class MainActivity : OnNavigateBackAction {
     *     override fun onNavigateBack() { /* código */ }
     * }
     * 
     * EJEMPLO CON fun interface (más conciso):
     * val callback = OnNavigateBackAction { /* código */ }
     * 
     * Por qué están dentro de AppCallbackManager:
     * - Organización: Todos los callbacks relacionados en un mismo lugar
     * - Herencia: Todas heredan de Callback (interfaz marcadora)
     * - Type safety: El compilador verifica que cada acción tenga su callback específico
     */
    
    /**
     * Callback para la acción de navegación hacia atrás
     */
    fun interface OnNavigateBackAction : Callback {
        fun onNavigateBack()
    }

    /**
     * Callback para navegar a la pantalla de login
     */
    fun interface OnNavigateToLoginAction : Callback {
        fun onNavigateToLogin()
    }

    /**
     * Callback para navegar a la pantalla de registro
     */
    fun interface OnNavigateToRegisterAction : Callback {
        fun onNavigateToRegister()
    }

    /**
     * Callback para navegar a la pantalla home
     */
    fun interface OnNavigateToHomeAction : Callback {
        fun onNavigateToHome()
    }
}