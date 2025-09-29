package org.example.foodorder.orders.checkout.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.card
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ReviewOrderScreen(onTapBack: () -> Unit, onTapConfirmOrder: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Review Order",
                onTapBack = {
                    onTapBack()
                },
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM,
                ),
                verticalArrangement = Arrangement.spacedBy(MARGIN_LARGE)
            ) {
                item {
                    OrderSummary()
                }

                item {
                    DeliveryAddressView()
                }

                item {
                    PaymentMethod()
                }

                item {
                    OrderTotal()
                }
            }

            ButtonView(
                label = "Confirm Order",
                onClick = {
                    onTapConfirmOrder()
                },
                modifier = Modifier.align(Alignment.BottomEnd).offset(y = -MARGIN_MEDIUM_2)
                    .padding(horizontal = MARGIN_MEDIUM_2).fillMaxWidth()
            )
        }
    }
}

@Composable
fun OrderTotal() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        Text(
            "Order Total",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total", fontSize = TEXT_REGULAR, color = BOTTOM_NAV_UNSELECTED_COLOR)
            Text("$17.00", fontSize = TEXT_REGULAR)
        }
    }
}

@Composable
fun PaymentMethod() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        Text(
            "Payment Method",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)
        ) {
            Image(
                painterResource(Res.drawable.card),
                contentDescription = null,
                modifier = Modifier.size(MARGIN_XLARGE)
            )

            Column {
                Text("Credit Card", fontSize = TEXT_REGULAR)
                Text("789978788777", fontSize = TEXT_REGULAR)
            }
        }
    }
}

@Composable
fun DeliveryAddressView() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        Text(
            "Delivery Address",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )

        Column {
            Text("Home", fontWeight = FontWeight.SemiBold, fontSize = TEXT_REGULAR)
            Text(
                "123 Elm Street, Apt 4B",
                color = BOTTOM_NAV_UNSELECTED_COLOR,
                fontSize = TEXT_REGULAR
            )
        }
    }
}

@Composable
fun OrderSummary() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        Text(
            "Order Summary",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )

        (1..2).forEach { _ ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OrderImageView()
                Column(modifier = Modifier.weight(1f)) {
                    Text("Spicy Chicken Sandwich", fontSize = TEXT_REGULAR)
                    Text("1x", fontSize = TEXT_REGULAR)
                }
                Text("$12.99", fontSize = TEXT_REGULAR)
            }
        }
    }
}

@Composable
fun OrderImageView() {
    SubcomposeAsyncImage(
        model = ImageRequest.Builder(LocalPlatformContext.current)
            .data("https://dynamic-media-cdn.tripadvisor.com/media/photo-o/18/a2/06/58/burger-shop.jpg?w=900&h=500&s=1")
            .crossfade(3000).build(),
        contentDescription = null,
        contentScale = ContentScale.Crop,

        loading = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize(),
            ) {
                CircularProgressIndicator()
            }
        },

        error = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text("Cannot load image", color = Color.Red, fontSize = 16.sp)
            }
        },
        modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_MEDIUM)).width(60.dp)
            .height(60.dp)
    )
}

@Preview
@Composable
fun ReviewOrderPreview() {
    ReviewOrderScreen(onTapBack = {}, onTapConfirmOrder = {})
}