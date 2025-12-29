package com.ifts4.practicenavigationcompose.screen.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.lifecycle.ViewModel
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavItemModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Calendar

/**
 * ===== MAIN SCAFFOLD VIEW MODEL =====
 * 
 * Maneja el estado GLOBAL de la aplicación principal:
 * - Qué tab está seleccionada
 * - Si el modal está abierto
 * - Estado del header (fecha, navegación)
 * 
 * Este ViewModel vive mientras el usuario esté logueado.
 */
class MainScaffoldViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainScaffoldUiState())
    val uiState: StateFlow<MainScaffoldUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        val calendar = Calendar.getInstance()
        _uiState.value = MainScaffoldUiState(
            bottomNavItems = getBottomNavItems(),
            selectedOption = BottomMenuOption.HOME,
            isModalOpen = false,
            currentDay = calendar.get(Calendar.DAY_OF_MONTH),
            currentDayOfWeek = "Hoy", // TODO: Calcular dinámicamente
            currentMonth = "Octubre", // TODO: Calcular dinámicamente
            currentYear = calendar.get(Calendar.YEAR),
            isToday = true,
            canNavigateNext = true
        )
    }

    private fun getBottomNavItems(): List<BottomNavItemModel> {
        return listOf(
            BottomNavItemModel(
                label = "Diario",
                icon = Icons.Default.Home,
                option = BottomMenuOption.HOME,
                contentDescription = "Ir a diario"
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
     * Se ejecuta cuando el usuario clickea una tab del bottom nav
     */
    fun onTabSelected(option: BottomMenuOption) {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            selectedOption = option,
            isModalOpen = false  // Cerrar modal al cambiar de tab
        )
        println("📍 Tab seleccionada: $option")
    }

    /**
     * Se ejecuta cuando el usuario presiona el botón central (+)
     */
    fun onCentralButtonClick() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            isModalOpen = !currentState.isModalOpen  // Toggle
        )
        println("➕ Botón central clickeado. Modal: ${!currentState.isModalOpen}")
    }

    /**
     * Se ejecuta cuando el usuario cierra el modal (tocando fuera)
     */
    fun onModalDismiss() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            isModalOpen = false
        )
        println("❌ Modal cerrado")
    }

    /**
     * TODO: Implementar navegación de fechas
     */
    fun onPreviousDateClick() {
        println("⬅️ Fecha anterior")
    }

    fun onNextDateClick() {
        println("➡️ Fecha siguiente")
    }

    fun onCalendarClick() {
        println("🗓️ Calendario clickeado")
    }
}

/**
 * Estado UI del scaffold principal
 */
data class MainScaffoldUiState(
    val bottomNavItems: List<BottomNavItemModel> = emptyList(),
    val selectedOption: BottomMenuOption = BottomMenuOption.HOME,
    val isModalOpen: Boolean = false,
    val currentDay: Int = 1,
    val currentDayOfWeek: String = "",
    val currentMonth: String = "",
    val currentYear: Int = 2025,
    val isToday: Boolean = false,
    val canNavigateNext: Boolean = true
)









