package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.DegradeBackground5
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen

data class CheckboxAndTextComponentParams(
    val text: String,
    val id: CheckboxAndTextComponentParamsId,
    val checked: Boolean,
    val linkText: String? = null,  // Texto opcional para link clickeable
    val enabledState: CheckboxVisualState = CheckboxVisualState.Enabled,
    val disabledState: CheckboxVisualState = CheckboxVisualState.Disabled,
    val endIcon: ImageVector? = null
)

enum class CheckboxAndTextComponentParamsId {
    ENABLE_FINGER_PRINT,
    ACCEPT_TERMS_AND_CONDITIONS
}

data class CheckboxVisualState(
    val backgroundColors: List<Color>,
    val textColor: Color = Color.Black
) {
    companion object {
        /**
         * Estado ENABLED (formulario válido, botón activo)
         * Degradado verde vibrante
         */
        val Enabled = CheckboxVisualState(
            backgroundColors = listOf(
                DarkGreen,
                LightGreen,
                DegradeBackground5
            ),
            textColor = DarkGreen,
        )

        /**
         * Estado DISABLED (formulario inválido, botón inactivo)
         * Degradado gris
         */
        val Disabled = CheckboxVisualState(
            backgroundColors = listOf(
                Color(0xFFBDBDBD),
                Color(0xFF9E9E9E),
            ),
            textColor = Color.Gray
        )
    }
}


@Composable
fun CheckboxAndTextComponent(
    modifier: Modifier = Modifier,
    params: CheckboxAndTextComponentParams,
    onClick: () -> Unit,
    onLinkClick: (() -> Unit)? = null  // Callback opcional para click en el link
) {
    val isChecked = params.checked
    val colors = if (isChecked) params.enabledState else params.disabledState
    val rowSize = 22.dp

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .then(
                // Solo hacer clickeable la row si NO hay linkText
                if (params.linkText == null) 
                    Modifier.clickable { onClick() }
                else 
                    Modifier
            )
            .padding(4.dp)
    ) {
        // Contenedor con degradado detrás del checkbox
        Box(
            modifier = Modifier
                .size(rowSize)
                .clip(RoundedCornerShape(4.dp))
                .then(
                    if (isChecked)
                        Modifier.background(Brush.linearGradient(colors.backgroundColors))
                    else
                        Modifier
                            .background(Color.Transparent)
                            .border(2.dp, Color.Gray, RoundedCornerShape(4.dp))
                ),
            contentAlignment = Alignment.Center
        ) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = { onClick() },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Transparent,
                    uncheckedColor = Color.Transparent,
                    checkmarkColor = if (isChecked) Color.White else Color.Transparent
                )
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Si hay linkText, mostrar texto principal + link clickeable
        if (params.linkText != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Texto principal
                Text(
                    text = params.text,
                    color = if (isChecked) DarkGreen else Color.Gray,
                    fontSize = 14.sp
                )
                
                // Texto del link clickeable
                Text(
                    text = params.linkText,
                    color = DarkGreen,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { 
                        onLinkClick?.invoke() 
                    }
                )
            }
        } else {
            // Texto simple sin link
            Text(
                text = params.text,
                color = colors.textColor
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        params.endIcon?.let {
            GradientIcon(
                imageVector = it,
                colors = colors.backgroundColors,
                modifier = Modifier.size(rowSize + 4.dp)
            )
        }

    }
}

@Composable
fun GradientIcon(
    imageVector: ImageVector,
    colors: List<Color>,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    Icon(
        imageVector = imageVector,
        contentDescription = contentDescription,
        modifier = modifier
            .graphicsLayer(alpha = 0.99f)
            .drawWithCache {
                val brush = Brush.linearGradient(colors)
                onDrawWithContent {
                    drawContent()
                    drawRect(
                        brush = brush,
                        blendMode = BlendMode.SrcAtop
                    )
                }
            },
        tint = Color.White
    )
}


@Preview
@Composable
fun CheckboxAndTextComponentPreview() {
    CheckboxAndTextComponent(
        params = CheckboxAndTextComponentParams(
            text = "recordar usuario",
            id = CheckboxAndTextComponentParamsId.ENABLE_FINGER_PRINT,
            checked = false,
            linkText = null,  // Sin link
            disabledState = CheckboxVisualState.Disabled,
        ),
        onClick = {

        }
    )
}