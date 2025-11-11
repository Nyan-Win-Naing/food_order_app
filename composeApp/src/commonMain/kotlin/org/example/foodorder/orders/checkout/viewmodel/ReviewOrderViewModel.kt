package org.example.foodorder.orders.checkout.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.checkout.state.CheckoutState
import org.example.foodorder.orders.checkout.state.ReviewOrderState
import org.example.foodorder.orders.checkout.state.ReviewOrderStatus
import org.example.foodorder.orders.data.OrderRepository

class ReviewOrderViewModel : ViewModel() {

    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(ReviewOrderState())

    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    reviewOrderStatus = ReviewOrderStatus.LOADING
                )
            }


            println("Deli Addresses from DB is ===> ${orderRepository.getAllDeliAddress()} and Payment from db is ===> ${orderRepository.getAllPaymentsFromDb()}")
            val cartList = orderRepository.getAllFoodItemsFromDb()
            val deliAddress = orderRepository.getAllDeliAddress().first()
            val payment = orderRepository.getAllPaymentsFromDb().first()

            val priceList = cartList.map { cart -> (cart.quantity ?: 0) * (cart.price) }
            val totalPrice = priceList.reduce { p1, p2 -> p1 + p2 }

            _state.update {
                it.copy(
                    reviewOrderStatus = ReviewOrderStatus.SUCCESS,
                    cartList = cartList,
                    deliveryAddress = deliAddress,
                    payment = payment,
                    totalPrice = totalPrice
                )
            }
        }
    }
}