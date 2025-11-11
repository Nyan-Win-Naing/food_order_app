package org.example.foodorder.orders.home.state

import org.example.foodorder.orders.data.vos.OrderVO

enum class OrderStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR
}

data class OrderState(
    val orderStatus: OrderStatus = OrderStatus.INITIAL,
    val orderList: List<OrderVO>? = listOf<OrderVO>(),
    val error: String = "",
)