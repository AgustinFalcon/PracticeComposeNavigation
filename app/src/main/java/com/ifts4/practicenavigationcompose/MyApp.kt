package com.ifts4.practicenavigationcompose

import android.app.Application
import com.ifts4.practicenavigationcompose.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

/**
 * ===== CLASE APPLICATION - PUNTO DE ENTRADA DE LA APP =====
 * 
 * Esta clase se ejecuta ANTES que cualquier Activity.
 * Es el lugar ideal para inicializar dependencias globales como Koin.
 * 
 * RESPONSABILIDADES:
 * 1. Inicializar Koin (Dependency Injection)
 * 2. Registrar todos los módulos de dependencias
 * 3. Configurar contexto de la app
 * 
 * IMPORTANTE: Debes declarar esta clase en AndroidManifest.xml
 * con android:name=".MyApp"
 */
class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        
        /**
         * Inicializa Koin con:
         * - androidLogger(Level.ERROR): Logs solo de errores
         * - androidContext(this): Inyecta el contexto de Android
         * - modules(...): Registra todos los módulos de dependencias
         */
        startKoin {
            androidLogger(Level.ERROR)  // Puedes cambiar a Level.DEBUG para ver más logs
            androidContext(this@MyApp)
            modules(
                appModule  // Módulo con AppCallbackManager y otras dependencias globales
            )
        }
    }
}
























