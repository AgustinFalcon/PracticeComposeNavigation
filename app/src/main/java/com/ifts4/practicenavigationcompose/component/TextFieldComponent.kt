package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ifts4.practicenavigationcompose.ui.theme.AppSubtitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.DegradeBackground5
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen

/**
 * ═══════════════════════════════════════════════════════════════════════
 * MY SIMPLE TEXT FIELD - COMPONENTE REUTILIZABLE PARA LOGIN/REGISTER
 * ═══════════════════════════════════════════════════════════════════════
 *
 * ARQUITECTURA (3 capas):
 * 1. MySimpleTextFieldType  → Define QUÉ tipo es (USER, PASSWORD, EMAIL)
 * 2. MySimpleTextFieldState → Define CÓMO se ve (colores según estado)
 * 3. MySimpleTextFieldParams → Agrupa toda la configuración
 *
 * ESTADOS VISUALES:
 * - NORMAL:  Border degradado (DarkGreen → LightGreen → DegradeBackground5)
 * - FOCUSED: Border verde sólido (LightGreen)
 * - ERROR:   Border rojo sólido (Color.Red)
 *
 * OPTIMIZACIÓN:
 * - Solo 1 remember interno (interactionSource - necesario para detectar foco)
 * - El estado del campo (value, isError) lo maneja el ViewModel
 * - Sin recomposiciones innecesarias
 *
 * USO:
 * ```
 * MySimpleTextField(
 *     params = MySimpleTextFieldParams(
 *         value = userName,
 *         placeholder = "Email or username",
 *         type = MySimpleTextFieldType.USER,
 *         isError = isUserNameError
 *     ),
 *     onValueChange = { viewModel.updateUserName(it) }
 * )
 * ```
 */

// ═══════════════════════════════════════════════════════════════════════
// 1. TYPE - Define el TIPO de campo
// ═══════════════════════════════════════════════════════════════════════

/**
 * Tipo de TextField
 * Define el comportamiento y el icono del campo
 */
enum class MySimpleTextFieldType {
    USER,       // Usuario: icono Person
    PASSWORD,   // Contraseña: icono Lock + toggle visibilidad + mask
    EMAIL,      // Email: icono Email
    TEXT        // Texto genérico: icono Edit
}

/**
 * Obtiene el icono según el tipo de campo
 */
private fun MySimpleTextFieldType.getIcon(): ImageVector {
    return when (this) {
        MySimpleTextFieldType.USER -> Icons.Default.Person
        MySimpleTextFieldType.PASSWORD -> Icons.Default.Lock
        MySimpleTextFieldType.EMAIL -> Icons.Default.Email
        MySimpleTextFieldType.TEXT -> Icons.Default.Edit
    }
}

/**
 * Indica si el campo necesita trailing icon
 * Solo PASSWORD necesita el toggle de visibilidad
 */
private fun MySimpleTextFieldType.needsPasswordToggle(): Boolean {
    return this == MySimpleTextFieldType.PASSWORD
}

// ═══════════════════════════════════════════════════════════════════════
// 2. STATE - Define CÓMO SE VE (colores)
// ═══════════════════════════════════════════════════════════════════════

/**
 * Estado visual del TextField
 * Define los colores que se usan en cada estado
 *
 * NOTA: borderColors es una lista porque puede ser:
 * - Degradado (3 colores): [DarkGreen, LightGreen, DegradeBackground5]
 * - Sólido (1 color repetido): [LightGreen, LightGreen, LightGreen]
 */
data class MySimpleTextFieldState(
    val borderColors: List<Color>,    // Lista de colores para degradado o sólido
    val iconColor: Color,
    val textColor: Color,
    val placeholderColor: Color,
    val cursorColor: Color
) {
    companion object {
        /**
         * Estado NORMAL (sin foco, sin error)
         * Border: Degradado de 3 colores
         */
        val Normal = MySimpleTextFieldState(
            borderColors = listOf(DarkGreen, LightGreen, DegradeBackground5),  // Degradado
            iconColor = DarkGreen,
            textColor = Color.Black,
            placeholderColor = DarkGreen.copy(alpha = 0.6f),
            cursorColor = DarkGreen
        )

        /**
         * Estado FOCUSED (usuario está escribiendo)
         * Border: Verde sólido
         */
        val Focused = MySimpleTextFieldState(
            borderColors = listOf(LightGreen, LightGreen, LightGreen),  // Verde sólido
            iconColor = LightGreen,
            textColor = Color.Black,
            placeholderColor = LightGreen.copy(alpha = 0.7f),
            cursorColor = LightGreen
        )

        /**
         * Estado ERROR (validación falló)
         * Border: Rojo sólido
         */
        val Error = MySimpleTextFieldState(
            borderColors = listOf(Color.Red, Color.Red, Color.Red),  // Rojo sólido
            iconColor = Color.Red,
            textColor = Color.Black,
            placeholderColor = Color.Red.copy(alpha = 0.7f),
            cursorColor = Color.Red
        )
    }
}

// ═══════════════════════════════════════════════════════════════════════
// 3. PARAMS - Configuración del TextField
// ═══════════════════════════════════════════════════════════════════════

/**
 * Parámetros de configuración
 * Agrupa TODA la información que necesita el TextField
 *
 * ESTE OBJETO SE CREA EN LA SCREEN, NO EN EL COMPONENTE
 * El ViewModel maneja value e isError, la Screen los pasa aquí
 */
data class TextFieldComponentParams(
    val value: String,                    // Texto actual (del ViewModel)
    val placeholder: String,              // Texto de ayuda
    val type: MySimpleTextFieldType,      // Tipo de campo (USER/PASSWORD/EMAIL/TEXT)
    val isError: Boolean = false          // ¿Tiene error? (del ViewModel)
)

// ═══════════════════════════════════════════════════════════════════════
// 4. COMPONENTE - El TextField
// ═══════════════════════════════════════════════════════════════════════

/**
 * TextField reutilizable y dinámico
 *
 * RESPONSABILIDADES:
 * - Renderizar el campo según el tipo
 * - Detectar foco del usuario
 * - Animar transiciones de color
 * - Manejar visibilidad de password
 *
 * NO ES RESPONSABILIDAD DEL COMPONENTE:
 * - Validar datos (lo hace el ViewModel)
 * - Mantener el estado del texto (lo hace el ViewModel)
 * - Decidir si hay error (lo hace el ViewModel)
 *
 * @param params Configuración del campo (value, placeholder, type, isError)
 * @param onValueChange Callback cuando el texto cambia (se envía al ViewModel)
 * @param modifier Modificador de Compose
 */
@Composable
fun TextFieldComponent(
    params: TextFieldComponentParams,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // ───────────────────────────────────────────────────────────────────
    // PASO 1: Detectar si el campo tiene FOCO
    // ───────────────────────────────────────────────────────────────────
    // IMPORTANTE: Este es el ÚNICO remember necesario en el componente
    // Se usa para detectar cuando el usuario toca/sale del campo
    // No causa recomposiciones innecesarias porque solo cambia en interacción
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    // ───────────────────────────────────────────────────────────────────
    // PASO 2: Manejar visibilidad de PASSWORD (solo si type = PASSWORD)
    // ───────────────────────────────────────────────────────────────────
    // IMPORTANTE: Este remember es LOCAL al componente porque:
    // 1. La visibilidad del password NO es estado del ViewModel
    // 2. No afecta la lógica de negocio
    // 3. Es solo UI (mostrar ••• o texto)
    var isPasswordVisible by remember { mutableStateOf(false) }

    // ───────────────────────────────────────────────────────────────────
    // PASO 3: Determinar el ESTADO VISUAL según la situación
    // ───────────────────────────────────────────────────────────────────
    // Prioridad: Error > Focused > Normal
    // El estado visual determina los colores que se van a usar
    val visualState = when {
        params.isError -> MySimpleTextFieldState.Error    // Error tiene prioridad
        isFocused -> MySimpleTextFieldState.Focused       // Si tiene foco
        else -> MySimpleTextFieldState.Normal             // Estado por defecto
    }

    // ───────────────────────────────────────────────────────────────────
    // PASO 4: Obtener el ICONO según el tipo
    // ───────────────────────────────────────────────────────────────────
    val leadingIcon = params.type.getIcon()

    // ───────────────────────────────────────────────────────────────────
    // PASO 5: Configurar VISUAL TRANSFORMATION (para passwords)
    // ───────────────────────────────────────────────────────────────────
    // Si es password y NO está visible → mostrar •••
    // Si es password y SÍ está visible → mostrar texto normal
    // Si NO es password → mostrar texto normal
    val visualTransformation =
        if (params.type == MySimpleTextFieldType.PASSWORD && !isPasswordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        }

    // ───────────────────────────────────────────────────────────────────
    // PASO 6: RENDERIZAR el TextField
    // ───────────────────────────────────────────────────────────────────
    BasicTextField(
        value = params.value,
        onValueChange = { onValueChange(it) },
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(
                width = 2.dp,
                // ✅ DEGRADADO o COLOR SÓLIDO según el estado
                brush = Brush.horizontalGradient(colors = visualState.borderColors),
                shape = RoundedCornerShape(50.dp)
            )
            .padding(horizontal = 16.dp, vertical = 16.dp),
        interactionSource = interactionSource, // Foco
        cursorBrush = SolidColor(visualState.cursorColor),
        singleLine = true,
        visualTransformation = visualTransformation, // Password ...
        decorationBox = { innerTextField ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // ═══════════════════════════════════════════════════
                // LEADING ICON (icono izquierdo)
                // ═══════════════════════════════════════════════════
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = "",
                    tint = visualState.iconColor,
                )

                Spacer(Modifier.width(12.dp))

                // ═══════════════════════════════════════════════════
                // CAMPO DE TEXTO con PLACEHOLDER
                // ═══════════════════════════════════════════════════
                Box(modifier = Modifier.weight(1f)) {
                    // Mostrar placeholder solo si está vacío
                    if (params.value.isEmpty()) {
                        Text(
                            text = params.placeholder,
                            color = visualState.placeholderColor,
                            style = AppSubtitleStyle
                        )
                    }
                    innerTextField()
                }

                // ═══════════════════════════════════════════════════
                // TRAILING ICON (solo para PASSWORD)
                // ═══════════════════════════════════════════════════
                if (params.type.needsPasswordToggle()) {
                    Spacer(Modifier.width(12.dp))
                    // ✅ Icon clickeable sin padding extra (mismo tamaño que leading)
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (isPasswordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                        tint = visualState.iconColor,
                        modifier = Modifier
                            .clickable { isPasswordVisible = !isPasswordVisible }
                    )
                }
            }
        }
    )
}

// ═══════════════════════════════════════════════════════════════════════
// PREVIEWS - Todos los casos de uso
// ═══════════════════════════════════════════════════════════════════════

/**
 * Preview completo con TODOS los casos de uso
 */
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun TextFieldComponentAllCasesPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("═══ USER FIELD ═══", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
        
        // 1. USER - Normal (vacío)
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "",
                placeholder = "Email or username",
                type = MySimpleTextFieldType.USER,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 2. USER - Con texto
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "agustin",
                placeholder = "Email or username",
                type = MySimpleTextFieldType.USER,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 3. USER - Con error
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "invalid",
                placeholder = "Email or username",
                type = MySimpleTextFieldType.USER,
                isError = true
            ),
            onValueChange = {}
        )
        
        Spacer(Modifier.height(8.dp))
        Text("═══ PASSWORD FIELD ═══", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
        
        // 4. PASSWORD - Normal (vacío)
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "",
                placeholder = "Password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 5. PASSWORD - Con texto (masked)
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "1234",
                placeholder = "Password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 6. PASSWORD - Con error
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "12",
                placeholder = "Password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = true
            ),
            onValueChange = {}
        )
        
        Spacer(Modifier.height(8.dp))
        Text("═══ EMAIL FIELD ═══", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
        
        // 7. EMAIL - Normal
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "",
                placeholder = "Email",
                type = MySimpleTextFieldType.EMAIL,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 8. EMAIL - Con texto válido
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "agustin@gmail.com",
                placeholder = "Email",
                type = MySimpleTextFieldType.EMAIL,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 9. EMAIL - Con error
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "invalid-email",
                placeholder = "Email",
                type = MySimpleTextFieldType.EMAIL,
                isError = true
            ),
            onValueChange = {}
        )
        
        Spacer(Modifier.height(8.dp))
        Text("═══ TEXT FIELD ═══", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
        
        // 10. TEXT - Normal
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "",
                placeholder = "Full Name",
                type = MySimpleTextFieldType.TEXT,
                isError = false
            ),
            onValueChange = {}
        )
        
        // 11. TEXT - Con texto
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = "Agustin González",
                placeholder = "Full Name",
                type = MySimpleTextFieldType.TEXT,
                isError = false
            ),
            onValueChange = {}
        )
    }
}
