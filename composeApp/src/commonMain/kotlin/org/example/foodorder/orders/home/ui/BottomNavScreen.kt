package org.example.foodorder.orders.home.ui

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.example.foodorder.orders.home.state.HomeState
import org.example.foodorder.orders.home.state.OrderState
import org.example.foodorder.orders.home.viewmodel.HomeViewModel
import org.example.foodorder.orders.home.viewmodel.OrderViewModel
import org.example.foodorder.profile.ui.ProfileScreen

@Composable
fun BottomNavRoute(
    homeViewModel: HomeViewModel,
    orderViewModel: OrderViewModel,
    onTapRestaurant: (Int) -> Unit,
    onTapChangePassword: () -> Unit,
    onTapAboutUs: () -> Unit,
    onTapCart: () -> Unit
) {

    val homeState by homeViewModel.state.collectAsStateWithLifecycle()
    val orderState by orderViewModel.state.collectAsStateWithLifecycle()

    BottomNavScreen(
        homeState = homeState,
        orderState = orderState,
        onTapFood = onTapRestaurant,
        onTapChangePassword = onTapChangePassword,
        onTapAboutUs = onTapAboutUs,
        onTapCart = onTapCart
    )
}


@Composable
fun BottomNavScreen(
    homeState: HomeState,
    orderState: OrderState,
    onTapFood: (Int) -> Unit,
    onTapChangePassword: () -> Unit,
    onTapAboutUs: () -> Unit,
    onTapCart: () -> Unit,
) {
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
            HomeScreen(homeState = homeState, onTapFood = onTapFood, onTapCart = onTapCart)
        } else if (selectedItem == "Orders") {
            OrderScreen(orderState = orderState)
        } else {
            ProfileScreen(onTapChangePassword = onTapChangePassword, onTapAboutUs = onTapAboutUs)
        }
    }

}