package org.example.foodorder.orders.checkout.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.checkout.state.SubmitOrderState
import org.example.foodorder.orders.checkout.state.SubmitOrderStatus
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.network.responses.FoodItemRequest
import org.example.foodorder.orders.network.responses.SubmitOrderRequest

class SubmitOrderViewModel: ViewModel() {
    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(SubmitOrderState())

    val state = _state.asStateFlow()

    fun submitOrder(cartList: List<FoodItemVO>, addressId: Int, paymentId: Int) {
        _state.update { it.copy(submitOrderStatus = SubmitOrderStatus.LOADING) }

        viewModelScope.launch {
            try {
                val foodItems = cartList.map { cart ->
                    FoodItemRequest(id = cart.id, quantity = cart.quantity ?: 0)
                }
//                val paymentId = orderRepository.getAllPaymentsFromDb().first().id ?: 0
//                val addressId = orderRepository.getAllDeliAddress().first().id ?: 0

                println("Payment ID is ===> $paymentId, address id is ===> $addressId and food items are $foodItems")

                val submitOrderRequest = SubmitOrderRequest(
                    paymentMethodId = paymentId,
                    deliveryAddressId = addressId,
                    foodItems = foodItems
                )
                val submitOrderResponse = orderRepository.submitOrder(submitOrderRequest = submitOrderRequest)


                orderRepository.removeAllFoodItemsFromCart()
                _state.update {
                    it.copy(
                        submitOrderStatus = SubmitOrderStatus.SUCCESS,
                        submitOrderResponse = submitOrderResponse
                    )
                }
            } catch(e: Exception) {
                _state.update {
                    it.copy(
                        submitOrderStatus = SubmitOrderStatus.ERROR,
                        error = e.message ?: "",
                    )
                }
            }
        }
    }

    fun resetSubmitOrderStatus() {
        _state.update { it.copy(submitOrderStatus = SubmitOrderStatus.INITIAL) }
    }

}