package org.example.foodorder.orders.checkout.state

import org.example.foodorder.orders.network.responses.SubmitOrderResponse

enum class SubmitOrderStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class SubmitOrderState(
    val submitOrderStatus: SubmitOrderStatus = SubmitOrderStatus.INITIAL,
    val submitOrderResponse: SubmitOrderResponse? = null,
    val error: String = "",
)