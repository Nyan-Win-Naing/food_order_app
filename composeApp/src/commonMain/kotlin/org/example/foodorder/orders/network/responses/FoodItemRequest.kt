package org.example.foodorder.orders.network.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FoodItemRequest(
    @SerialName("id")
    val id: Int,

    @SerialName("quantity")
    val quantity: Int,
)