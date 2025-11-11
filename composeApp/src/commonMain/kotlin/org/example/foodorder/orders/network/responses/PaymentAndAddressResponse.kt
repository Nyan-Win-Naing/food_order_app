package org.example.foodorder.orders.network.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Serializable
data class PaymentAndAddressResponse(
    @SerialName("delivery_address")
    val deliveryAddress: DeliveryAddressVO,

    @SerialName("payment_method")
    val paymentMethod: PaymentMethodVO,
)