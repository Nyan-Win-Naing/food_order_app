package org.example.foodorder.orders.network.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Serializable
data class SubmitOrderResponse(
    @SerialName("id")
    val id: Int,

    @SerialName("order_number")
    val order: String,

    @SerialName("total_cost")
    val totalCost: Double,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("updated_at")
    val updatedAt: String,

    @SerialName("delivery_address")
    val deliAddress: DeliveryAddressVO,

    @SerialName("payment_method")
    val paymentMethod: PaymentMethodVO,

    @SerialName("food_items")
    val foodItemList: List<FoodItemVO>,
)