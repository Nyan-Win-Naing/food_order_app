package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.orders.cart.viewmodel.CartViewModel
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Composable
fun PaymentListView(
    paymentList: List<PaymentMethodVO>,
    viewModel: CartViewModel,
    chosenPayment: PaymentMethodVO?,
) {
    Column {
        Text("Payment Methods", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))
        paymentList.forEach { paymentMethod ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = MARGIN_CARD_MEDIUM_2)
            ) {
                RadioButton(
                    selected = paymentMethod.id == chosenPayment?.id,
                    colors = RadioButtonDefaults.colors(
                        selectedColor = PRIMARY_COLOR,
                    ),
                    onClick = {
                        viewModel.onSelectPayment(paymentMethod)
                    }
                )

                Spacer(modifier = Modifier.width(MARGIN_SMALL))

                Column(
                    modifier = Modifier.clickable {
                        viewModel.onSelectPayment(paymentMethod)
                    },
                ) {
                    Text(paymentMethod.cardNumber, fontSize = TEXT_REGULAR)
                    Row(horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)) {
                        Text(
                            "Expiry Date: ",
                            fontSize = TEXT_REGULAR,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            paymentMethod.cvv.toString(),
                            fontSize = TEXT_REGULAR,
                        )

                    }
                }
            }
        }
    }
}