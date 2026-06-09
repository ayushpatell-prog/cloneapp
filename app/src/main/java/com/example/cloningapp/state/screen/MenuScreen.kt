package com.example.cloningapp.state.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cloningapp.model.CartManager
import com.example.cloningapp.model.Dish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(restaurantId: Int, onNavigateToCart: () -> Unit) {

    // Mock Menu
    val mockMenu = listOf(
        Dish(101, "Whopper", 179.0, false, "https://images.unsplash.com/photo-1586190848861-99aa4a171e90?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8YnVyZ2VyJTIwa2luZ3xlbnwwfHwwfHx8MA%3D%3D"),
        Dish(102, "Fries", 99.0, true, "https://upload.wikimedia.org/wikipedia/commons/8/83/French_Fries.JPG"),
        Dish(103, "Coke", 60.0, true, "https://images.unsplash.com/photo-1554866585-cd94860890b7?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8Y29jYS1jb2xhfGVufDB8fDB8fHww ")
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Restaurant Menu") }) },
        bottomBar = {
            // Only show bottom bar if items are in the cart
            if (CartManager.cartItems.isNotEmpty()) {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.height(60.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${CartManager.cartItems.size} items | ₹${CartManager.getCartTotal()}")
                        TextButton(onClick = onNavigateToCart) {
                            Text("VIEW CART", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            items(mockMenu.size) { index ->
                val dish = mockMenu[index]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(dish.name, style = MaterialTheme.typography.titleMedium)
                        Text("₹${dish.price}", style = MaterialTheme.typography.bodyMedium)
                    }
                    Button(onClick = { CartManager.addToCart(dish) }) {
                        Text("ADD")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    MenuScreen(restaurantId = 1, onNavigateToCart = {})
}
