package com.example.skycast.ui.cities

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skycast.data.repository.CityRepository
import com.example.skycast.ui.components.CityCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitiesScreen(
    onNavigate: (String) -> Unit,
    cityRepository: CityRepository
) {
    val viewModel: CitiesViewModel =
        viewModel(factory = CitiesViewModelFactory(cityRepository))

    val cities = viewModel.cities.collectAsStateWithLifecycle().value

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigate("add_city") }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add City")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text("My Cities", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                "${cities.size} cities",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search for a city or airport") },
                modifier = Modifier.fillMaxWidth(),
                enabled = false
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(cities) { city ->
                    CityCard(city = city)
                }
            }
        }
    }
}