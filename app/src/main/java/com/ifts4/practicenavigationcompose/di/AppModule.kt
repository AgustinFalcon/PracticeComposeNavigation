package com.ifts4.practicenavigationcompose.di

import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import com.ifts4.practicenavigationcompose.navigation.route.AppCallbackManagerImpl
import com.ifts4.practicenavigationcompose.screen.login.LoginViewModel
import com.ifts4.practicenavigationcompose.screen.splash.SplashViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

/**
 * ===== MÓDULO DE KOIN - CONTENEDOR DE DEPENDENCIAS =====
 * 
 * Este módulo define TODAS las dependencias que Koin puede inyectar.
 * 
 * TIPOS DE SCOPE:
 * - single: Singleton (una sola instancia en toda la app)
 * - factory: Nueva instancia cada vez que se inyecta
 * - viewModel: Específico para ViewModels de Android
 * 
 * CÓMO FUNCIONA:
 * 1. Defines las dependencias aquí
 * 2. Koin las crea automáticamente cuando las necesitas
 * 3. Las inyectas con "by inject()" o "get()"
 */
val appModule = module {

    /**
     * NAVIGATION - Singleton
     * 
     * AppCallbackManager es único en toda la app (single).
     * MainActivity lo inyecta con "by inject()"
     * 
     * Sintaxis:
     * single<Interfaz> { Implementación() }
     */
    single<AppCallbackManager> { 
        AppCallbackManagerImpl() 
    }

    /**
     * VIEWMODELS
     * 
     * Los ViewModels se registran con scope "viewModel" especial de Koin.
     * Esto permite que Koin maneje su lifecycle automáticamente.
     * 
     * Se inyectan en los Owners con:
     * - koinViewModel() en Compose (recomendado)
     * - remember { get(SplashViewModel::class.java) } (alternativa)
     * 
     * Koin inyecta dependencias automáticamente con get():
     * - get() obtiene la dependencia del tipo correspondiente
     * - Si es un single, siempre inyecta la misma instancia
     */
    viewModel { 
        SplashViewModel(
            callbackManager = get()  // Koin inyecta AppCallbackManager automáticamente
        ) 
    }

    viewModel { 
        LoginViewModel(
            callbackManager = get()  // Koin inyecta AppCallbackManager
        ) 
    }
}
