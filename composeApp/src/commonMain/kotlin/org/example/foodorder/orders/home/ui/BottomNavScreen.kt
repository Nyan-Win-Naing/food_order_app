package org.example.foodorder.orders.home.ui

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import org.example.foodorder.profile.ui.ProfileScreen

@Composable
fun BottomNavScreen(onTapFood: () -> Unit, onTapChangePassword: () -> Unit, onTapAboutUs: () -> Unit) {
    // State
    var selectedItem by rememberSaveable { mutableStateOf("Home") }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            BottomNavigationBar(
                selectedItem,
                onChanged = { value ->
                    selectedItem = value
                },
            )
        },
    ) {
        if (selectedItem == "Home") {
            HomeScreen(onTapFood = onTapFood)
        } else if(selectedItem == "Orders") {
            OrderScreen()
        } else {
            ProfileScreen(onTapChangePassword = onTapChangePassword, onTapAboutUs = onTapAboutUs)
        }
    }

}