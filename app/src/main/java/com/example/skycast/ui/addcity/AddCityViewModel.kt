package com.example.skycast.ui.addcity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skycast.data.repository.CityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddCityViewModel(
    private val cityRepository: CityRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<AddCityUiState>(AddCityUiState.Idle)
    val uiState: StateFlow<AddCityUiState> = _uiState.asStateFlow()

    fun search(query: String) {
        if (query.isBlank()) {
            _uiState.value = AddCityUiState.Idle
            return
        }
        _uiState.value = AddCityUiState.Success(
            listOf("$query City", "$query Airport")
        )
    }

    fun addCity(name: String) {
        viewModelScope.launch {
            cityRepository.addCity(name)
        }
    }
}