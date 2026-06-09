package com.example.cloningapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cloningapp.model.CartManager
import com.example.cloningapp.state.screen.CartScreen
import com.example.cloningapp.state.screen.HomeScreen
import com.example.cloningapp.state.screen.MenuScreen
import com.example.cloningapp.ui.theme.CloningAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CloningAppTheme {
                SwiggyAppNavigation()
            }
        }
    }
}

@Composable
fun SwiggyAppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                onRestaurantClick = { restaurantId ->
                    navController.navigate("menu/$restaurantId")
                }
            )
        }

        composable("menu/{restaurantId}") { backStackEntry: NavBackStackEntry ->
            val id = backStackEntry.arguments?.getString("restaurantId")?.toIntOrNull() ?: 0
            MenuScreen(
                restaurantId = id,
                onNavigateToCart = { navController.navigate("cart") }
            )
        }

        composable("cart") {
            CartScreen(
                onPlaceOrderClick = {
                    CartManager.clearCart()
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}
