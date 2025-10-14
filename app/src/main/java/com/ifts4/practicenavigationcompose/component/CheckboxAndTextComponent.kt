package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.DegradeBackground5
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen

data class CheckboxAndTextComponentParams(
    val text: String,
    val id: CheckboxAndTextComponentParamsId,
    val checked: Boolean,
    val enabledState: CheckboxVisualState = CheckboxVisualState.Enabled,
    val disabledState: CheckboxVisualState = CheckboxVisualState.Disabled,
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
    onClick: () -> Unit
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val isChecked = params.checked
        val colors = if (isChecked) params.enabledState else params.disabledState

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .clickable { onClick() }
                .padding(8.dp)
        ) {

            // Contenedor con degradado detrás del checkbox
            Box(
                modifier = Modifier
                    .size(24.dp)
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

            Text(
                text = params.text,
                color = colors.textColor
            )
        }
    }
}

@Preview
@Composable
fun CheckboxAndTextComponentPreview() {
    CheckboxAndTextComponent(
        params = CheckboxAndTextComponentParams(
            "recordar usuario",
            CheckboxAndTextComponentParamsId.ENABLE_FINGER_PRINT,
            false,
            CheckboxVisualState.Disabled,
        ),
        onClick = {

        }
    )
}