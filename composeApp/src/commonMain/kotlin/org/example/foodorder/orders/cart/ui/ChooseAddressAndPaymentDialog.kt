package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.orders.cart.state.CartState
import org.example.foodorder.orders.cart.state.GetDeliAddressesAndPaymentsState
import org.example.foodorder.orders.cart.state.SelectedAdrPayStatus
import org.example.foodorder.orders.cart.viewmodel.CartViewModel
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Composable
fun ChooseAddressAndPaymentDialog(
    cartViewModel: CartViewModel,
    onDismissRequest: () -> Unit,
    deliveryAddressList: List<DeliveryAddressVO>,
    paymentMethodList: List<PaymentMethodVO>,
    onTapAddNew: () -> Unit,
    onTapContinue: () -> Unit,
    cartState: CartState,
) {
    Dialog(
        properties = DialogProperties(usePlatformDefaultWidth = false),
        onDismissRequest = onDismissRequest
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(color = Color.White)
                .padding(horizontal = MARGIN_MEDIUM_2, vertical = MARGIN_MEDIUM_2)
        ) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
                item {
                    DescriptionSectionView(onDismissRequest = onDismissRequest)
                }

                item {
                    DeliveryAddressListView(
                        deliAddressList = deliveryAddressList,
                        cartViewModel = cartViewModel,
                        chosenAddress = cartState.selectedAddress,
                    )
                }

                item {
                    PaymentListView(
                        paymentList = paymentMethodList,
                        viewModel = cartViewModel,
                        chosenPayment = cartState.selectedPayment,
                    )
                }

                item {
                    if(cartState.selectedAdrPayStatus == SelectedAdrPayStatus.ERROR) {
                        Text(
                            "You must select address and payment method to continue",
                            color = PRIMARY_COLOR,
                            fontSize = TEXT_REGULAR,
                        )
                    }
                }

                item {
                    ChooseAddressAndPaymentDialogButtonSectionView(
                        onTapAddNew = {
                            onTapAddNew()
                        },
                        onTapContinue = onTapContinue,
                    )
                }
            }
        }
    }
}

@Composable
fun ChooseAddressAndPaymentDialogButtonSectionView(
    onTapAddNew: () -> Unit,
    onTapContinue: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
    ) {
        AddNewButton(
            modifier = Modifier.weight(weight = 1f),
            onTap = {
                onTapAddNew()
            },
            label = "Add New",
            backgroundColor = Color.Gray,
        )
        AddNewButton(
            modifier = Modifier.weight(weight = 1f),
            onTap = {
                onTapContinue()
            },
            label = "Continue",
            backgroundColor = PRIMARY_COLOR,
        )
    }
}

@Composable
fun AddNewButton(modifier: Modifier, onTap: () -> Unit, label: String, backgroundColor: Color) {
    val haptic = LocalHapticFeedback.current
    Button(
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
        ),
        shape = RoundedCornerShape(size = MARGIN_MEDIUM),
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            onTap()
        }
    ) {
        Text(
            label,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
fun DescriptionSectionView(onDismissRequest: () -> Unit) {
    Column {
        IconButton(
            onClick = onDismissRequest
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(MARGIN_XLARGE)
            )
        }

        Spacer(modifier = Modifier.height(MARGIN_SMALL))

        Text(
            "You have recent delivery addresses and payment methods information. Choose the existing one or create a new information.",
            fontSize = TEXT_REGULAR,
            color = Color.DarkGray
        )
    }
}