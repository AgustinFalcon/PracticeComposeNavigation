package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.R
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

        // Ícono del calendario del día actual
        CalendarDayIcon(day = 22, modifier = Modifier.size(52.dp))
        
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
 * Icono de calendario - VERSIÓN LIMPIA Y SIMPLE
 * Header: Imagen ic_header_calendar_red
 * Cuerpo: Canvas blanco con esquinas redondeadas
 * Número: Text con efecto 3D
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
        // HEADER: Imagen con anillos (38% superior)
        Image(
            painter = painterResource(id = R.drawable.ic_header_calendar_red),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.38f)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.FillBounds
        )

        // CUERPO BLANCO: Recto arriba, redondeado abajo
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val radius = width * 0.22f
            val bodyTop = height * 0.38f
            val border = width * 0.04f
            
            // ===== RELLENO BLANCO =====
            // Parte superior recta
            drawRect(
                color = Color(0xFFF5F5F5),
                topLeft = Offset(0f, bodyTop),
                size = Size(width, height - bodyTop - radius)
            )
            // Parte inferior redondeada
            drawRoundRect(
                color = Color(0xFFF5F5F5),
                topLeft = Offset(0f, height - radius * 2f),
                size = Size(width, radius * 2f),
                cornerRadius = CornerRadius(radius, radius)
            )
            
            // ===== BORDES LATERALES RECTOS (sin borde superior) =====
            val roundedStartY = height - radius * 2f
            
            // Borde izquierdo recto
            drawRect(
                color = Color.Black,
                topLeft = Offset(0f, bodyTop),
                size = Size(border, roundedStartY - bodyTop)
            )
            
            // Borde derecho recto
            drawRect(
                color = Color.Black,
                topLeft = Offset(width - border, bodyTop),
                size = Size(border, roundedStartY - bodyTop)
            )
            
            // ===== PARTE INFERIOR REDONDEADA CON PATH (solo abajo y esquinas) =====
            val bottomPath = Path().apply {
                // Empezamos desde donde termina el borde izquierdo recto
                moveTo(border / 2f, roundedStartY)
                // Bajamos por el lado izquierdo hasta donde empieza la curva
                lineTo(border / 2f, height - radius)
                // Curva inferior izquierda
                quadraticTo(
                    border / 2f, height - border / 2f,
                    radius, height - border / 2f
                )
                // Línea inferior recta
                lineTo(width - radius, height - border / 2f)
                // Curva inferior derecha
                quadraticTo(
                    width - border / 2f, height - border / 2f,
                    width - border / 2f, height - radius
                )
                // Subimos por el lado derecho
                lineTo(width - border / 2f, roundedStartY)
            }
            
            drawPath(
                path = bottomPath,
                color = Color.Black,
                style = Stroke(width = border, join = StrokeJoin.Round)
            )
        }


        // NÚMERO: Centrado en el área blanca (62% inferior)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.62f)
                .align(Alignment.BottomCenter),
            contentAlignment = Alignment.Center
        ) {
            // Borde negro
            Text(
                text = day.toString(),
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black,
                textAlign = TextAlign.Center,
                style = androidx.compose.ui.text.TextStyle(
                    drawStyle = androidx.compose.ui.graphics.drawscope.Stroke(
                        width = 6.5f,
                        join = StrokeJoin.Round
                    )
                )
            )

            // Relleno con gradiente
            Text(
                text = day.toString(),
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                style = androidx.compose.ui.text.TextStyle(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF6A6A6A),
                            Color(0xFF4A4A4A),
                            Color(0xFF3A3A3A)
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
