package com.ifts4.practicenavigationcompose.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ═══════════════════════════════════════════════════════════════════════
// COLORES BASE
// ═══════════════════════════════════════════════════════════════════════

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val DarkGreen = Color(0xFF003C3C)

val LightGreen = Color(0xFF1EC691)

val GreenSelected = Color(0xFF00D26B)

val DegradeBackground1 = Color(0xFFB7FFD6)

val DegradeBackground2 = Color(0xFFA3F6E8)

val DegradeBackground3 = Color(0xFF85F8DC)

val DegradeBackground4 = Color(0xFF84E8F6)

val DegradeBackground5 = Color(0xFF6EDBFF)

// ═══════════════════════════════════════════════════════════════════════
// BRUSHES REUTILIZABLES
// ═══════════════════════════════════════════════════════════════════════

/**
 * Gradiente horizontal verde para títulos
 * Uso: style = TextStyle(..., brush = GreenGradientBrush)
 */
val TitleGreenGradientBrush = Brush.horizontalGradient(
    colors = listOf(
        DarkGreen,
        LightGreen,
        DarkGreen
    )
)

/**
 * Gradiente vertical para fondos
 * Uso: modifier = Modifier.background(BackgroundGradientBrush)
 */
val BackgroundScreenGradientBrush = Brush.verticalGradient(
    colors = listOf(
        DegradeBackground1,
        DegradeBackground2,
        DegradeBackground3,
        DegradeBackground4,
        DegradeBackground5,
    )
)