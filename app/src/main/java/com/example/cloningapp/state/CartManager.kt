package com.example.cloningapp.state

import com.example.cloningapp.model.CartItem
import com.example.cloningapp.model.Dish

object CartManager{
    var cartItems = mutableListOf<CartItem>()
    fun addToCart(dish: Dish){
        val existingItem = cartItems.find { it.dish.id == dish.id}
        if (existingItem != null){
            existingItem.quantity++
        }else{
            cartItems.add(CartItem(dish,.1))
        }
    }
    fun getCartTotal(): Double{
        return cartItems.sumOf { it.dish.price * it.quantity}
    }
}