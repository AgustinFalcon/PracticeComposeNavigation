package com.ifts4.practicenavigationcompose.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.ui.theme.GreenSelected

data class BottomNavItemModel(
    val label: String,
    val icon: ImageVector,
    val option: BottomMenuOption,
    val contentDescription: String
)

enum class BottomMenuOption {
    EXERCISES,
    HOME,
    FOOD,
    SETTINGS,
    MODAL_OPTIONS
}

/**
 * PASO 2: Componente principal con UN SOLO callback
 *
 * Similar al OnItemClickListener de RecyclerView:
 * - Recibe QUÉ item se clickeó (el BottomMenuOption)
 * - El padre decide qué hacer con esa información
 *
 * @param modifier Modificador del componente
 * @param items Lista de items a mostrar (máximo 2, se excluye el botón central)
 * @param selectedOption Opción actualmente seleccionada (viene del ViewModel)
 * @param isMenuOpen Si el modal está abierto (viene del ViewModel)
 * @param centralButtonSize Tamaño del botón flotante central (dinámico)
 * @param centralButtonPadding Padding adicional alrededor del botón central
 * @param onItemClick UN SOLO callback que recibe qué opción se clickeó
 * @param onCentralButtonClick Callback cuando se presiona el botón central (+)
 */
@Composable
fun BottomNavigationComponent(
    modifier: Modifier = Modifier,
    items: List<BottomNavItemModel>,
    selectedOption: BottomMenuOption = BottomMenuOption.HOME,
    isMenuOpen: Boolean = false,
    centralButtonSize: Dp = 56.dp,  // 🔧 Tamaño del FAB parametrizado
    centralButtonPadding: Dp = 20.dp,  // 🔧 Padding adicional
    onItemClick: (BottomMenuOption) -> Unit = {},
    onCentralButtonClick: () -> Unit = {}
) {
    // Animacion: Rotación de 0° a 45° (+ se convierte en X)
    val rotationAngle by animateFloatAsState(
        targetValue = if (isMenuOpen) 45f else 0f,
        animationSpec = tween(durationMillis = 300),
        label = "rotation_animation",
    )
    
    // 📐 Cálculo dinámico del espacio para el botón central
    val centralButtonSpace = centralButtonSize + (centralButtonPadding * 2)
    
    // 📊 Dividir items: mitad izquierda y mitad derecha
    val middlePoint = items.size / 2
    val leftItems = items.take(middlePoint)
    val rightItems = items.drop(middlePoint)


    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        // Menu
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp),
            color = Color.White,
            tonalElevation = 16.dp,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // 📦 GRUPO IZQUIERDO - Ocupa la mitad del espacio disponible
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.SpaceBetween,  // ✅ Más limpio y simple
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    leftItems.forEach { item ->  // ✅ Sin forEachIndexed ni Spacers
                        BottomNavigationItem(
                            item = item,
                            isSelected = selectedOption == item.option,
                            onItemClick = {
                                onItemClick(item.option)
                            }
                        )
                    }
                }

                // 📍 ESPACIO CENTRAL - Tamaño fijo para el botón flotante
                Spacer(modifier = Modifier.width(centralButtonSpace))

                // 📦 GRUPO DERECHO - Ocupa la otra mitad del espacio disponible
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.SpaceBetween,  // ✅ Más limpio y simple
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    rightItems.forEach { item ->  // ✅ Sin forEachIndexed ni Spacers
                        BottomNavigationItem(
                            item = item,
                            isSelected = selectedOption == item.option,
                            onItemClick = {
                                onItemClick(item.option)
                            }
                        )
                    }
                }
            }
        }

        // Add Task - Botón flotante central
        FloatingActionButton(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-20).dp)
                .size(centralButtonSize),  // ✅ Tamaño dinámico
            containerColor = if (isMenuOpen) Color.Black else GreenSelected,
            contentColor = Color.White,
            shape = RoundedCornerShape(50),
            onClick = {
                onCentralButtonClick()
            },
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Menú principal",
                modifier = Modifier
                    .size(centralButtonSize * 0.57f)  // ✅ Icono proporcional (57% del botón)
                    .rotate(rotationAngle)
            )
        }
    }
}

@Composable
fun BottomNavigationItem(
    item: BottomNavItemModel,
    isSelected: Boolean,
    onItemClick: () -> Unit,
    iconSize: androidx.compose.ui.unit.Dp = 24.dp,  // 🔧 Tamaño del icono parametrizado
    textSize: androidx.compose.ui.unit.TextUnit = 12.sp,  // 🔧 Tamaño del texto parametrizado
    indicatorHeightFraction: Float = 0.12f  // 🔧 Altura del indicador como fracción
) {
    // 🎨 Color según el estado
    val tintColor = if (isSelected) GreenSelected else Color(0xFF2C2C2C)

    Column(
        modifier = Modifier
            .clickable(onClick = onItemClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 📊 Barra indicadora DINÁMICA
        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(iconSize)  // ✅ Ancho = tamaño del icono (dinámico)
                    .height(iconSize * indicatorHeightFraction)  // ✅ Altura proporcional
                    .background(
                        color = GreenSelected,
                        shape = RoundedCornerShape(iconSize * 0.08f)  // ✅ Bordes proporcionales
                    )
            )
            Spacer(Modifier.height(4.dp))
        }

        Icon(
            modifier = Modifier.size(iconSize),
            imageVector = item.icon,
            contentDescription = item.contentDescription,
            tint = tintColor,
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = item.label,
            color = tintColor,
            fontSize = textSize
        )
    }
}


@Preview(showBackground = true)
@Composable
fun BottomNavigationComponentPreview() {
    val sampleItems = listOf(
        BottomNavItemModel(
            label = "Tareas",
            icon = Icons.Default.Home,
            option = BottomMenuOption.HOME,
            contentDescription = "Ir a tareas"
        ),
        BottomNavItemModel(
            label = "Ejercicios",
            icon = Icons.Default.DirectionsRun,
            option = BottomMenuOption.EXERCISES,
            contentDescription = "Ir a ejercicios"
        ),
        BottomNavItemModel(
            label = "Comida",
            icon = Icons.Default.Fastfood,
            option = BottomMenuOption.FOOD,
            contentDescription = "Ir a comida"
        )
    )

    BottomNavigationComponent(
        items = sampleItems,
        selectedOption = BottomMenuOption.HOME,  // ✅ Estado inicial
        isMenuOpen = false,  // ✅ Modal cerrado al inicio
        onItemClick = { option ->
            println("Se clickeó: $option")
        },
        onCentralButtonClick = {
            println("Botón central clickeado")
        }
    )
}
