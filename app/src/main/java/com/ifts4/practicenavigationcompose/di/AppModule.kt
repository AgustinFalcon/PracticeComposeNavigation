package com.ifts4.practicenavigationcompose.di

import com.ifts4.practicenavigationcompose.navigation.core.client.AppCallbackManager
import com.ifts4.practicenavigationcompose.navigation.route.AppCallbackManagerImpl
import com.ifts4.practicenavigationcompose.screen.home.HomeViewModel
import com.ifts4.practicenavigationcompose.screen.login.LoginViewModel
import com.ifts4.practicenavigationcompose.screen.main.MainScaffoldViewModel
import com.ifts4.practicenavigationcompose.screen.registry.RegisterViewModel
import com.ifts4.practicenavigationcompose.screen.splash.SplashViewModel
import com.ifts4.practicenavigationcompose.screen.workouts.WorkoutHomeViewModel
import org.koin.core.module.dsl.viewModelOf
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
     * VIEWMODELS (Sintaxis moderna de Koin)
     * 
     * Los ViewModels se registran con "viewModelOf" (DSL moderno).
     * Esto permite que Koin maneje su lifecycle automáticamente.
     * 
     * SINTAXIS MODERNA:
     * - viewModelOf(::NombreViewModel) - Koin inyecta dependencias automáticamente
     * - Más concisa y type-safe que la sintaxis anterior
     * 
     * Se inyectan en los Owners con:
     * - koinViewModel() en Compose (recomendado)
     * 
     * Koin inyecta dependencias automáticamente:
     * - Busca en el módulo las dependencias del constructor
     * - Si es un single, siempre inyecta la misma instancia
     */
    viewModelOf(constructor = ::SplashViewModel)
    viewModelOf(constructor = ::LoginViewModel)
    viewModelOf(constructor = ::RegisterViewModel)
    viewModelOf(constructor = ::MainScaffoldViewModel)  // ✅ ViewModel del Scaffold principal
    viewModelOf(constructor = ::HomeViewModel)
    viewModelOf(constructor = ::WorkoutHomeViewModel)
}
