package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.DegradeBackground5
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen

/**
 * ═══════════════════════════════════════════════════════════════════════
 * BUTTON COMPONENT - BOTÓN REUTILIZABLE CON GRADIENTE
 * ═══════════════════════════════════════════════════════════════════════
 *
 * CARACTERÍSTICAS:
 * - Colores por defecto para enabled/disabled
 * - Degradado automático según el estado
 * - Enabled: Verde degradado (DarkGreen → LightGreen → DegradeBackground5)
 * - Disabled: Gris degradado
 *
 * RESPONSABILIDADES DEL COMPONENTE:
 * ✅ Decidir qué colores usar según enabled/disabled
 * ✅ Aplicar el gradiente
 * ✅ Manejar la visualización
 *
 * RESPONSABILIDADES DE LA SCREEN:
 * ✅ Decidir si el botón está enabled o disabled (lógica de negocio)
 * ✅ Pasar el callback onClick
 * ✅ Pasar el texto
 *
 * USO:
 * ```
 * ButtonComponent(
 *     text = "Iniciar Sesión",
 *     enabled = isFormValid,  // ← La screen decide
 *     onClick = { viewModel.login() }
 * )
 * ```
 */

// ═══════════════════════════════════════════════════════════════════════
// ESTADO VISUAL DEL BOTÓN
// ═══════════════════════════════════════════════════════════════════════

/**
 * Estado visual del botón
 * Encapsula los colores según el estado enabled/disabled
 */
data class ButtonVisualState(
    val backgroundColors: List<Color>,
    val textColor: Color = Color.White
) {
    companion object {
        /**
         * Estado ENABLED (formulario válido, botón activo)
         * Degradado verde vibrante
         */
        val Enabled = ButtonVisualState(
            backgroundColors = listOf(
                DarkGreen,
                LightGreen,
                DegradeBackground5
            ),
        )

        /**
         * Estado DISABLED (formulario inválido, botón inactivo)
         * Degradado gris
         */
        val Disabled = ButtonVisualState(
            backgroundColors = listOf(
                Color(0xFFBDBDBD),
                Color(0xFF9E9E9E),
            ),
        )
    }
}

/**
 * Parámetros del botón
 *
 * @param text Texto del botón
 * @param enabled Estado del botón (true = enabled, false = disabled)
 * @param enabledState Estado visual para enabled (customizable)
 * @param disabledState Estado visual para disabled (customizable)
 */
data class ButtonComponentParams(
    val text: String,
    val enabled: Boolean,
    val enabledState: ButtonVisualState = ButtonVisualState.Enabled,
    val disabledState: ButtonVisualState = ButtonVisualState.Disabled
)

/**
 * Componente Button con gradiente
 *
 * ✅ Maneja internamente los colores según el estado enabled/disabled
 * ✅ La screen solo pasa enabled = true/false
 * ✅ El componente decide qué gradiente mostrar
 * ✅ Sin if/else: usa estados visuales declarativos
 */
@Composable
fun ButtonComponent(
    modifier: Modifier = Modifier,
    params: ButtonComponentParams,
    onClick: () -> Unit,
) {
    // ═══════════════════════════════════════════════════════════════════
    // LÓGICA DECLARATIVA: Seleccionar el estado visual
    // ═══════════════════════════════════════════════════════════════════
    // ✅ Sin if/else: directamente obtenemos el estado visual correspondiente
    val visualState = if (params.enabled) params.enabledState else params.disabledState

    Button(
        onClick = onClick,
        enabled = params.enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            contentColor = visualState.textColor
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(colors = visualState.backgroundColors),
                    shape = RoundedCornerShape(50.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = params.text,
                color = visualState.textColor,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}