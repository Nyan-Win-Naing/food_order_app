package org.example.foodorder.orders.checkout.state

import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

enum class ReviewOrderStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class ReviewOrderState(
    val reviewOrderStatus: ReviewOrderStatus = ReviewOrderStatus.INITIAL,
    val cartList: List<FoodItemVO> = listOf<FoodItemVO>(),
    val deliveryAddress: DeliveryAddressVO? = null,
    val payment: PaymentMethodVO? = null,
    val totalPrice: Double = 0.0,
    val error: String = "",
)