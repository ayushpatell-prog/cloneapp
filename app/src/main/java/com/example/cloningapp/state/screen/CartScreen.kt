package com.example.cloningapp.state.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cloningapp.model.CartManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(onPlaceOrderClick: () -> Unit) {
    val total = CartManager.getCartTotal()
    val deliveryFee = 40.0
    val grandTotal = total + deliveryFee

    Scaffold(
        topBar = { TopAppBar(title = { Text("Checkout") }) },
        bottomBar = {
            Button(
                onClick = onPlaceOrderClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp)
            ) {
                Text("Place Order • ₹$grandTotal")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                Text("Order Summary", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(CartManager.cartItems.size) { index ->
                val item = CartManager.cartItems[index]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${item.dish.name} x${item.quantity}")
                    Text("₹${item.dish.price * item.quantity}")
                }
            }

            item { HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp)) }

            item {
                Text("Bill Details", style = MaterialTheme.typography.titleMedium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Item Total")
                    Text("₹$total")
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Delivery Fee")
                    Text("₹$deliveryFee")
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("To Pay", style = MaterialTheme.typography.titleLarge)
                    Text("₹$grandTotal", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartScreenPreview() {
    CartScreen(onPlaceOrderClick = {})
}
