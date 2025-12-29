package com.ifts4.practicenavigationcompose.screen.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.ifts4.practicenavigationcompose.component.HeaderDateComponent
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiAction
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiState
import org.koin.androidx.compose.koinViewModel


@Composable
fun HomeScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreenContent(
        modifier = modifier,
        uiState = uiState,
        onUiAction = viewModel::onUiAction,
        canNavigateNext = true
    )
}


@Composable
private fun HomeScreenContent(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onUiAction: (HomeUiAction) -> Unit,
    canNavigateNext: Boolean
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        topBar = {
            // Header específico para Home
            HeaderDateComponent(
                disabledLastOne = !canNavigateNext
            )
        }
    ) { paddingValues ->
        // Tu contenido del Home (HomeScreen)
        HomeScreen(
            modifier = Modifier,
            uiState = uiState,
            onUiAction = onUiAction
        )
    }
}
