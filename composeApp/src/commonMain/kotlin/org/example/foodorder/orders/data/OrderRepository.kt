package org.example.foodorder.orders.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.example.foodorder.core.persistence.AppDatabaseProvider
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.OrderVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO
import org.example.foodorder.orders.data.vos.RestaurantVO
import org.example.foodorder.orders.network.api_service.OrderApiService
import org.example.foodorder.orders.network.api_service.impls.OrderApiServiceImpl
import org.example.foodorder.orders.network.responses.GetDeliAddressAndPaymentResponse
import org.example.foodorder.orders.network.responses.PaymentAndAddressResponse
import org.example.foodorder.orders.network.responses.SubmitOrderRequest
import org.example.foodorder.orders.network.responses.SubmitOrderResponse

object OrderRepository {
    val orderApiService: OrderApiService = OrderApiServiceImpl

    val appDatabase = AppDatabaseProvider.appDatabase

    suspend fun getAllRestaurants(): List<RestaurantVO> {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.getAllRestaurants()
            return@withContext response ?: listOf()
        }
    }

    suspend fun getRestaurantDetail(restaurantId: Int): RestaurantVO? {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.getRestaurantDetails(restaurantId)
            return@withContext response
        }
    }

    suspend fun getAllFoodItemsFromDb(): List<FoodItemVO> {
        return appDatabase.cartDao().getAllFoodItems()
    }

    suspend fun addPaymentAndDeliveryAddress(paymentAndAddressResponse: PaymentAndAddressResponse): PaymentAndAddressResponse? {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.addDeliAddressAndPaymentMethod(paymentAndAddressResponse)

            launch {
                response?.deliveryAddress?.let {
                    appDatabase.deliAddressDao().deleteAllDeliAddresses()
                    appDatabase.deliAddressDao()
                        .insertSingleDeliAddress(address = response.deliveryAddress)
                }

                response?.paymentMethod?.let {
                    appDatabase.paymentMethodDao().deleteAllPaymentMethods()
                    appDatabase.paymentMethodDao()
                        .insertSinglePaymentMethod(paymentMethod = response.paymentMethod)
                }
            }


            return@withContext response
        }
    }

    suspend fun getDeliAddressesAndPaymentMethods(): GetDeliAddressAndPaymentResponse? {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.getDeliAddressAndPaymentMethods()
            return@withContext response
        }
    }

    suspend fun submitOrder(submitOrderRequest: SubmitOrderRequest): SubmitOrderResponse? {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.submitOrder(submitOrderRequest)
            return@withContext response
        }
    }

    suspend fun getOrders(): List<OrderVO> {
        return withContext(Dispatchers.IO) {
            val response = orderApiService.getOrders()
            return@withContext response ?: listOf()
        }
    }

    suspend fun saveSingleFoodItemToDb(foodItemVO: FoodItemVO) {
        appDatabase.cartDao().insertSingleFoodItem(foodItemVO);
    }

    suspend fun removeFoodItemFromDb(foodItemId: Int) {
        appDatabase.cartDao().deleteFoodItemById(foodItemId)
    }

    suspend fun removeAllFoodItemsFromCart() {
        appDatabase.cartDao().deleteAllFoodItems()
    }

    suspend fun saveDeliAddressToDb(address: DeliveryAddressVO) {
        appDatabase.deliAddressDao().insertSingleDeliAddress(address = address)
    }

    suspend fun getAllDeliAddress(): List<DeliveryAddressVO> {
        return appDatabase.deliAddressDao().getAllDeliAddresses()
    }

    suspend fun deleteDeliAddress() {
        appDatabase.deliAddressDao().deleteAllDeliAddresses()
    }

    suspend fun savePaymentMethodToDb(payment: PaymentMethodVO) {
        appDatabase.paymentMethodDao().insertSinglePaymentMethod(payment)
    }

    suspend fun getAllPaymentsFromDb(): List<PaymentMethodVO> {
        return appDatabase.paymentMethodDao().getAllPaymentMethods()
    }

    suspend fun deleteAllPaymentMethods() {
        appDatabase.paymentMethodDao().deleteAllPaymentMethods()
    }
}