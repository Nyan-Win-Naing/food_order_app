package org.example.foodorder.orders.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.home.state.OrderState
import org.example.foodorder.orders.home.state.OrderStatus

class OrderViewModel : ViewModel() {

    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(OrderState())

    val state = _state.asStateFlow()

    init {
        _state.update { it.copy(orderStatus = OrderStatus.LOADING) }

        viewModelScope.launch {
            try {
                val orderList = orderRepository.getOrders()

                _state.update {
                    it.copy(
                        orderStatus = OrderStatus.SUCCESS,
                        orderList = orderList
                    )
                }
            } catch (e: Exception) {
                _state.update { it.copy(orderStatus = OrderStatus.ERROR, error = e.message ?: "") }
            }
        }
    }
}