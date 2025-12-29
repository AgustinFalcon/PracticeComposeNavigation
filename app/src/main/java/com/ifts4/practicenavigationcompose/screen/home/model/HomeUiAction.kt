package com.ifts4.practicenavigationcompose.screen.home.model

import androidx.compose.runtime.Stable
import com.ifts4.practicenavigationcompose.component.BottomMenuOption

@Stable
sealed interface HomeUiAction {

    /**
     * Usuario clickeó un item del Bottom Navigation
     */
    data class OnBottomNavItemClick(val option: BottomMenuOption) : HomeUiAction

    /**
     * Usuario clickeó el botón central (+)
     */
    data object OnAddTaskButtonClick : HomeUiAction
    
    /**
     * Usuario cerró el modal
     */
    data object OnAddTaskModalDismiss : HomeUiAction
    
    /**
     * Usuario clickeó la flecha de fecha anterior
     */
    data object OnPreviousDateClick : HomeUiAction
    
    /**
     * Usuario clickeó la flecha de fecha siguiente
     */
    data object OnNextDateClick : HomeUiAction
    
    /**
     * Usuario clickeó el calendario para seleccionar fecha
     */
    data object OnCalendarClick : HomeUiAction
}









