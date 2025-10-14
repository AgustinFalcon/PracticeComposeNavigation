package com.ifts4.practicenavigationcompose.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ifts4.practicenavigationcompose.R
import com.ifts4.practicenavigationcompose.component.ButtonComponent
import com.ifts4.practicenavigationcompose.component.ButtonComponentParams
import com.ifts4.practicenavigationcompose.component.CheckboxAndTextComponent
import com.ifts4.practicenavigationcompose.component.CheckboxAndTextComponentParams
import com.ifts4.practicenavigationcompose.component.CheckboxAndTextComponentParamsId
import com.ifts4.practicenavigationcompose.component.CheckboxVisualState
import com.ifts4.practicenavigationcompose.component.MySimpleTextFieldType
import com.ifts4.practicenavigationcompose.component.TextFieldComponent
import com.ifts4.practicenavigationcompose.component.TextFieldComponentParams
import com.ifts4.practicenavigationcompose.component.TitleComponent
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiAction
import com.ifts4.practicenavigationcompose.screen.login.model.LoginUiState
import com.ifts4.practicenavigationcompose.ui.theme.*

/**
 * ===== GUÍA PARA IMPLEMENTAR LOGIN SCREEN =====
 *
 * PASOS A SEGUIR:
 *
 * 1. Completa LoginContent con un Column
 * 2. Agrega LoginHeader (logo + título "GoodLife")
 * 3. Agrega LoginForm (email TextField + password TextField)
 * 4. Agrega LoginButton (botón turquesa "Login")
 * 5. Agrega SocialLoginSection (separador OR + botones G/F)
 * 6. Agrega LoginFooter (texto + link "Sign up")
 *
 * ESTRUCTURA FINAL:
 * LoginScreen (Scaffold)
 *   ↓
 * LoginContent (Column con todos los componentes)
 *   ├── LoginHeader
 *   ├── LoginForm
 *   ├── LoginButton
 *   ├── SocialLoginSection
 *   └── LoginFooter
 */

/**
 * ===== LOGIN SCREEN - FUNCIÓN PRINCIPAL =====
 *
 * ✅ Esta función maneja el ViewModel y observa el estado
 * Sigue el patrón de separación UI-Dependencias
 */
@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LoginScreenContent(
        uiState = uiState,
        onAction = viewModel.onUiAction,
        modifier = modifier
    )
}

/**
 * ===== LOGIN SCREEN CONTENT - UI PURA =====
 *
 * ✅ Esta función NO tiene dependencias externas
 * ✅ Solo maneja estados de UI (Loading, Content, Error)
 * ✅ Estados de navegación (Success) los maneja el Owner
 */
@Composable
fun LoginScreenContent(
    uiState: LoginUiState,
    onAction: (LoginUiAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
    ) { paddingValues ->

        Box(modifier = Modifier.fillMaxSize()) {
            // Fondo con gradiente
            //GradientBackground()

            // ✅ Solo manejamos estados de UI internos
            when (uiState) {
                is LoginUiState.Loading -> {
                    LoadingView()
                }

                is LoginUiState.Content -> {
                    LoginFormView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        userName = uiState.userName,
                        password = uiState.password,
                        fingerPrint = uiState.fingerPrint,
                        isUserNameError = uiState.isUserNameError,
                        isPasswordError = uiState.isPasswordError,
                        onAction = onAction
                    )
                }

                is LoginUiState.Error -> {
                    // Error general - mostrar formulario con errores
                    LoginFormView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        userName = "",
                        password = "",
                        fingerPrint = false,
                        isUserNameError = true,
                        isPasswordError = true,
                        onAction = onAction
                    )
                }

                // Success NO se maneja aquí - lo maneja el Owner
                is LoginUiState.Success -> { /* Owner handles this */
                }
            }
        }
    }
}

@Composable
private fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun GradientBackground() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        DegradeBackground1,
                        DegradeBackground2,
                        DegradeBackground3,
                        DegradeBackground4,
                        DegradeBackground5,
                    ),
                )
            )
    )
}

/**
 * ═══════════════════════════════════════════════════════════════════════
 * LOGIN FORM VIEW - FORMULARIO DE LOGIN
 * ═══════════════════════════════════════════════════════════════════════
 *
 * ✅ Componente puro que solo renderiza el formulario
 * ✅ Recibe valores del estado y dispara acciones
 * ✅ NO maneja estado local - todo viene del ViewModel
 * ✅ Layout responsivo con weight (sin hardcodear alturas)
 *
 * ESTRUCTURA DEL LAYOUT (con weights para responsividad):
 * ┌─────────────────────────────────────────┐
 * │ Spacer (24.dp fijo)                     │ ← Padding top
 * │ LoginHeader (Logo + Título)             │ ← Tamaño fijo
 * │ Spacer (weight = 0.2f)                  │ ← 20% del espacio - Empuja inputs abajo
 * │ LoginFormInputs (Email + Password)      │ ← Tamaño fijo
 * │ Spacer (16.dp fijo)                     │ ← Separación
 * │ Checkbox ("recordar usuario")           │ ← Tamaño fijo
 * │ Spacer (weight = 1f)                    │ ← 80% del espacio - Empuja botón al bottom
 * │ ButtonComponent ("Ingresar")            │ ← Tamaño fijo
 * │ Spacer (24.dp fijo)                     │ ← Separación
 * │ LoginFooter (OR + Sign up)              │ ← Tamaño fijo
 * │ Spacer (24.dp fijo)                     │ ← Padding bottom
 * └─────────────────────────────────────────┘
 */
@Composable
private fun LoginFormView(
    userName: String,
    password: String,
    isUserNameError: Boolean,
    isPasswordError: Boolean,
    fingerPrint: Boolean,
    onAction: (LoginUiAction) -> Unit,
    modifier: Modifier = Modifier
) {
    // ═══════════════════════════════════════════════════════════════════
    // LÓGICA DE NEGOCIO: Validar formulario
    // ═══════════════════════════════════════════════════════════════════
    val isFormValid = userName.isNotEmpty() && password.isNotEmpty()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)  // Padding horizontal general
    ) {
        // ═══════════════════════════════════════════════════════════════
        // 1. PADDING TOP (fijo)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.height(24.dp))

        // ═══════════════════════════════════════════════════════════════
        // 2. HEADER: Logo + Título (tamaño fijo)
        // ═══════════════════════════════════════════════════════════════
        LoginHeader()

        // ═══════════════════════════════════════════════════════════════
        // 3. SPACER: Empuja los inputs hacia abajo (20% del espacio)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.weight(0.2f))

        // ═══════════════════════════════════════════════════════════════
        // 4. FORM INPUTS: Email + Password (tamaño fijo)
        // ═══════════════════════════════════════════════════════════════
        LoginFormInputs(
            userName = userName,
            password = password,
            isUserNameError = isUserNameError,
            isPasswordError = isPasswordError,
            onAction = onAction
        )

        // ═══════════════════════════════════════════════════════════════
        // 5. SEPARACIÓN (fijo)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.height(16.dp))

        // ═══════════════════════════════════════════════════════════════
        // 6. CHECKBOX: Recordar usuario (tamaño fijo)
        // ═══════════════════════════════════════════════════════════════
        CheckboxAndTextComponent(
            params = CheckboxAndTextComponentParams(
                text = "recordar usuario",
                id = CheckboxAndTextComponentParamsId.ENABLE_FINGER_PRINT,
                checked = fingerPrint,
            ),
            onClick = {
                onAction(LoginUiAction.OnCheckFingerPrint)
            }
        )

        // ═══════════════════════════════════════════════════════════════
        // 7. SPACER: Empuja el botón al bottom (80% del espacio restante)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.weight(1f))

        // ═══════════════════════════════════════════════════════════════
        // 8. BUTTON: Ingresar (tamaño fijo, cerca del bottom)
        // ═══════════════════════════════════════════════════════════════
        ButtonComponent(
            params = ButtonComponentParams(
                text = "Ingresar",
                enabled = isFormValid
            ),
            onClick = {
                onAction(LoginUiAction.BtnLoginClick(name = userName, password = password))
            }
        )

        // ═══════════════════════════════════════════════════════════════
        // 9. SEPARACIÓN (fijo)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.height(24.dp))

        // ═══════════════════════════════════════════════════════════════
        // 10. FOOTER: OR + Sign up (tamaño fijo)
        // ═══════════════════════════════════════════════════════════════
        LoginFooter(onAction = onAction)
        
        // ═══════════════════════════════════════════════════════════════
        // 11. PADDING BOTTOM (fijo)
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.height(24.dp))
    }
}

/**
 * ═══════════════════════════════════════════════════════════════════════
 * LOGIN FOOTER - Separador OR + Link a registro
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * Muestra:
 * 1. Separador horizontal con "OR"
 * 2. Texto "Don't have an account? Sign up"
 */
@Composable
private fun LoginFooter(onAction: (LoginUiAction) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        // ═══════════════════════════════════════════════════════════════
        // Separador: ────── OR ──────
        // ═══════════════════════════════════════════════════════════════
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        ) {
            HorizontalDivider(
                color = Color.LightGray,
                thickness = 1.dp,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "OR",
                style = TextStyle(color = Color.Gray),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            HorizontalDivider(
                color = Color.LightGray,
                thickness = 1.dp,
                modifier = Modifier.weight(1f)
            )
        }

        // ═══════════════════════════════════════════════════════════════
        // Link a registro: "Don't have an account? Sign up"
        // ═══════════════════════════════════════════════════════════════
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Don't have an account?",
                style = TextStyle(color = Color.Gray)
            )
            
            Spacer(modifier = Modifier.width(4.dp))
            
            Text(
                text = "Sign up",
                modifier = Modifier.clickable {
                    onAction(LoginUiAction.GoToRegister)
                },
                style = TextStyle(
                    color = Color(0xFF3F8CFF),
                    fontStyle = FontStyle.Normal,
                    textDecoration = TextDecoration.Underline
                )
            )
        }
    }
}

/**
 * ═══════════════════════════════════════════════════════════════════════
 * LOGIN HEADER - Logo + Título
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * Header del login: Logo circular + Título "GoodLife"
 * Componente separado para mejor organización y reutilización
 */
@Composable
private fun LoginHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        // Logo circular
        Image(
            painter = painterResource(R.drawable.ic_logo_good_life),
            contentDescription = "Logo GoodLife",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(120.dp)
                .clip(shape = RoundedCornerShape(50.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Título de la app
        TitleComponent(textId = R.string.app_title_name)
    }
}

/**
 * ═══════════════════════════════════════════════════════════════════════
 * LOGIN FORM INPUTS - Campos de entrada
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * Form inputs: Email + Password
 * Componente separado para mejor legibilidad y reutilización
 */
@Composable
private fun LoginFormInputs(
    userName: String,
    password: String,
    isUserNameError: Boolean,
    isPasswordError: Boolean,
    onAction: (LoginUiAction) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        // Email/Username field
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = userName,
                placeholder = "username",
                type = MySimpleTextFieldType.USER,
                isError = isUserNameError
            ),
            onValueChange = { newName ->
                onAction(LoginUiAction.OnUserNameChange(newValue = newName))
            }
        )

        // Separación entre inputs
        Spacer(modifier = Modifier.height(16.dp))

        // Password field
        TextFieldComponent(
            params = TextFieldComponentParams(
                value = password,
                placeholder = "password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = isPasswordError
            ),
            onValueChange = { newPassword ->
                onAction(LoginUiAction.OnPasswordChange(newValue = newPassword))
            }
        )
    }
}


/**
 * ===== PREVIEW - UI PURA SIN DEPENDENCIAS =====
 *
 * ✅ Usa LoginScreenContent con datos mock
 * ✅ No requiere ViewModel ni Hilt
 */
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreenContent(
        uiState = LoginUiState.Content(
            userName = "",
            password = "",
            isUserNameError = false,
            isPasswordError = false
        ),
        onAction = {}
    )
}

@Preview(showBackground = true)
@Composable
fun LoginScreenWithErrorPreview() {
    LoginScreenContent(
        uiState = LoginUiState.Content(
            userName = "user",
            password = "pass",
            isUserNameError = true,
            isPasswordError = true
        ),
        onAction = {}
    )
}

@Preview(showBackground = true)
@Composable
fun LoginScreenSuccessPreview() {
    LoginScreenContent(
        uiState = LoginUiState.Success,
        onAction = {}
    )
}