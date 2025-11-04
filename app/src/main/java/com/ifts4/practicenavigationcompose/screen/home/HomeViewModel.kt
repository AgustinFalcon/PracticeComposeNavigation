package com.ifts4.practicenavigationcompose.screen.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.lifecycle.ViewModel
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavItemModel
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiAction
import com.ifts4.practicenavigationcompose.screen.home.model.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Calendar

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> get() = _uiState.asStateFlow()

    init {
        initializeHomeScreen()
    }

    /**
     * Inicializa la pantalla con los datos por defecto
     */
    private fun initializeHomeScreen() {
        val calendar = Calendar.getInstance()
        
        _uiState.value = HomeUiState.Content(
            bottomNavItems = createBottomNavItems(),
            selectedOption = BottomMenuOption.HOME,
            isModalOpen = false,
            currentDay = calendar.get(Calendar.DAY_OF_MONTH),
            currentDayOfWeek = getDayOfWeekName(calendar),
            currentMonth = getMonthName(calendar),
            currentYear = calendar.get(Calendar.YEAR),
            isToday = true,
            canNavigateNext = true
        )
    }

    /**
     * Crea los items del Bottom Navigation
     * Esto está centralizado aquí para facilitar cambios futuros
     */
    private fun createBottomNavItems(): List<BottomNavItemModel> {
        return listOf(
            BottomNavItemModel(
                label = "Tareas",
                icon = Icons.Default.Home,
                option = BottomMenuOption.HOME,
                contentDescription = "Ir a tareas"
            ),
            BottomNavItemModel(
                label = "Ejercicios",
                icon = Icons.Default.DirectionsRun,
                option = BottomMenuOption.EXERCISES,
                contentDescription = "Ir a ejercicios"
            ),
            BottomNavItemModel(
                label = "Comida",
                icon = Icons.Default.Fastfood,
                option = BottomMenuOption.FOOD,
                contentDescription = "Ir a comida"
            ),
            BottomNavItemModel(
                label = "Más",
                icon = Icons.Default.MoreHoriz,
                option = BottomMenuOption.SETTINGS,
                contentDescription = "Más opciones"
            )
        )
    }

    /**
     * Maneja todas las acciones del usuario
     * Patrón: cuando el usuario hace algo, se llama a esta función
     */
    fun onUiAction(action: HomeUiAction) {
        when (action) {
            is HomeUiAction.OnBottomNavItemClick -> handleBottomNavClick(action.option)
            is HomeUiAction.OnAddTaskButtonClick -> handleCentralButtonClick()
            is HomeUiAction.OnAddTaskModalDismiss -> handleModalDismiss()
            is HomeUiAction.OnPreviousDateClick -> handlePreviousDate()
            is HomeUiAction.OnNextDateClick -> handleNextDate()
            is HomeUiAction.OnCalendarClick -> handleCalendarClick()
        }
    }

    private fun handleBottomNavClick(option: BottomMenuOption) {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Content) {
            _uiState.value = currentState.copy(
                selectedOption = option,
                isModalOpen = false // ✅ CERRAR modal si estaba abierto (no toggle)
            )
            
            // TODO: Aquí podrías agregar navegación entre screens
            // Por ahora solo actualizamos el estado
            println("📍 Navegando a: $option")
        }
    }

    private fun handleCentralButtonClick() {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Content) {
            _uiState.value = currentState.copy(
                isModalOpen = !currentState.isModalOpen,
                selectedOption = BottomMenuOption.MODAL_OPTIONS
            )
            println("➕ Modal ${if (currentState.isModalOpen) "cerrado" else "abierto"}")
        }
    }

    private fun handleModalDismiss() {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Content) {
            _uiState.value = currentState.copy(isModalOpen = false)
        }
    }

    private fun handlePreviousDate() {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Content) {
            // TODO: Implementar lógica de cambio de fecha
            println("⬅️ Fecha anterior")
        }
    }

    private fun handleNextDate() {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Content) {
            if (currentState.canNavigateNext) {
                // TODO: Implementar lógica de cambio de fecha
                println("➡️ Fecha siguiente")
            }
        }
    }

    private fun handleCalendarClick() {
        // TODO: Abrir selector de calendario
        println("📅 Abrir calendario")
    }

    // ===== FUNCIONES AUXILIARES =====

    private fun getDayOfWeekName(calendar: Calendar): String {
        return when (calendar.get(Calendar.DAY_OF_WEEK)) {
            Calendar.SUNDAY -> "Domingo"
            Calendar.MONDAY -> "Lunes"
            Calendar.TUESDAY -> "Martes"
            Calendar.WEDNESDAY -> "Miércoles"
            Calendar.THURSDAY -> "Jueves"
            Calendar.FRIDAY -> "Viernes"
            Calendar.SATURDAY -> "Sábado"
            else -> ""
        }
    }

    private fun getMonthName(calendar: Calendar): String {
        return when (calendar.get(Calendar.MONTH)) {
            Calendar.JANUARY -> "Enero"
            Calendar.FEBRUARY -> "Febrero"
            Calendar.MARCH -> "Marzo"
            Calendar.APRIL -> "Abril"
            Calendar.MAY -> "Mayo"
            Calendar.JUNE -> "Junio"
            Calendar.JULY -> "Julio"
            Calendar.AUGUST -> "Agosto"
            Calendar.SEPTEMBER -> "Septiembre"
            Calendar.OCTOBER -> "Octubre"
            Calendar.NOVEMBER -> "Noviembre"
            Calendar.DECEMBER -> "Diciembre"
            else -> ""
        }
    }
}
