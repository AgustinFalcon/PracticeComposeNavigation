package com.ifts4.practicenavigationcompose.screen.workouts

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabOption
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiAction
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiState
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiAction
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiState


@Composable
fun WorkoutHomeScreen(
    modifier: Modifier = Modifier,
    uiState: WorkoutHomeUiState,
    onUiAction: (WorkoutHomeUiAction) -> Unit
) {

    when(uiState) {
        WorkoutHomeUiState.Loading -> {

        }
        is WorkoutHomeUiState.Content -> {
            WorkoutHomeScreenContent(
                modifier = modifier,
                uiState = uiState,
                onUiAction = onUiAction
            )
        }
        WorkoutHomeUiState.Error -> TODO()
        WorkoutHomeUiState.Success -> TODO()
    }
}

@Composable
private fun WorkoutHomeScreenContent(
    modifier: Modifier = Modifier,
    uiState: WorkoutHomeUiState.Content,
    onUiAction: (WorkoutHomeUiAction) -> Unit
) {
    when(uiState.selectedOption) {
        HeaderTabOption.ALL_EXERCISES -> {
            AllExercisesScreenContent(
                modifier = modifier,
                uiState = uiState,
                onUiAction = onUiAction,
            )
        }
        HeaderTabOption.MY_EXERCISES -> TODO()
        HeaderTabOption.STATISTICS -> TODO()
    }
}

@Composable
private fun AllExercisesScreenContent(
    modifier: Modifier = Modifier,
    uiState: WorkoutHomeUiState.Content,
    onUiAction: (WorkoutHomeUiAction) -> Unit
) {

    Box(modifier = modifier) {

    }
}
