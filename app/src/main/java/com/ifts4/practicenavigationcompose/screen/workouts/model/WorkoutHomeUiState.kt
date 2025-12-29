package com.ifts4.practicenavigationcompose.screen.workouts.model

import androidx.compose.runtime.Stable
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabItemModel
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabOption


@Stable
sealed interface WorkoutHomeUiState {

    data object Loading: WorkoutHomeUiState

    data class Content(
        val optionsTab: List<HeaderTabItemModel>,
        val selectedOption: HeaderTabOption,
    ): WorkoutHomeUiState

    data object Error: WorkoutHomeUiState

    data object Success: WorkoutHomeUiState

}