package com.ifts4.practicenavigationcompose.screen.workouts

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.ifts4.practicenavigationcompose.component.HeaderDateComponent
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabComponent
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabComponentParams
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabItemModel
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabOption
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiAction
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiState
import org.koin.androidx.compose.koinViewModel
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment


@Composable
fun WorkoutHomeScreenOwner(
    modifier: Modifier = Modifier,
    viewModel: WorkoutHomeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is WorkoutHomeUiState.Content -> {
            WorkoutHomeScreenContent(
                modifier = modifier,
                uiState = uiState as WorkoutHomeUiState.Content,
                onUiAction = viewModel.onUiAction,
            )
        }
        WorkoutHomeUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        WorkoutHomeUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // TODO: Mostrar error
            }
        }
        WorkoutHomeUiState.Success -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // TODO: Mostrar success
            }
        }
    }
}

@Composable
private fun WorkoutHomeScreenContent(
    modifier: Modifier = Modifier,
    uiState: WorkoutHomeUiState.Content,
    onUiAction: (WorkoutHomeUiAction) -> Unit,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        topBar = {
            // Header específico para Home
            HeaderTabComponent(
                modifier = modifier,
                params = HeaderTabComponentParams(
                    items = uiState.optionsTab,
                    selectedOption = uiState.selectedOption
                ),
                onItemClick = { newTab ->
                    onUiAction(WorkoutHomeUiAction.ChangeTabOption(newTab))
                }
            )
        }
    ) { paddingValues ->
        WorkoutHomeScreen(
            modifier = modifier,
            uiState = uiState,
            onUiAction = onUiAction
        )
    }
}
