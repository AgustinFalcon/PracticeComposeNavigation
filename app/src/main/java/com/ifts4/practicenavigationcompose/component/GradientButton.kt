package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(
        Color(0xFF6A4C93),  // Morado oscuro
        Color(0xFF8B5FBF)   // Morado claro
    ),
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        enabled = enabled,
        shape = RoundedCornerShape(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,  // ← Transparente para que se vea el degradado
            contentColor = Color.White
        ),
        contentPadding = PaddingValues(0.dp)  // Sin padding interno
    ) {
        // Box con el degradado de fondo
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(colors = colors),
                    shape = RoundedCornerShape(50.dp)
                ),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}

/**
 * ═══════════════════════════════════════════════════════════════════════
 * BOTONES PREDEFINIDOS CON COLORES ESPECÍFICOS
 * ═══════════════════════════════════════════════════════════════════════
 */

/**
 * Botón de Login (morado)
 */
@Composable
fun LoginButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Iniciar Sesión",
    enabled: Boolean = true
) {
    GradientButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        colors = listOf(
            Color(0xFF6A4C93),  // Morado oscuro
            Color(0xFF8B5FBF)   // Morado claro
        ),
        enabled = enabled
    )
}

/**
 * Botón de Register (turquesa/azul)
 */
@Composable
fun RegisterButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Register",
    enabled: Boolean = true
) {
    GradientButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        colors = listOf(
            Color(0xFF00BFA5),  // Turquesa
            Color(0xFF00ACC1)   // Azul claro
        ),
        enabled = enabled
    )
}

/**
 * Botón verde (para acciones de éxito)
 */
@Composable
fun SuccessButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Continue",
    enabled: Boolean = true
) {
    GradientButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        colors = listOf(
            Color(0xFF4CAF50),  // Verde
            Color(0xFF8BC34A)   // Verde claro
        ),
        enabled = enabled
    )
}

/**
 * Botón personalizado con los mismos colores que el TextField
 */
@Composable
fun TextFieldStyleButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Button",
    enabled: Boolean = true
) {
    GradientButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        colors = listOf(
            Color(0xFF00897B),  // DarkGreen (similar al TextField)
            Color(0xFF4DB6AC),  // LightGreen
            Color(0xFF80CBC4)   // Celeste
        ),
        enabled = enabled
    )
}




