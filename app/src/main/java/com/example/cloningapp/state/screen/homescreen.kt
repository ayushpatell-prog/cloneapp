package com.example.cloningapp.state.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cloningapp.model.Restaurant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onRestaurantClick: (Int) -> Unit) {

    // Mock Data for the UI
    val mockRestaurants = listOf(
        Restaurant(1, "Burger King", "4.2", "30 mins", "https://1000logos.net/wp-content/uploads/2016/10/Burger-King_Logo.png"),
        Restaurant(2, "Domino's Pizza", "4.0", "45 mins", "https://images.seeklogo.com/logo-png/25/2/dominos-pizza-logo-png_seeklogo-255785.png"),
        Restaurant(3, "KFC", "4.1", "25 mins", "https://upload.wikimedia.org/wikipedia/sco/thumb/b/bf/KFC_logo.svg/1280px-KFC_logo.svg.png")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home - 123 Main St", style = MaterialTheme.typography.titleMedium) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search for restaurants or food") },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                )
            }

            item {
                Text("Restaurants to explore", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(mockRestaurants) { restaurant ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    onClick = { onRestaurantClick(restaurant.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(restaurant.name, style = MaterialTheme.typography.titleLarge)
                        Text("★ ${restaurant.rating} • ${restaurant.time}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(onRestaurantClick = {})
}
