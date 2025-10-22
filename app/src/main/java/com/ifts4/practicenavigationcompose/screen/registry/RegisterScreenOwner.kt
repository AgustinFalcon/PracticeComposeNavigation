package com.ifts4.practicenavigationcompose.screen.registry

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.ifts4.practicenavigationcompose.screen.registry.model.RegisterUiState
import org.koin.androidx.compose.koinViewModel


@Composable
fun RegisterScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = koinViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is RegisterUiState.Loading,
        is RegisterUiState.Error,
        is RegisterUiState.Content -> {
            RegisterScreen(
                modifier = modifier,
                uiState = uiState,
                onUiAction = viewModel.onUiAction
            )
        }

        is RegisterUiState.Success -> {

        }
    }
}
