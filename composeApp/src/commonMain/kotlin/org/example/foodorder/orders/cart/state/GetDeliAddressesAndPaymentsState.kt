package org.example.foodorder.orders.cart.state

import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO
import org.example.foodorder.orders.network.responses.GetDeliAddressAndPaymentResponse

enum class GetDeliAddressesAndPaymentsStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class GetDeliAddressesAndPaymentsState(
    val getDeliAddressesAndPaymentsStatus: GetDeliAddressesAndPaymentsStatus = GetDeliAddressesAndPaymentsStatus.INITIAL,
    val deliAddressList: List<DeliveryAddressVO> = listOf<DeliveryAddressVO>(),
    val paymentList: List<PaymentMethodVO> = listOf<PaymentMethodVO>(),
    val error: String = "",
)