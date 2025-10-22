package com.ifts4.practicenavigationcompose.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import com.ifts4.practicenavigationcompose.ui.theme.AppTitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.TitleGreenGradientBrush

/**
 * ═══════════════════════════════════════════════════════════════════════
 * TITLE COMPONENT - Título con gradiente verde
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * Componente reutilizable para títulos con gradiente
 * 
 * USO:
 * ```
 * TitleComponent(textId = R.string.app_title_name)
 * ```
 */
@Composable
fun TitleComponent(
    modifier: Modifier = Modifier,
    textId: Int,
    style: TextStyle = AppTitleStyle
) {
    Text(
        modifier = modifier,
        text = stringResource(textId),
        style = style.copy(brush = TitleGreenGradientBrush)  // ✅ Usa el parámetro style
    )
}