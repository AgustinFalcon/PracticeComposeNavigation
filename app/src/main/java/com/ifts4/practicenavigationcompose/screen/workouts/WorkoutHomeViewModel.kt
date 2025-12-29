package com.ifts4.practicenavigationcompose.screen.workouts

import androidx.lifecycle.ViewModel
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabOption
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiAction
import com.ifts4.practicenavigationcompose.screen.workouts.model.WorkoutHomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QueryStats
import com.ifts4.practicenavigationcompose.component.workout.HeaderTabItemModel


class WorkoutHomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<WorkoutHomeUiState>(
        WorkoutHomeUiState.Content(
            optionsTab = listOf(
                HeaderTabItemModel("Todos", Icons.Default.Person, HeaderTabOption.ALL_EXERCISES, "Todos los ejercicios"),
                HeaderTabItemModel("Mios", Icons.Default.HowToReg, HeaderTabOption.MY_EXERCISES, "Mis ejercicios"),
                HeaderTabItemModel("Estadisticas", Icons.Default.QueryStats, HeaderTabOption.STATISTICS, "Estadisticas"),
            ),
            selectedOption = HeaderTabOption.ALL_EXERCISES
        )
    )
    val uiState: StateFlow<WorkoutHomeUiState> get() = _uiState.asStateFlow()



    val onUiAction: (WorkoutHomeUiAction) -> Unit = { action ->
        when (action) {
            is WorkoutHomeUiAction.ChangeTabOption -> {
                updateTabOption(action.newTab)
            }
            WorkoutHomeUiAction.CreateRoutine -> {}
            WorkoutHomeUiAction.FilterExercises -> {}
            WorkoutHomeUiAction.OnCardRecommendedClick -> {}
        }
    }

    private fun updateTabOption(newTab: HeaderTabOption) {
        val currentState = _uiState.value
        if (currentState is WorkoutHomeUiState.Content) {
            _uiState.value = currentState.copy(
                selectedOption = newTab
            )
        }
    }
}