package org.example.foodorder.orders.checkout.state

import org.example.foodorder.orders.network.responses.PaymentAndAddressResponse

enum class CheckoutStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class CheckoutState(
    val checkoutStatus: CheckoutStatus = CheckoutStatus.INITIAL,
    val paymentAndAddressResponse: PaymentAndAddressResponse? = null,
    val error: String? = null,
)