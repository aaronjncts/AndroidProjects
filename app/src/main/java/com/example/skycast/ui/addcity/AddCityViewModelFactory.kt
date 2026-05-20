package com.example.skycast.ui.addcity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skycast.data.repository.CityRepository

class AddCityViewModelFactory(
    private val repository: CityRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AddCityViewModel(repository) as T
    }
}