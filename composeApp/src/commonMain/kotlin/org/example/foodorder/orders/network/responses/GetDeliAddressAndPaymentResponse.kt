package org.example.foodorder.orders.network.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Serializable
data class GetDeliAddressAndPaymentResponse(
    @SerialName("payment_methods")
    val paymentMethods: List<PaymentMethodVO>,

    @SerialName("delivery_addresses")
    val deliAddresses: List<DeliveryAddressVO>
)