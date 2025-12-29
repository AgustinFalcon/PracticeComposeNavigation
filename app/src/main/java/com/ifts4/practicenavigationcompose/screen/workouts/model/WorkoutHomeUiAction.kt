package com.ifts4.practicenavigationcompose.screen.workouts.model

import androidx.compose.runtime.Stable
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabOption


@Stable
sealed interface WorkoutHomeUiAction {

    data class ChangeTabOption(val newTab: HeaderTabOption): WorkoutHomeUiAction

    data object FilterExercises: WorkoutHomeUiAction

    data object CreateRoutine: WorkoutHomeUiAction

    data object OnCardRecommendedClick: WorkoutHomeUiAction
}
