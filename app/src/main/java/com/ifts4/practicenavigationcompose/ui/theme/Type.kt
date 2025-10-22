package com.ifts4.practicenavigationcompose.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * ===== TYPOGRAPHY - ESTILOS DE TEXTO PERSONALIZADOS =====
 * 
 * CÓMO USAR EN TU CÓDIGO:
 * 
 * Opción 1 - Desde MaterialTheme (dentro de tu Theme):
 * Text("Hola", style = MaterialTheme.typography.titleLarge)
 * 
 * Opción 2 - Estilos custom directos (fuera del Theme):
 * Text("Hola", style = AppTitleStyle)
 */

// ===== Material3 Typography (se usa con MaterialTheme) =====
val Typography = Typography(
    
    // Título grande - Para títulos principales de pantalla
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        color = DarkGreen
    ),
    
    // Título mediano - Para subtítulos
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = DarkGreen
    ),
    
    // Body grande - Para texto normal
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = DarkGreen
    ),
    
    // Body mediano - Para texto secundario
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        color = DarkGreen.copy(alpha = 0.7f)
    ),
    
    // Label pequeño - Para labels y hints
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        color = DarkGreen.copy(alpha = 0.6f)
    )
)

// ===== Custom TextStyles (uso directo) =====

/**
 * Estilo para el título "GoodLife" del login
 */
val AppTitleStyle = TextStyle(
    fontSize = 48.sp,
    fontWeight = FontWeight.Bold,
    color = DarkGreen
)

/**
 * Estilo para subtítulos
 */
val AppSubtitleStyle = TextStyle(
    fontSize = 16.sp,
    fontWeight = FontWeight.Normal,
    color = DarkGreen.copy(alpha = 0.8f)
)

/**
 * Estilo para subtítulos
 */
val AppHeaderSubtitleStyle = TextStyle(
    fontSize = 32.sp,
    fontWeight = FontWeight.Bold,
    color = DarkGreen
)

/**
 * Estilo para botones
 */
val AppButtonTextStyle = TextStyle(
    fontSize = 16.sp,
    fontWeight = FontWeight.Bold,
    color = androidx.compose.ui.graphics.Color.White
)

/**
 * Estilo para links
 */
val AppLinkStyle = TextStyle(
    fontWeight = FontWeight.Bold,
    color = DegradeBackground5  // Color turquesa
)