package org.example.foodorder.orders.checkout.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.checkout.state.CheckoutState
import org.example.foodorder.orders.checkout.state.CheckoutStatus
import org.example.foodorder.orders.checkout.ui.DeliveryAddress
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO
import org.example.foodorder.orders.home.state.HomeState
import org.example.foodorder.orders.home.state.HomeStatus
import org.example.foodorder.orders.network.responses.PaymentAndAddressResponse

class CheckoutViewModel : ViewModel() {
    val orderRepository = OrderRepository

    private val _state = MutableStateFlow(CheckoutState())

    val state = _state.asStateFlow()

    fun onPlaceHolder(
        cardNumber: String,
        expiryDate: String,
        cvv: String,
        name: String,
        address: String,
    ) {
        _state.update {
            it.copy(
                checkoutStatus = CheckoutStatus.LOADING
            )
        }

        viewModelScope.launch {
            try {
                val deliveryAddress = DeliveryAddressVO(streetAddress = address)
                val paymentMethod = PaymentMethodVO(
                    cardNumber = cardNumber,
                    expiryDate = expiryDate,
                    cvv = if(cvv.isNotEmpty()) cvv.toInt() else 0,
                    nameOnCard = name,
                )
                println("Delivery Address is ====> $deliveryAddress and payment method is ====> $paymentMethod")
                val paymentAndAddressResponse = orderRepository.addPaymentAndDeliveryAddress(
                    paymentAndAddressResponse = PaymentAndAddressResponse(
                        deliveryAddress = deliveryAddress,
                        paymentMethod = paymentMethod,
                    ),
                )

                println("Payment Method And Address Success =====> $paymentAndAddressResponse")

                _state.update {
                    it.copy(
                        checkoutStatus = CheckoutStatus.SUCCESS,
                        paymentAndAddressResponse = paymentAndAddressResponse,
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        checkoutStatus = CheckoutStatus.ERROR,
                        error = e.message ?: "Place Order Failed",
                    )
                }
            }
        }
    }
}