package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Crop32
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke as DrawScopeStroke
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.DegradeBackground5
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen


@Composable
fun HeaderDateComponent(modifier: Modifier = Modifier, disabledLastOne: Boolean) {
    val arrowBackgroundColors = if (disabledLastOne) ArrowVisualStateColor.Disabled.backgroundColors else ArrowVisualStateColor.Enabled.backgroundColors

    Row {
        Box(
            modifier = Modifier
                .padding(8.dp) // padding externo - margin
                .border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(colors = ArrowVisualStateColor.Disabled.backgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(6.dp), // padding interno reducido
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.CalendarMonth,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(20.dp) // tamaño mayor para el calendario
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .padding(8.dp)
                .border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(colors = ArrowVisualStateColor.Disabled.backgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.ArrowBackIosNew,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(16.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f)) // Empuja el siguiente elemento al final

        Box(
            modifier = Modifier
                .padding(8.dp)
                .border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(colors = arrowBackgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.ArrowForwardIos,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(16.dp)
            )
        }

        Box(
            modifier = Modifier
                .padding(8.dp)
                .border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(colors = arrowBackgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.Notifications,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * Estado visual del botón
 * Encapsula los colores según el estado enabled/disabled
 */
data class ArrowVisualStateColor(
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
 * Icono de calendario estilo Material con día del mes
 * Replica exactamente el diseño de los iconos de calendario estándar
 * 
 * @param day Día del mes (1-31)
 * @param modifier Modificador para personalizar tamaño y comportamiento
 */
@Composable
fun CalendarDayIcon(
    day: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(72.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(72.dp)) {
            val width = size.width
            val height = size.height
            val cornerRadius = width * 0.20f
            
            // Los anillos sobresalen arriba
            val ringOverhang = height * 0.06f
            val calendarTop = ringOverhang
            val calendarHeight = height - ringOverhang
            
            // === ANILLOS (un poquito más grandes, con hueco blanco) ===
            val ringWidth = width * 0.14f  // Un poquito más grandes
            val ringHeight = ringOverhang + calendarHeight * 0.22f
            val ringRadius = ringWidth / 2f
            
            listOf(width * 0.25f, width * 0.50f, width * 0.75f).forEach { centerX ->
                // Borde blanco/gris claro
                drawRoundRect(
                    color = Color(0xFFD8D8D8),
                    topLeft = Offset(centerX - ringWidth / 2f - 3f, 0f),
                    size = Size(ringWidth + 6f, ringHeight + 2.5f),
                    cornerRadius = CornerRadius(ringRadius + 3f, ringRadius + 3f)
                )
                
                // Anillo negro
                drawRoundRect(
                    color = Color.Black,
                    topLeft = Offset(centerX - ringWidth / 2f, 0f),
                    size = Size(ringWidth, ringHeight),
                    cornerRadius = CornerRadius(ringRadius, ringRadius)
                )
                
                // Hueco interior blanco (restaurado)
                drawRoundRect(
                    color = Color(0xFFE0E0E0),
                    topLeft = Offset(centerX - ringWidth * 0.28f, ringWidth * 0.2f),
                    size = Size(ringWidth * 0.56f, ringHeight - ringWidth * 0.38f),
                    cornerRadius = CornerRadius(ringRadius * 0.56f, ringRadius * 0.56f)
                )
                
                // Borde negro alrededor del anillo
                drawRoundRect(
                    color = Color.Black,
                    topLeft = Offset(centerX - ringWidth / 2f, 0f),
                    size = Size(ringWidth, ringHeight),
                    cornerRadius = CornerRadius(ringRadius, ringRadius),
                    style = Stroke(width = 1.5f)
                )
            }
            
            // === SIN SOMBREADO INFERIOR ===
            // Removido completamente
            
            // === CUERPO GRIS CLARO ===
            drawRoundRect(
                color = Color(0xFFEDEDED),
                topLeft = Offset(0f, calendarTop),
                size = Size(width, height - calendarTop),  // Hasta el final
                cornerRadius = CornerRadius(cornerRadius, cornerRadius)
            )
            
            // === HEADER ROJO con borde negro ===
            val headerHeight = calendarHeight * 0.29f
            val whiteAreaHeight = calendarHeight - headerHeight  // Dinámico
            
            drawRoundRect(
                color = Color(0xFFFF0000),
                topLeft = Offset(0f, calendarTop),
                size = Size(width, headerHeight),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius)
            )
            
            // Borde negro del header rojo (solo arriba y lados)
            drawRoundRect(
                color = Color.Black,
                topLeft = Offset(0f, calendarTop),
                size = Size(width, headerHeight),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius),
                style = Stroke(width = 2f)
            )
            
            // Línea negra GRUESA de separación
            drawRect(
                color = Color.Black,
                topLeft = Offset(0f, calendarTop + headerHeight - 1f),
                size = Size(width, 3f)
            )
            
            // === BORDE NEGRO GRUESO ALREDEDOR DE TODO ===
            drawRoundRect(
                color = Color.Black,
                topLeft = Offset(0f, calendarTop),
                size = Size(width, height - calendarTop),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius),
                style = Stroke(width = 3.5f)
            )
        }
        
        // === BOX DE LA PARTE BLANCA (dinámico) ===
        // Calcula altura dinámicamente: 
        // ringOverhang = 6%, headerHeight = 29% del resto
        // whiteArea = 100% - 6% - (29% de 94%) = ~71% del total
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.71f)  // Dinámico: ocupa el 71% inferior
                .align(Alignment.BottomCenter),
            contentAlignment = Alignment.Center
        ) {
            // Sombra sutil
            Text(
                text = day.toString(),
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                color = Color.Black.copy(alpha = 0.12f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(start = 2.dp, top = 2.dp)
            )
            
            // Stroke negro
            Text(
                text = day.toString(),
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                color = Color.Black,
                textAlign = TextAlign.Center,
                style = androidx.compose.ui.text.TextStyle(
                    drawStyle = DrawScopeStroke(
                        width = 5f,
                        miter = 1f,
                        join = StrokeJoin.Round
                    )
                )
            )
            
            // Relleno con degradado vertical (oscuro arriba, claro abajo)
            Text(
                text = day.toString(),
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center,
                style = androidx.compose.ui.text.TextStyle(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF484848),  // Gris oscuro arriba
                            Color(0xFF5C5C5C),  // Gris medio
                            Color(0xFF6E6E6E)   // Gris claro abajo
                        )
                    )
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalendarDayIconPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
    ) {
        CalendarDayIcon(day = 2)
        CalendarDayIcon(day = 15)
        CalendarDayIcon(day = 22)
        CalendarDayIcon(day = 31)
    }
}

@Preview
@Composable
fun HeaderDateComponentPreview(modifier: Modifier = Modifier) {
    HeaderDateComponent(disabledLastOne = false)
}
