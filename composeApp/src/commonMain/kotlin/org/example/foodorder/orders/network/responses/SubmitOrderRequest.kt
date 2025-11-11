package org.example.foodorder.orders.network.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SubmitOrderRequest(
    @SerialName("payment_method_id")
    val paymentMethodId: Int,

    @SerialName("delivery_address_id")
    val deliveryAddressId: Int,

    @SerialName("food_items")
    val foodItems: List<FoodItemRequest>,
)