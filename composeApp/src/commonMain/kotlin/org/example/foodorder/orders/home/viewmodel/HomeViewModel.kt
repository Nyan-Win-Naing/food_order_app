package org.example.foodorder.orders.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.home.state.HomeState
import org.example.foodorder.orders.home.state.HomeStatus

class HomeViewModel : ViewModel() {
    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(HomeState())

    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update {
                it.copy(homeStatus = HomeStatus.LOADING)
            }
            try {
                val restaurantList = orderRepository.getAllRestaurants()

                _state.update {
                    it.copy(homeStatus = HomeStatus.SUCCESS, restaurantList = restaurantList)
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(error = e.message ?: "", homeStatus = HomeStatus.ERROR)
                }
            }
        }
    }
}