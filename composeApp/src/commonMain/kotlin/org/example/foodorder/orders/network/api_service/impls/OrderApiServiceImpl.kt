package org.example.foodorder.orders.network.api_service.impls

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpHeaders
import kotlinx.coroutines.async
import org.example.foodorder.auth.data.AuthRepository
import org.example.foodorder.core.network.HttpClientProvider
import org.example.foodorder.core.network.transformResult
import org.example.foodorder.core.utils.ADD_DELI_ADDRESS_AND_PAYMENT_METHOD
import org.example.foodorder.core.utils.GET_ALL_RESTAURANTS
import org.example.foodorder.core.utils.GET_DELI_ADDRESS_AND_PAYMENT_METHOD
import org.example.foodorder.core.utils.GET_ORDERS
import org.example.foodorder.core.utils.RESTAURANT_DETAIL
import org.example.foodorder.core.utils.SUBMIT_ORDER
import org.example.foodorder.orders.data.vos.OrderVO
import org.example.foodorder.orders.data.vos.RestaurantVO
import org.example.foodorder.orders.network.api_service.OrderApiService
import org.example.foodorder.orders.network.responses.GetDeliAddressAndPaymentResponse
import org.example.foodorder.orders.network.responses.PaymentAndAddressResponse
import org.example.foodorder.orders.network.responses.SubmitOrderRequest
import org.example.foodorder.orders.network.responses.SubmitOrderResponse

object OrderApiServiceImpl : OrderApiService {

    val authRepository = AuthRepository

    override suspend fun getAllRestaurants(): List<RestaurantVO>? {
        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        println("Access Token is =====> $accessToken")
        val httpResponse = HttpClientProvider.httpClient.get(GET_ALL_RESTAURANTS) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }

        return transformResult<List<RestaurantVO>?>(httpResponse)
    }

    override suspend fun getRestaurantDetails(restaurantId: Int): RestaurantVO? {
        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        val httpResponse = HttpClientProvider.httpClient.get("$RESTAURANT_DETAIL/$restaurantId") {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }

        println("Response is ======> $httpResponse")
        return transformResult<RestaurantVO?>(httpResponse)
    }

    override suspend fun addDeliAddressAndPaymentMethod(paymentAndAddressResponse: PaymentAndAddressResponse): PaymentAndAddressResponse? {

        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        val httpResponse = HttpClientProvider.httpClient.post(ADD_DELI_ADDRESS_AND_PAYMENT_METHOD) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
            setBody(paymentAndAddressResponse)
        }

        return transformResult<PaymentAndAddressResponse?>(httpResponse)
    }

    override suspend fun getDeliAddressAndPaymentMethods(): GetDeliAddressAndPaymentResponse? {
        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        val httpResponse = HttpClientProvider.httpClient.get(GET_DELI_ADDRESS_AND_PAYMENT_METHOD) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }

        return transformResult<GetDeliAddressAndPaymentResponse?>(httpResponse)
    }

    override suspend fun submitOrder(submitOrderRequest: SubmitOrderRequest): SubmitOrderResponse? {
        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        val httpResponse = HttpClientProvider.httpClient.post(SUBMIT_ORDER) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
            setBody(submitOrderRequest)
        }

        return transformResult<SubmitOrderResponse?>(httpResponse)
    }

    override suspend fun getOrders(): List<OrderVO>? {
        val currentUser = authRepository.getCurrentUser()
        val accessToken = currentUser?.accessToken ?: ""

        val httpResponse = HttpClientProvider.httpClient.get(GET_ORDERS) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }

        return transformResult<List<OrderVO>>(httpResponse)
    }
}