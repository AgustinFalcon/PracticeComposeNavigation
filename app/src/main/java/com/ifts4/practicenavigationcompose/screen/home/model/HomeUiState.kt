package com.ifts4.practicenavigationcompose.screen.home.model

import androidx.compose.runtime.Stable
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.component.BottomNavItemModel

/**
 * Estado de la pantalla Home
 * 
 * Siguiendo el patrón de arquitectura del proyecto:
 * - Loading: Cargando datos iniciales
 * - Content: Datos listos para mostrar
 * - Error: Algo salió mal
 */
@Stable
sealed interface HomeUiState {
    
    data object Loading : HomeUiState
    
    data class Content(
        val bottomNavItems: List<BottomNavItemModel>,
        val selectedOption: BottomMenuOption,
        val isModalOpen: Boolean = false,
        // Datos del header de fecha
        val currentDay: Int,
        val currentDayOfWeek: String,
        val currentMonth: String,
        val currentYear: Int,
        val isToday: Boolean = true,
        val canNavigateNext: Boolean = true
    ) : HomeUiState
    
    data class Error(val message: String) : HomeUiState
}