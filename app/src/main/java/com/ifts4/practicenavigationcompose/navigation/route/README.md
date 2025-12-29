# 📚 Arquitectura de Navegación

## 🏗️ Estructura

```
navigation/route/
├── AppNavigation.kt          ← NavHost principal (nivel app)
├── AppGraph.kt               ← Rutas principales (Splash, Login, Home)
├── MainTabNavigation.kt      ← NavHost de tabs (dentro de MainScaffoldScreen)
└── MainTabGraph.kt           ← Rutas de tabs (HOME, EXERCISES, FOOD, SETTINGS)
```

---

## 🎯 Separación de Responsabilidades

### Nivel APP (navegación principal)

**AppNavigation.kt**
- Crea el NavHost principal
- Configura animaciones
- Delega rutas a AppGraph

**AppGraph.kt**
- Define rutas principales: `splash`, `login`, `register`, `home`
- Conecta Owners con rutas

### Nivel TABS (navegación interna)

**MainTabNavigation.kt**
- Crea el NavHost para las tabs
- Configura animaciones
- Delega rutas a MainTabGraph

**MainTabGraph.kt**
- Define grafos anidados: `home_graph`, `exercises_graph`, `food_graph`, `settings_graph`
- Cada grafo contiene múltiples rutas relacionadas
- Conecta Owners con rutas

---

## 🔄 Flujo Completo

```
MainActivity
    ↓ (crea navController)
AppNavigation
    ↓ (crea NavHost)
AppGraph
    ↓ (define rutas)
    ├── splash → SplashScreenOwner
    ├── login → LoginScreenOwner
    ├── register → RegisterScreenOwner
    └── home → MainScaffoldScreen
              ↓ (crea tabNavController)
          MainTabNavigation
              ↓ (crea NavHost interno)
          MainTabGraph
              ↓ (define grafos)
              ├── home_graph
              │   └── home → HomeScreenOwner
              ├── exercises_graph
              │   └── exercises → ExercisesScreenOwner
              ├── food_graph
              │   ├── food_list → FoodListScreenOwner
              │   ├── food_detail/{id} → FoodDetailScreenOwner
              │   └── food_edit/{id} → FoodEditScreenOwner
              └── settings_graph
                  └── settings → SettingsScreenOwner
```

---

## 📖 Cómo agregar una nueva pantalla

### Opción 1: Pantalla de nivel APP (fuera de tabs)

Edita `AppGraph.kt`:

```kotlin
fun NavGraphBuilder.addAppGraph() {
    composable("mi_nueva_ruta") {
        MiNuevaScreenOwner()
    }
}
```

### Opción 2: Pantalla dentro de una tab

Edita `MainTabGraph.kt`:

```kotlin
// Dentro del grafo correspondiente
navigation(route = "food_graph", startDestination = "food_list") {
    composable("food_list") { FoodListScreenOwner() }
    
    // ✅ Agregar nueva ruta
    composable("food_detail/{id}") { backStackEntry ->
        val foodId = backStackEntry.arguments?.getString("id") ?: ""
        FoodDetailScreenOwner(foodId = foodId)
    }
}
```

### Opción 3: Nueva tab completa

1. Agrega constante en `MainTabGraph.kt`:
```kotlin
const val MY_NEW_GRAPH = "my_new_graph"
```

2. Agrega grafo en `MainTabGraph.kt`:
```kotlin
fun NavGraphBuilder.addMainTabGraph() {
    // ... otros grafos
    
    navigation(route = MY_NEW_GRAPH, startDestination = "my_new_home") {
        composable("my_new_home") {
            MyNewScreenOwner()
        }
    }
}
```

3. Agrega opción en `BottomMenuOption`:
```kotlin
enum class BottomMenuOption {
    HOME,
    EXERCISES,
    FOOD,
    SETTINGS,
    MY_NEW_TAB  // ✅ Nueva
}
```

4. Actualiza `navigateToTab()` en `MainScaffoldScreen.kt`:
```kotlin
val route = when (option) {
    // ... otros casos
    BottomMenuOption.MY_NEW_TAB -> MY_NEW_GRAPH
}
```

---

## 💡 Mejores Prácticas

### ✅ DO (Hacer)

- Usar constantes para rutas
- Agrupar pantallas relacionadas en un grafo
- Documentar cada grafo con su propósito
- Usar Owners para separar UI de dependencias

### ❌ DON'T (No hacer)

- Hardcodear rutas como strings
- Mezclar lógica de navegación con UI
- Crear grafos demasiado grandes
- Navegar directamente desde ViewModels (usar callbacks)

---

## 🎯 Patrones Consistentes

### Navegación de nivel APP
```kotlin
// En ViewModel/Screen
callbackManager.notifyAction(NAVIGATE_TO_HOME)

// En MainActivity
override fun onNavigateToHome() {
    navController.navigate(HOME_ROUTE)
}
```

### Navegación dentro de tabs
```kotlin
// En Screen (recibe navController)
Button(onClick = {
    navController.navigate("food_detail/123")
})
```

---

## 📊 Ejemplo Completo

Ver comentarios detallados en cada archivo:
- `MainTabGraph.kt` - Ejemplos de grafos con sub-navegación
- `MainTabNavigation.kt` - Configuración de NavHost
- `MainScaffoldScreen.kt` - Integración con UI

---

## ❓ FAQ

**P: ¿Por qué dos NavHosts?**
R: Uno para navegación de nivel app (Splash, Login, Home), otro para navegación dentro de la app principal (tabs).

**P: ¿Cuándo usar navigation() vs composable()?**
R: `navigation()` crea un grafo con múltiples pantallas relacionadas. `composable()` define una pantalla individual.

**P: ¿Cómo paso parámetros?**
R: En la ruta: `"food_detail/{id}"`. En la navegación: `navigate("food_detail/123")`.

**P: ¿Cómo mantengo el estado al cambiar de tab?**
R: Con `saveState = true` y `restoreState = true` en navigate().









