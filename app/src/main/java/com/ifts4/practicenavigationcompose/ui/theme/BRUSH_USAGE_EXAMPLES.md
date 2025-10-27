# 🎨 Guía de Uso de Brushes Reutilizables

## ✅ Enfoque Recomendado: Usar Brush con `.copy()`

### 1️⃣ Para Textos (Títulos con gradiente)

```kotlin
import com.ifts4.practicenavigationcompose.ui.theme.AppTitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.TitleGreenGradientBrush

// ✅ RECOMENDADO: Usa .copy() directamente
Text(
    text = "Crear cuenta",
    style = AppTitleStyle.copy(brush = TitleGreenGradientBrush)
)

// ✅ Con cualquier TextStyle
Text(
    text = "Mi Título",
    style = MaterialTheme.typography.headlineLarge.copy(
        brush = TitleGreenGradientBrush
    )
)

// ✅ Con estilo custom inline
Text(
    text = "Subtítulo",
    style = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    ).copy(brush = TitleGreenGradientBrush)
)
```

### 2️⃣ Para Fondos (Background)

```kotlin
import com.ifts4.practicenavigationcompose.ui.theme.BackgroundScreenGradientBrush

// ✅ RECOMENDADO: Usa el brush directamente
Box(
    modifier = Modifier
        .fillMaxSize()
        .background(brush = BackgroundScreenGradientBrush)
)
```

### 3️⃣ Usando TitleComponent

```kotlin
// ✅ Con gradiente por defecto
TitleComponent(textId = R.string.app_title_name)

// ✅ Con estilo personalizado + gradiente
TitleComponent(
    textId = R.string.register_title,
    style = TextStyle(fontSize = 36.sp, fontWeight = FontWeight.Bold)
)
```

---

## ❌ ¿Por qué NO usar extensiones como `.withGreenGradient()`?

```kotlin
// ❌ NO HACER - Over-engineering
fun TextStyle.withGreenGradient() = this.copy(brush = TitleGreenGradientBrush)

// Es exactamente lo mismo que:
// ✅ SÍ HACER - Más simple y directo
style.copy(brush = TitleGreenGradientBrush)
```

**Razones:**
1. **Kotlin ya tiene `.copy()`** → No necesitas wrapper
2. **Más explícito** → Se ve claramente qué estás modificando
3. **Menos código** → No necesitas funciones extra
4. **Sigue convenciones de Compose** → Todos usan `.copy()`

---

## 🎯 Resumen

✅ **Haz esto:**
- Define Brushes reutilizables en `Color.kt`
- Usa `.copy(brush = MiBrush)` cuando necesites aplicarlo

❌ **NO hagas esto:**
- Crear funciones de extensión que solo llamen a `.copy()`
- Duplicar definiciones de gradientes
- Over-engineering con abstracciones innecesarias

---

## 📦 Brushes Disponibles

### `TitleGreenGradientBrush`
- **Tipo:** Horizontal gradient
- **Colores:** DarkGreen → LightGreen → DarkGreen
- **Uso:** Títulos y textos destacados

### `BackgroundScreenGradientBrush`
- **Tipo:** Vertical gradient
- **Colores:** DegradeBackground1 → DegradeBackground5
- **Uso:** Fondos de pantallas completas

---

## 🔧 Agregar más Brushes

Si necesitas más gradientes, agrégalos en `Color.kt`:

```kotlin
// Color.kt
val MyCustomBrush = Brush.radialGradient(
    colors = listOf(Color.Blue, Color.Purple, Color.Pink)
)

val MyLinearBrush = Brush.linearGradient(
    colors = listOf(Color.Red, Color.Orange),
    start = Offset(0f, 0f),
    end = Offset(100f, 100f)
)
```

Luego úsalos con `.copy()`:

```kotlin
Text(
    text = "Hola",
    style = AppTitleStyle.copy(brush = MyCustomBrush)
)
```









