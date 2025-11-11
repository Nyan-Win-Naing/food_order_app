package org.example.foodorder.orders.cart.state

import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

enum class CartStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

enum class SelectedAdrPayStatus {
    INITIAL,
    SUCCESS,
    ERROR,
}

data class CartState(
    val cartStatus: CartStatus = CartStatus.INITIAL,
    val selectedAdrPayStatus: SelectedAdrPayStatus = SelectedAdrPayStatus.INITIAL,
    val cartList: List<FoodItemVO> = listOf<FoodItemVO>(),
    val error: String = "",
    val totalPrice: Double = 0.0,
    val selectedAddress: DeliveryAddressVO? = null,
    val selectedPayment: PaymentMethodVO? = null,
)