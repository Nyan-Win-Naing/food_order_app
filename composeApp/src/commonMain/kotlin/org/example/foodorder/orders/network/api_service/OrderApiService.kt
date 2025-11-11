package org.example.foodorder.orders.network.api_service

import org.example.foodorder.orders.data.vos.OrderVO
import org.example.foodorder.orders.data.vos.RestaurantVO
import org.example.foodorder.orders.network.responses.GetDeliAddressAndPaymentResponse
import org.example.foodorder.orders.network.responses.PaymentAndAddressResponse
import org.example.foodorder.orders.network.responses.SubmitOrderRequest
import org.example.foodorder.orders.network.responses.SubmitOrderResponse

interface OrderApiService {
    suspend fun getAllRestaurants(): List<RestaurantVO>?

    suspend fun getRestaurantDetails(restaurantId: Int): RestaurantVO?

    suspend fun addDeliAddressAndPaymentMethod(paymentAndAddressResponse: PaymentAndAddressResponse): PaymentAndAddressResponse?

    suspend fun getDeliAddressAndPaymentMethods(): GetDeliAddressAndPaymentResponse?

    suspend fun submitOrder(submitOrderRequest: SubmitOrderRequest): SubmitOrderResponse?

    suspend fun getOrders(): List<OrderVO>?

}