package org.example.foodorder.orders.home.state

import org.example.foodorder.orders.data.vos.RestaurantVO

enum class HomeStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class HomeState(
    val homeStatus: HomeStatus = HomeStatus.INITIAL,
    val restaurantList: List<RestaurantVO> = listOf(),
    val error: String= "",
)