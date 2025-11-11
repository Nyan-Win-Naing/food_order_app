package org.example.foodorder.orders.checkout.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.order_confirmed
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun OrderConfirmedScreen(onTapBack: () -> Unit, backToHome: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Order Confirmed",
                onTapBack = {
                    backToHome()
                }
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                )
            ) {
                item {
                    Image(
                        painterResource(Res.drawable.order_confirmed),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_MEDIUM))
                            .fillMaxWidth().height(200.dp)
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))
                }

                item {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            "Your order is confirmed!",
                            fontWeight = FontWeight.Bold,
                            fontSize = TEXT_REGULAR_2X,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))
                        Text(
                            "Your order will be delivered in 30-45 minutes. You can track your order in the Orders tab.",
                            textAlign = TextAlign.Center,
                            fontSize = TEXT_REGULAR
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))
                }

                item {
                    ButtonView(
                        label = "Confirm",
                        onClick = {
                            backToHome()
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}