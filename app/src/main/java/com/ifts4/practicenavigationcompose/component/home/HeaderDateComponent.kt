package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp), // Altura estándar de header en Android
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.horizontalGradient(colors = ArrowVisualStateColor.Disabled.backgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.CalendarMonth,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.horizontalGradient(colors = ArrowVisualStateColor.Disabled.backgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.ArrowBackIosNew,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(18.dp)
            )
        }

        // Header de fecha central con icono
        DateHeaderWithIcon(
            day = 23,
            dayOfWeek = "Jueves",
            month = "Octubre",
            year = 2025,
            isToday = false,
            isYesterday = false,
            modifier = Modifier.weight(1f)
        )

        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.horizontalGradient(colors = arrowBackgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.ArrowForwardIos,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.horizontalGradient(colors = arrowBackgroundColors),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientIcon(
                imageVector = Icons.Default.Notifications,
                colors = arrowBackgroundColors,
                contentDescription = "",
                modifier = Modifier.size(18.dp)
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
 * Header de fecha con icono - Centrado dinámico
 * 
 * Muestra:
 * - "Hoy" o "Ayer" sin subtítulo (centrado verticalmente)
 * - Fecha completa con día de semana arriba y mes/año al lado del icono
 * 
 * @param day Día del mes (1-31)
 * @param dayOfWeek Día de la semana (ej: "Lunes", "Martes")
 * @param month Mes (ej: "Enero", "Febrero")
 * @param year Año (ej: 2025)
 * @param isToday Si es el día de hoy
 * @param isYesterday Si es ayer
 */
@Composable
fun DateHeaderWithIcon(
    day: Int,
    dayOfWeek: String,
    month: String,
    year: Int,
    isToday: Boolean = false,
    isYesterday: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // Icono del calendario a la IZQUIERDA
        CalendarDayIcon(
            day = day,
            modifier = Modifier.size(42.dp)
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        // Textos a la DERECHA del icono
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            // Para "Hoy" o "Ayer" - solo mostrar el texto
            if (isToday || isYesterday) {
                Text(
                    text = if (isToday) "Hoy" else "Ayer",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            } else {
                // Para fechas normales - Día arriba, mes+año abajo
                Text(
                    text = dayOfWeek,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "$month $year",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray
                )
            }
        }
    }
}

/**
 * Icono de calendario - VERSIÓN DINÁMICA Y RESPONSIVA
 * Header: Imagen ic_header_calendar_red
 * Cuerpo: Canvas blanco con esquinas redondeadas
 * Número: Text con efecto 3D - tamaño calculado proporcionalmente
 */
@Composable
fun CalendarDayIcon(
    day: Int,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        val iconSize = maxWidth
        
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
        // Tamaño dinámico calculado proporcionalmente al tamaño del icono
        val baseFontSize = iconSize.value * 0.55f // 55% del ancho para 1 dígito
        val fontSize = if (day < 10) baseFontSize.sp else (baseFontSize * 0.9f).sp
        val strokeWidth = iconSize.value * 0.09f // 9% del ancho
        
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
                fontSize = fontSize,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black,
                textAlign = TextAlign.Center,
                style = androidx.compose.ui.text.TextStyle(
                    drawStyle = androidx.compose.ui.graphics.drawscope.Stroke(
                        width = strokeWidth,
                        join = StrokeJoin.Round
                    )
                )
            )

            // Relleno con gradiente
            Text(
                text = day.toString(),
                fontSize = fontSize,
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
        CalendarDayIcon(day = 2, modifier = Modifier.size(42.dp))
        CalendarDayIcon(day = 15, modifier = Modifier.size(42.dp))
        CalendarDayIcon(day = 22, modifier = Modifier.size(42.dp))
        CalendarDayIcon(day = 31, modifier = Modifier.size(42.dp))
    }
}

@Preview(name = "Hoy", showBackground = true)
@Composable
fun DateHeaderTodayPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
    ) {
        DateHeaderWithIcon(
            day = 22,
            dayOfWeek = "Miércoles",
            month = "Octubre",
            year = 2025,
            isToday = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(name = "Ayer", showBackground = true)
@Composable
fun DateHeaderYesterdayPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
    ) {
        DateHeaderWithIcon(
            day = 21,
            dayOfWeek = "Martes",
            month = "Octubre",
            year = 2025,
            isYesterday = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(name = "Fecha Normal", showBackground = true)
@Composable
fun DateHeaderNormalPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
    ) {
        DateHeaderWithIcon(
            day = 15,
            dayOfWeek = "Jueves",
            month = "Octubre",
            year = 2025,
            isToday = false,
            isYesterday = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun HeaderDateComponentPreview(modifier: Modifier = Modifier) {
    HeaderDateComponent(disabledLastOne = false)
}
