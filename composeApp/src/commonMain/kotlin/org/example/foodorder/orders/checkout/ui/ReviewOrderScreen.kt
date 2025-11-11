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
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.card
import kotlinx.coroutines.launch
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.orders.checkout.state.ReviewOrderState
import org.example.foodorder.orders.checkout.state.ReviewOrderStatus
import org.example.foodorder.orders.checkout.state.SubmitOrderState
import org.example.foodorder.orders.checkout.state.SubmitOrderStatus
import org.example.foodorder.orders.checkout.viewmodel.ReviewOrderViewModel
import org.example.foodorder.orders.checkout.viewmodel.SubmitOrderViewModel
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ReviewOrderRoute(
    reviewOrderViewModel: ReviewOrderViewModel,
    submitOrderViewModel: SubmitOrderViewModel,
    onTapBack: () -> Unit,
    navigateConfirmedOrder: () -> Unit
) {

    val reviewOrderState by reviewOrderViewModel.state.collectAsStateWithLifecycle()
    val submitOrderState by submitOrderViewModel.state.collectAsStateWithLifecycle()

    ReviewOrderScreen(
        state = reviewOrderState,
        onTapBack = onTapBack,
        navigateConfirmedOrder = navigateConfirmedOrder,
        submitOrderState = submitOrderState,
        submitOrderViewModel = submitOrderViewModel,
    )
}

@Composable
fun ReviewOrderScreen(
    state: ReviewOrderState,
    submitOrderState: SubmitOrderState,
    submitOrderViewModel: SubmitOrderViewModel,
    onTapBack: () -> Unit,
    navigateConfirmedOrder: () -> Unit
) {

    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    if(submitOrderState.submitOrderStatus == SubmitOrderStatus.ERROR) {
        scope.launch {
            snackBarHostState.showSnackbar(message = submitOrderState.error)
        }
    }

    if(submitOrderState.submitOrderStatus == SubmitOrderStatus.SUCCESS) {
        submitOrderViewModel.resetSubmitOrderStatus()
        navigateConfirmedOrder()
    }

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
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
    ) { innerPadding ->
        /// Loading
        if (state.reviewOrderStatus == ReviewOrderStatus.LOADING) {
            Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                CircularProgressIndicator(
                    modifier = Modifier.align(alignment = Alignment.Center),
                    color = PRIMARY_COLOR,
                )
            }
        }

        /// Success
        if (state.reviewOrderStatus == ReviewOrderStatus.SUCCESS) {
            Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                LazyColumn(
                    contentPadding = PaddingValues(
                        horizontal = MARGIN_MEDIUM_2,
                        vertical = MARGIN_MEDIUM,
                    ),
                    verticalArrangement = Arrangement.spacedBy(MARGIN_LARGE)
                ) {
                    item {
                        OrderSummary(cartList = state.cartList)
                    }

                    item {
                        DeliveryAddressView(deliveryAddress = state.deliveryAddress)
                    }

                    item {
                        PaymentMethod(payment = state.payment)
                    }

                    item {
                        OrderTotal(totalPrice = state.totalPrice)
                    }
                }

                ButtonView(
                    label = if (submitOrderState.submitOrderStatus == SubmitOrderStatus.LOADING) "Loading...." else "Confirm Order",
                    onClick = {
//                        navigateConfirmedOrder()
                        if(submitOrderState.submitOrderStatus == SubmitOrderStatus.LOADING) {
                            return@ButtonView;
                        }
                        submitOrderViewModel.submitOrder(
                            cartList = state.cartList,
                            addressId = state.deliveryAddress?.id ?: 0,
                            paymentId = state.payment?.id ?: 0
                        )
                    },
                    modifier = Modifier.align(Alignment.BottomEnd).offset(y = -MARGIN_MEDIUM_2)
                        .padding(horizontal = MARGIN_MEDIUM_2).fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun OrderTotal(totalPrice: Double) {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        Text(
            "Order Total",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total", fontSize = TEXT_REGULAR, color = BOTTOM_NAV_UNSELECTED_COLOR)
            Text("$${totalPrice}", fontSize = TEXT_REGULAR)
        }
    }
}

@Composable
fun PaymentMethod(payment: PaymentMethodVO?) {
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
                Text((payment?.cardNumber ?: 0).toString(), fontSize = TEXT_REGULAR)
            }
        }
    }
}

@Composable
fun DeliveryAddressView(deliveryAddress: DeliveryAddressVO?) {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        Text(
            "Delivery Address",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )

        Column {
            Text("Home", fontWeight = FontWeight.SemiBold, fontSize = TEXT_REGULAR)
            Text(
                deliveryAddress?.streetAddress ?: "",
                color = BOTTOM_NAV_UNSELECTED_COLOR,
                fontSize = TEXT_REGULAR
            )
        }
    }
}

@Composable
fun OrderSummary(cartList: List<FoodItemVO>) {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        Text(
            "Order Summary",
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_2X,
        )

        cartList.forEach { cart ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OrderImageView(imageUrl = cart.imageUrl)
                Column(modifier = Modifier.weight(1f)) {
                    Text(cart.name, fontSize = TEXT_REGULAR)
                    Text("${cart.quantity ?: 0}x", fontSize = TEXT_REGULAR)
                }
                Text("$${cart.price}", fontSize = TEXT_REGULAR)
            }
        }
    }
}

@Composable
fun OrderImageView(imageUrl: String) {
    SubcomposeAsyncImage(
        model = ImageRequest.Builder(LocalPlatformContext.current)
            .data(imageUrl)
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