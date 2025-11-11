package org.example.foodorder.orders.cart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.cart.state.CartState
import org.example.foodorder.orders.cart.state.CartStatus
import org.example.foodorder.orders.cart.state.SelectedAdrPayStatus
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

class CartViewModel : ViewModel() {
    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(CartState())

    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    cartStatus = CartStatus.LOADING
                )
            }

            try {
                val cartList: List<FoodItemVO> = orderRepository.getAllFoodItemsFromDb()
                _state.update {
                    it.copy(
                        cartStatus = CartStatus.SUCCESS,
                        cartList = cartList,
                        totalPrice = calculateTotalPrice(cartList)
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        cartStatus = CartStatus.ERROR,
                        error = e.message.toString()
                    )
                }
            }
        }
    }

    private fun calculateTotalPrice(cartList: List<FoodItemVO>): Double {
        val totalPricesPerItem =
            cartList.map { foodItem -> (foodItem.quantity ?: 0) * foodItem.price }
        if (totalPricesPerItem.count() > 0) {
            return totalPricesPerItem.reduce { p1, p2 ->
                p1 + p2
            }
        } else {
            return 0.0;
        }
    }

    fun onTapAdd(foodItem: FoodItemVO) {
        viewModelScope.launch {
            val cartFromDb: List<FoodItemVO> = orderRepository.getAllFoodItemsFromDb()

            val syncedCartList = cartFromDb.map {
                var updatedCartItem = it
                if (it.id == foodItem.id) {
                    updatedCartItem = it.copy(quantity = (it.quantity ?: 0) + 1)
                    orderRepository.saveSingleFoodItemToDb(foodItemVO = updatedCartItem)
                }
                return@map updatedCartItem
            }

            _state.update {
                it.copy(
                    cartStatus = CartStatus.SUCCESS,
                    cartList = syncedCartList,
                    totalPrice = calculateTotalPrice(syncedCartList)
                )
            }
        }
    }

    fun onTapRemove(foodItem: FoodItemVO) {
        viewModelScope.launch {
            val cartFromDb: List<FoodItemVO> = orderRepository.getAllFoodItemsFromDb()

            val syncedCartList = cartFromDb.map {
                var updatedCartItem = it
                if (it.id == foodItem.id) {
                    if ((it.quantity ?: 0) > 0) {
                        updatedCartItem = it.copy(quantity = (it.quantity ?: 0) - 1)

                        if ((updatedCartItem.quantity ?: 0) > 0) {
                            orderRepository.saveSingleFoodItemToDb(foodItemVO = updatedCartItem)
                        } else {
                            orderRepository.removeFoodItemFromDb(foodItemId = updatedCartItem.id)
                        }
                    }

                }
                return@map updatedCartItem
            }.filter { foodItemVO ->
                (foodItemVO.quantity ?: 0) != 0
            }

            _state.update {
                it.copy(
                    cartStatus = CartStatus.SUCCESS,
                    cartList = syncedCartList,
                    totalPrice = calculateTotalPrice(syncedCartList),
                )
            }
        }
    }

    fun onSelectAddress(address: DeliveryAddressVO) {
        _state.update {
            it.copy(
                selectedAddress = address,
            )
        }
    }

    fun onSelectPayment(payment: PaymentMethodVO) {
        _state.update {
            it.copy(
                selectedPayment = payment,
            )
        }
    }

    fun onTapContinue() {
        val selectedAddress = _state.value.selectedAddress
        val paymentMethod = _state.value.selectedPayment
        if (selectedAddress == null || paymentMethod == null) {
            _state.update {
                it.copy(
                    selectedAdrPayStatus = SelectedAdrPayStatus.ERROR,
                )
            }
            return;
        }
        viewModelScope.launch {
            orderRepository.deleteDeliAddress()
            orderRepository.saveDeliAddressToDb(address = selectedAddress)
            orderRepository.deleteAllPaymentMethods()
            orderRepository.savePaymentMethodToDb(payment = paymentMethod)
        }

        _state.update {
            it.copy(
                selectedAdrPayStatus = SelectedAdrPayStatus.SUCCESS,
            )
        }
    }

    fun resetSelectedAdrAndPaymentStatus() {
        _state.update {
            it.copy(
                selectedAdrPayStatus = SelectedAdrPayStatus.INITIAL,
            )
        }
    }
}