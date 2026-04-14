package com.example.eatright.ui.home

import com.example.eatright.ui.base.UiEffect
import com.example.eatright.ui.base.UiIntent
import com.example.eatright.ui.base.UiState

class HomeContract {
    sealed interface Intent : UiIntent {
        data object OnDetailsClick : Intent
    }

    data class State(
        val isLoading: Boolean = false,
        val data: String = ""
    ) : UiState

    sealed interface Effect : UiEffect {
        data object NavigateToDetails : Effect
    }
}