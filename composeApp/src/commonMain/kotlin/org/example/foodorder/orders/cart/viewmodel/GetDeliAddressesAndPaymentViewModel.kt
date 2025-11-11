package org.example.foodorder.orders.cart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.cart.state.GetDeliAddressesAndPaymentsState
import org.example.foodorder.orders.cart.state.GetDeliAddressesAndPaymentsStatus
import org.example.foodorder.orders.data.OrderRepository

class GetDeliAddressesAndPaymentViewModel : ViewModel() {
    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(GetDeliAddressesAndPaymentsState())

    val state = _state.asStateFlow()

    fun getDeliAddressAndPaymentList() {

        _state.update {
            it.copy(
                getDeliAddressesAndPaymentsStatus = GetDeliAddressesAndPaymentsStatus.LOADING,
            )
        }

        viewModelScope.launch {
            try {
                val response = orderRepository.getDeliAddressesAndPaymentMethods()
                _state.update {
                    it.copy(
                        getDeliAddressesAndPaymentsStatus = GetDeliAddressesAndPaymentsStatus.SUCCESS,
                        deliAddressList = response?.deliAddresses ?: listOf(),
                        paymentList = response?.paymentMethods ?: listOf()
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        getDeliAddressesAndPaymentsStatus = GetDeliAddressesAndPaymentsStatus.ERROR,
                        error = e.message.toString()
                    )
                }
            }
        }
    }

    fun resetState() {
        _state.update {
            it.copy(
                getDeliAddressesAndPaymentsStatus = GetDeliAddressesAndPaymentsStatus.INITIAL,
            )
        }
    }
}