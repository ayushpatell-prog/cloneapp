package com.example.cloningapp.model

import androidx.compose.runtime.mutableStateListOf

data class Restaurant(val id: Int, val name: String, val rating: String, val time: String, val imageUrl: String)
data class Dish(val id: Int, val name: String, val price: Double, val isVeg: Boolean, val imageUrl: String)
data class CartItem(val dish: Dish, var quantity: Int)

object CartManager {
    val cartItems = mutableStateListOf<CartItem>()

    fun addToCart(dish: Dish) {
        val existingItem = cartItems.find { it.dish.id == dish.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(dish, 1))
        }
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun getCartTotal(): Double {
        return cartItems.sumOf { it.dish.price * it.quantity }
    }
}
