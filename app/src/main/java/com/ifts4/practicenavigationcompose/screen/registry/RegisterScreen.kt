package com.ifts4.practicenavigationcompose.screen.registry

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.ifts4.practicenavigationcompose.screen.registry.model.RegisterUiAction
import com.ifts4.practicenavigationcompose.screen.registry.model.RegisterUiState
import com.ifts4.practicenavigationcompose.ui.theme.AppHeaderSubtitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.AppLinkStyle
import com.ifts4.practicenavigationcompose.ui.theme.AppTitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.TitleGreenGradientBrush
import com.ifts4.practicenavigationcompose.ui.theme.Typography


@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    uiState: RegisterUiState,
    onUiAction: (RegisterUiAction) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
    ) { paddingValues ->

        Box(modifier = modifier.fillMaxSize()) {

            //val checkbox = remember { mutableStateOf(uiState.acceptTermsAndConditions) }

            when (uiState) {
                is RegisterUiState.Loading -> {}
                is RegisterUiState.Content -> {
                    RegisterContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .imePadding(),
                        termsAndConditions = uiState.acceptTermsAndConditions,
                        userName = uiState.name,
                        email = uiState.email,
                        password = uiState.password,
                        confirmPassword = uiState.confirmPassword,
                        isUserNameError = uiState.isNameError,
                        isEmailError = uiState.isEmailError,
                        isPasswordError = uiState.isPasswordError,
                        isConfirmPassError = uiState.isConfirmPasswordError,
                        passwordsAreTheSame = uiState.passwordsAreTheSame,
                        onAction = onUiAction
                    )
                }

                is RegisterUiState.Error -> {
                    RegisterContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .imePadding(),
                        termsAndConditions = false,
                        userName = "",
                        email = "",
                        password = "",
                        confirmPassword = "",
                        isUserNameError = true,
                        isEmailError = true,
                        isPasswordError = true,
                        isConfirmPassError = true,
                        passwordsAreTheSame = false,
                        onAction = onUiAction
                    )
                }

                is RegisterUiState.Success -> {}
            }

        }
    }
}

@Composable
fun RegisterContent(
    modifier: Modifier = Modifier,
    termsAndConditions: Boolean,
    userName: String,
    email: String,
    password: String,
    confirmPassword: String,
    isUserNameError: Boolean,
    isEmailError: Boolean,
    isPasswordError: Boolean,
    isConfirmPassError: Boolean,
    passwordsAreTheSame: Boolean,
    onAction: (RegisterUiAction) -> Unit
) {

    val enableButton =
        !isUserNameError && !isEmailError && !isPasswordError && !isConfirmPassError && passwordsAreTheSame && termsAndConditions

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,  // ✅ Cambiado de Center a Top
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp)
    ) {

        Spacer(modifier = Modifier.height(16.dp))  // ✅ Pequeño espacio superior

        RegisterHeader()

        Spacer(modifier = Modifier.height(66.dp))

        Text(
            modifier = Modifier.padding(8.dp),
            text = "Crear cuenta",
            style = AppTitleStyle.copy(brush = TitleGreenGradientBrush)
        )

        Spacer(modifier = Modifier.height(48.dp))

        RegisterInputs(
            userName = userName,
            email = email,
            password = password,
            confirmPassword = confirmPassword,
            isUserNameError = isUserNameError,
            isEmailError = isEmailError,
            isPasswordError = isPasswordError,
            isConfirmPassError = isConfirmPassError,
            passwordsAreTheSame = passwordsAreTheSame,
            onAction = onAction
        )

        Spacer(modifier = Modifier.height(6.dp))

        CheckboxAndTextComponent(
            params = CheckboxAndTextComponentParams(
                text = "Aceptar ",
                linkText = "términos y condiciones",  // ✅ Link clickeable
                id = CheckboxAndTextComponentParamsId.ACCEPT_TERMS_AND_CONDITIONS,
                checked = termsAndConditions,
            ),
            onClick = {
                onAction(RegisterUiAction.TermsAndConditions)
            },
            onLinkClick = {
                // TODO: Navegar a pantalla de términos y condiciones
                // onAction(RegisterUiAction.GoToTermsScreen)
            },
            modifier = Modifier
                .align(Alignment.Start)
                .padding(horizontal = 28.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        ButtonComponent(
            params = ButtonComponentParams(
                text = "Register",
                enabled = enableButton
            ),
            onClick = {
                onAction(RegisterUiAction.OnBtnRegister)
            },
        )
    }

}

@Composable
private fun RegisterHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        // Logo circular
        Image(
            painter = painterResource(R.drawable.ic_logo_good_life),
            contentDescription = "Logo GoodLife",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(48.dp)
                .clip(shape = RoundedCornerShape(50.dp))
        )

        Spacer(modifier = Modifier.width(6.dp))

        TitleComponent(textId = R.string.app_title_name, style = AppHeaderSubtitleStyle)
    }
}

@Composable
fun RegisterInputs(
    userName: String,
    email: String,
    password: String,
    confirmPassword: String,
    isUserNameError: Boolean,
    isEmailError: Boolean,
    isPasswordError: Boolean,
    isConfirmPassError: Boolean,
    passwordsAreTheSame: Boolean,
    onAction: (RegisterUiAction) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        TextFieldComponent(
            params = TextFieldComponentParams(
                value = userName,
                placeholder = "username",
                type = MySimpleTextFieldType.USER,
                isError = isUserNameError
            ),
            onValueChange = { newName ->
                onAction(RegisterUiAction.OnUserNameChange(newName = newName))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFieldComponent(
            params = TextFieldComponentParams(
                value = email,
                placeholder = "email",
                type = MySimpleTextFieldType.EMAIL,
                isError = isEmailError
            ),
            onValueChange = { newEmail ->
                onAction(RegisterUiAction.OnEmailChange(newEmail = newEmail))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFieldComponent(
            params = TextFieldComponentParams(
                value = password,
                placeholder = "password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = isPasswordError
            ),
            onValueChange = { newPass ->
                onAction(RegisterUiAction.OnPasswordChange(newPass = newPass))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFieldComponent(
            params = TextFieldComponentParams(
                value = confirmPassword,
                placeholder = "confirm password",
                type = MySimpleTextFieldType.PASSWORD,
                isError = isConfirmPassError
            ),
            onValueChange = { newConfPass ->
                onAction(RegisterUiAction.OnConfirmPasswordChange(newConfPass = newConfPass))
            }
        )

        Spacer(modifier = Modifier.height(2.dp))

        if (!passwordsAreTheSame) {
            Text(
                text = "Las contraseñas deben ser iguales",
                color = Color.Red,
                modifier = Modifier.align(Alignment.Start).padding(start = 28.dp)
            )
        }
    }
}
