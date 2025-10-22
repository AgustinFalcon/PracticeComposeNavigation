package com.ifts4.practicenavigationcompose.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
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
 * ═══════════════════════════════════════════════════════════════════════
 * LOGIN SCREEN CONTENT - UI PURA (sin dependencias)
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * ✅ NOTA: El Owner (LoginScreenOwner) maneja el ViewModel y colecta el estado
 * ✅ Esta función solo recibe el estado y callbacks → UI pura sin dependencias
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * ✅ RESPONSABILIDAD: Manejar variaciones de UI DENTRO del login
 * ✅ NO tiene dependencias externas (ViewModel, Hilt, Koin)
 * ✅ Se puede usar en Previews sin problemas
 * 
 * CUANDO SE USA WHEN:
 * 
 * WHEN de la CONTENT (este archivo):
 * - Loading  → Spinner de carga
 * - Content  → Formulario + Footer
 * - Error    → Formulario con errores + Footer
 * → Decide VARIACIONES DE UI dentro de la misma pantalla
 * 
 * WHEN del OWNER (LoginScreenOwner):
 * - Loading/Content/Error → LoginScreenContent (esta función)
 * - Success → LoginSuccessScreen (pantalla DIFERENTE)
 * → Decide QUÉ PANTALLA mostrar (navegación entre pantallas)
 */
@Composable
fun LoginScreen(
    uiState: LoginUiState,
    onAction: (LoginUiAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
    ) { paddingValues ->

        Box(modifier = Modifier.fillMaxSize()) {
            // Fondo con gradiente (opcional)
            //GradientBackground()

            // ═══════════════════════════════════════════════════════════
            // WHEN: Decide qué variación de UI mostrar
            // ═══════════════════════════════════════════════════════════
            when (uiState) {
                is LoginUiState.Loading -> {
                    LoadingView()
                }

                is LoginUiState.Content -> {
                    LoginContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .imePadding(),
                        userName = uiState.userName,
                        password = uiState.password,
                        fingerPrint = uiState.fingerPrint,
                        isUserNameError = uiState.isUserNameError,
                        isPasswordError = uiState.isPasswordError,
                        onAction = onAction
                    )

                    LoginFooter(
                        onAction = onAction,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .navigationBarsPadding()
                            .padding(bottom = 16.dp)
                    )
                }

                is LoginUiState.Error -> {
                    LoginContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .imePadding(),
                        userName = "",
                        password = "",
                        fingerPrint = false,
                        isUserNameError = true,
                        isPasswordError = true,
                        onAction = onAction
                    )

                    LoginFooter(
                        onAction = onAction,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .navigationBarsPadding()
                            .padding(bottom = 16.dp)
                    )
                }

                // Success NO se maneja aquí
                // El OWNER decide navegar a otra pantalla completamente diferente
                is LoginUiState.Success -> { /* Owner handles navigation */ }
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
            .background(brush = BackgroundScreenGradientBrush)
    )
}

/**
 * Content (lego): Header + Inputs + Checkbox + Button
 * Scrollable, sin footer. Reutilizable para cualquier estado.
 */
@Composable
private fun LoginContent(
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
            .padding(horizontal = 8.dp)
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        LoginHeader()

        Spacer(modifier = Modifier.height(120.dp))

        LoginFormInputs(
            userName = userName,
            password = password,
            isUserNameError = isUserNameError,
            isPasswordError = isPasswordError,
            onAction = onAction
        )

        Spacer(modifier = Modifier.height(12.dp))

        CheckboxAndTextComponent(
            params = CheckboxAndTextComponentParams(
                text = "activar login con huella",
                id = CheckboxAndTextComponentParamsId.ENABLE_FINGER_PRINT,
                checked = fingerPrint,
                endIcon = Icons.Default.Fingerprint
            ),
            onClick = {
                onAction(LoginUiAction.OnCheckFingerPrint)
            },
            modifier = Modifier
                .align(Alignment.Start)
                .padding(horizontal = 26.dp)
        )

        Spacer(modifier = Modifier.height(100.dp))

        ButtonComponent(
            params = ButtonComponentParams(
                text = "Login",
                enabled = isFormValid
            ),
            onClick = {
                onAction(LoginUiAction.BtnLoginClick)
            }
        )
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
private fun LoginFooter(onAction: (LoginUiAction) -> Unit, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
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
                onAction(LoginUiAction.OnUserNameChange(newName = newName))
            }
        )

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
                onAction(LoginUiAction.OnPasswordChange(newPassword = newPassword))
            }
        )
    }
}


/**
 * ═══════════════════════════════════════════════════════════════════════
 * PREVIEWS - UI PURA SIN DEPENDENCIAS
 * ═══════════════════════════════════════════════════════════════════════
 * 
 * ✅ Usa LoginScreenContent con datos mock
 * ✅ No requiere ViewModel ni Hilt
 * ✅ Demuestra el patrón de separación UI-Dependencias
 */

@Preview(showBackground = true, name = "1. Loading State")
@Composable
fun LoginScreenLoadingPreview() {
    LoginScreen(
        uiState = LoginUiState.Loading,
        onAction = {}
    )
}

@Preview(showBackground = true, name = "2. Content - Empty")
@Composable
fun LoginScreenEmptyPreview() {
    LoginScreen(
        uiState = LoginUiState.Content(
            userName = "",
            password = "",
            fingerPrint = false,
            isUserNameError = false,
            isPasswordError = false
        ),
        onAction = {}
    )
}

@Preview(showBackground = true, name = "3. Content - Filled")
@Composable
fun LoginScreenFilledPreview() {
    LoginScreen(
        uiState = LoginUiState.Content(
            userName = "agustin",
            password = "1234",
            fingerPrint = true,
            isUserNameError = false,
            isPasswordError = false
        ),
        onAction = {}
    )
}

@Preview(showBackground = true, name = "4. Content - With Errors")
@Composable
fun LoginScreenWithErrorPreview() {
    LoginScreen(
        uiState = LoginUiState.Content(
            userName = "user",
            password = "pass",
            fingerPrint = false,
            isUserNameError = true,
            isPasswordError = true
        ),
        onAction = {}
    )
}

@Preview(showBackground = true, name = "5. Error State")
@Composable
fun LoginScreenErrorStatePreview() {
    LoginScreen(
        uiState = LoginUiState.Error,
        onAction = {}
    )
}