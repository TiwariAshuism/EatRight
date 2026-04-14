package com.example.eatright.ui.home

import com.example.eatright.ui.base.BaseViewModel

class HomeViewModel : BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>() {

    override fun createInitialState(): HomeContract.State = HomeContract.State()

    override fun handleIntent(intent: HomeContract.Intent) {
        when (intent) {
            HomeContract.Intent.OnDetailsClick -> {
                setEffect { HomeContract.Effect.NavigateToDetails }
            }
        }
    }
}