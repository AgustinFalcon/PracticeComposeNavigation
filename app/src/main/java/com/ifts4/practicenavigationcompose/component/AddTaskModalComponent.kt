package com.ifts4.practicenavigationcompose.component

import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun AddTaskModalComponent(
    modifier: Modifier = Modifier,
    isVisible: Boolean,
    onDismiss: () -> Unit
) {
    // Anima la escala (0→1 al abrir, 1→0 al cerrar)
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 300, easing = EaseOutCubic),
        label = "modal_scale"
    )

    // Anima la transparencia
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 300),
        label = "modal_alpha"
    )

    // Mostrar mientras se anima (permite ver cierre completo)
    if (isVisible || scale > 0) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f * alpha))
                .clickable(onClick = onDismiss),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(bottom = 60.dp)
                    .scale(scale)
                    .alpha(alpha)
                    .clickable(onClick = {})
                    .padding(20.dp)
            ) {
                // Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Black)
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

                // Grid 2x3 - Primera fila
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CircularOption(
                        label = "Rutina",
                        icon = Icons.Default.DirectionsRun,
                        color = Color(0xFF4CAF50)
                    )
                    CircularOption(
                        label = "Alimentación",
                        icon = Icons.Default.Fastfood,
                        color = Color(0xFF2196F3)
                    )
                    CircularOption(
                        label = "Peso",
                        icon = Icons.Default.MonitorWeight,
                        color = Color(0xFFF44336)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Grid 2x3 - Segunda fila
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CircularOption(
                        label = "Suplementos",
                        icon = Icons.Default.Cookie,
                        color = Color(0xFFFFEB3B)
                    )
                    CircularOption(
                        label = "Actividad",
                        icon = Icons.Default.RunCircle,
                        color = Color(0xFFE91E63)
                    )
                    CircularOption(
                        label = "Otros",
                        icon = Icons.Default.DirectionsRun,
                        color = Color(0xFF9C27B0)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                QuickActionsList()
            }
        }
    }
}

@Composable
private fun CircularOption(
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            fontSize = 13.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun QuickActionsList() {
    Column(modifier = Modifier.fillMaxWidth()) {
        QuickActionItem(
            icon = "☀️",
            label = "Resumen diario",
            backgroundColor = Color(0xFFE8F5E9)
        )
        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍞",
            label = "Desayuno",
            backgroundColor = Color(0xFFFFF3E0)
        )
        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍲",
            label = "Almuerzo",
            backgroundColor = Color(0xFFE3F2FD)
        )
        Spacer(modifier = Modifier.height(8.dp))

        QuickActionItem(
            icon = "🍽️",
            label = "Cena",
            backgroundColor = Color(0xFFF3E5F5)
        )
    }
}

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
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 24.sp)
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}