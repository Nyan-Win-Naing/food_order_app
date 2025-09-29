package org.example.foodorder.orders.checkout.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_XXLARGE
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CheckoutScreen(onTapBack: () -> Unit, onTapReviewOrder: () -> Unit) {


    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Checkout",
                onTapBack = {
                    onTapBack();
                },
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM_2,
                ),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
            ) {
                item {
                    PaymentDetail()
                }

                item {
                    DeliveryAddress()
                }

                item {
                    SaveForFutureView()
                }
            }

            ButtonView(
                label = "Place Order",
                onClick = {
                    onTapReviewOrder();
                },
                modifier = Modifier.fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .offset(y = -MARGIN_MEDIUM_2).padding(horizontal = MARGIN_MEDIUM_2),
            )
        }
    }
}

@Composable
fun SaveForFutureView() {

    var checked by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            "Save for future use",
            fontSize = TEXT_REGULAR,
        )
        Switch(
            checked = checked,
            colors = SwitchDefaults.colors(
                checkedTrackColor = PRIMARY_COLOR
            ),
            onCheckedChange = {
                checked = it
            }
        )
    }
}

@Composable
fun DeliveryAddress() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        CheckoutTitleText("Delivery Address")
        TextFieldView(hintText = "Full  Address", minLine = 5)
    }
}

@Composable
fun PaymentDetail() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        CheckoutTitleText("Payment Details")
        TextFieldView(hintText = "Card Number")
        Row(horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
            Box(
                modifier = Modifier.weight(1f)
            ) {
                TextFieldView(hintText = "MM/YY")
            }
            Box(
                modifier = Modifier.weight(1f)
            ) {
                TextFieldView(hintText = "CVV")
            }
        }
        TextFieldView(hintText = "Name on Card")
    }
}

@Composable
fun CheckoutTitleText(title: String) {
    Text(
        title,
        fontWeight = FontWeight.Bold,
        fontSize = TEXT_REGULAR_2X,
    )
}

@Preview
@Composable
fun CheckoutScreenPreview() {
    CheckoutScreen(onTapBack = {}, onTapReviewOrder = {})
}