package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CartScreen(onTapBack: () -> Unit, onTapPlaceOrder: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Cart",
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
                items((1..3).toList()) {
                    CartItemView()
                }

                item {
                    HorizontalDivider(
                        color = Color.Black.copy(alpha = 0.1f),
                        modifier = Modifier.padding(vertical = MARGIN_MEDIUM_2)
                    )
                }

                item {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Total", fontWeight = FontWeight.Bold, fontSize = TEXT_REGULAR_3X)
                        Text("$23.96", fontWeight = FontWeight.Bold, fontSize = TEXT_REGULAR_3X)
                    }
                }


                item {
                    ButtonView(
                        label = "Place Order",
                        onClick = {
                            onTapPlaceOrder()
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}


@Composable
@Preview
fun CartScreenPreview() {
    CartScreen(onTapBack = {}, onTapPlaceOrder = {})
}