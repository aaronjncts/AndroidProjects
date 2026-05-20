package com.example.skycast.ui.addcity

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skycast.data.repository.CityRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun AddCityScreen(
    onBack: () -> Unit,
    onCitySelected: (String) -> Unit,
    cityRepository: CityRepository,

    viewModel: AddCityViewModel =
        viewModel(factory = AddCityViewModelFactory(cityRepository))
){
    var query by remember { mutableStateOf("") }
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(query) {
        viewModel.search(query)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add City") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search city or airport") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            when (uiState) {

                AddCityUiState.Idle -> {
                    Text("Start typing to search for a city")
                }

                AddCityUiState.Loading -> {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }

                AddCityUiState.Empty -> {
                    Text("No results found")
                }

                is AddCityUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                is AddCityUiState.Success -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(uiState.results) { city ->
                            CitySearchResult(
                                name = city,
                                onClick = {
                                    viewModel.addCity(city)   // ✅ Persist
                                    onCitySelected(city)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}