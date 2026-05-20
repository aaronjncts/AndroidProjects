package com.example.skycast.ui.addcity

sealed interface AddCityUiState {
    data object Idle : AddCityUiState
    data object Loading : AddCityUiState
    data class Success(val results: List<String>) : AddCityUiState
    data object Empty : AddCityUiState
    data class Error(val message: String) : AddCityUiState
}