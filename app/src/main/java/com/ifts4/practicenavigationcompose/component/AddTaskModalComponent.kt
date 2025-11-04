package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.RunCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


/**
 * Modal para agregar tareas/registros
 * Muestra un grid 2x3 de opciones circulares
 *
 * ✅ DISEÑO CENTRADO (como en Lifesum)
 * - Aparece SOBRE la pantalla actual (no desde abajo)
 * - Fondo semi-transparente
 * - Se cierra al tocar fuera
 * - Modal centrado en la pantalla
 */
@Composable
fun AddTaskModalComponent(
    modifier: Modifier = Modifier,
    isVisible: Boolean,
    onDismiss: () -> Unit
) {
    if (isVisible) {
        // Fondo semi-transparente que cubre toda la pantalla
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f))  // Fondo oscuro semi-transparente
                .clickable(onClick = onDismiss),  // Cerrar al tocar fuera
            contentAlignment = Alignment.Center  // Centrar el contenido
        ) {
            // Contenedor del modal con el MISMO COLOR que el fondo
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.9f)  // 90% del ancho de la pantalla
                    .padding(bottom = 100.dp)  // ✅ MÁS padding para no pisar el FloatingActionButton
                    .clip(RoundedCornerShape(24.dp))  // Esquinas redondeadas
                    .background(Color.Black.copy(alpha = 0.7f))  // ✅ MISMO COLOR que el fondo exterior
                    .clickable(onClick = {}),  // Evitar que el clic en el contenido cierre el modal
            ) {
                // Contenido del modal con padding
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    // ========== HEADER EN CARD NEGRA ==========
                    // ✅ CARD NEGRA más oscura que el fondo gris
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.Black)  // ✅ NEGRO puro para contraste
                            .padding(vertical = 12.dp, horizontal = 16.dp)
                    ) {
                        Text(
                            text = "Hoy, 31 de octubre de 2025",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // ========== GRID 2x3 ==========
                    // PRIMERA FILA (3 items)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly  // ← Distribuye uniformemente
                    ) {
                        CircularOption(
                            label = "Rutina",
                            icon = Icons.Default.DirectionsRun,
                            color = Color(0xFF4CAF50)  // Verde
                        )
                        CircularOption(
                            label = "Alimentación",
                            icon = Icons.Default.Fastfood,
                            color = Color(0xFF2196F3)  // Azul
                        )
                        CircularOption(
                            label = "Peso",
                            icon = Icons.Default.MonitorWeight,
                            color = Color(0xFFF44336)  // Rojo
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))  // ✅ Menos espacio entre filas

                    // SEGUNDA FILA (3 items)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        CircularOption(
                            label = "Suplementos",
                            icon = Icons.Default.Cookie,
                            color = Color(0xFFFFEB3B)  // Amarillo
                        )
                        CircularOption(
                            label = "Actividad",
                            icon = Icons.Default.RunCircle,
                            color = Color(0xFFE91E63)  // Rosa/Magenta
                        )
                        CircularOption(
                            label = "Otros",
                            icon = Icons.Default.DirectionsRun,
                            color = Color(0xFF9C27B0)  // Morado
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))  // ✅ Menos espacio antes de la lista

                    // ========== LISTA DE ACCIONES RÁPIDAS ==========
                    QuickActionsList()
                }
            }
        }
    }
}

/**
 * Item circular individual: Círculo de color + icono + texto debajo
 *
 * ESTRUCTURA:
 * Column {           ← Apila verticalmente
 *     Box {          ← Círculo
 *         Icon       ← Icono centrado
 *     }
 *     Text           ← Texto abajo
 * }
 */
@Composable
private fun CircularOption(
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,  // ← Centra todo horizontalmente
        modifier = modifier
    ) {
        // Círculo de color con icono
        Box(
            modifier = Modifier
                .size(60.dp)              // ✅ MÁS CHICO (antes 72.dp)
                .clip(CircleShape)        // ← ESTO lo convierte en círculo
                .background(color),
            contentAlignment = Alignment.Center  // ← Centra el icono dentro del círculo
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,       // ← Icono blanco
                modifier = Modifier.size(30.dp)  // ✅ Icono más chico (antes 36.dp)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))  // ← Espacio reducido

        // Texto debajo del círculo
        Text(
            text = label,
            fontSize = 13.sp,  // ✅ Texto más chico
            color = Color.White,  // ✅ BLANCO para verse sobre fondo oscuro
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Lista de acciones rápidas
 * Similar a la imagen de Lifesum (Resumen diario, Desayuno, etc.)
 */
@Composable
private fun QuickActionsList() {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Items de acciones rápidas
        QuickActionItem(
            icon = "☀️",
            label = "Resumen diario",
            backgroundColor = Color(0xFFE8F5E9)  // Verde claro
        )

        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍞",
            label = "Desayuno",
            backgroundColor = Color(0xFFFFF3E0)  // Naranja claro
        )

        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍲",
            label = "Almuerzo",
            backgroundColor = Color(0xFFE3F2FD)  // Azul claro
        )

        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍽️",
            label = "Cena",
            backgroundColor = Color(0xFFF3E5F5)  // Morado claro
        )

        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍎",
            label = "Bocadillo",
            backgroundColor = Color(0xFFFCE4EC)  // Rosa claro
        )
    }
}

/**
 * Item individual de acción rápida
 * Fila con emoji + texto
 */
@Composable
private fun QuickActionItem(
    icon: String,
    label: String,
    backgroundColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(12.dp))
            .clickable { /* TODO: Acción al hacer clic */ }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Emoji o icono
        Text(
            text = icon,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Texto
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}