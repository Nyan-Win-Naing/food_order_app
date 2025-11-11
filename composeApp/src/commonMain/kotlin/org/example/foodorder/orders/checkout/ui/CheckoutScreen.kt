package org.example.foodorder.orders.checkout.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.example.foodorder.auth.state.LoginStatus
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.LoadingView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_XXLARGE
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.orders.checkout.state.CheckoutState
import org.example.foodorder.orders.checkout.state.CheckoutStatus
import org.example.foodorder.orders.checkout.viewmodel.CheckoutViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CheckoutRoute(
    viewModel: CheckoutViewModel,
    onTapBack: () -> Unit,
    onTapReviewOrder: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    CheckoutScreen(
        state = state,
        onTapBack = onTapBack,
        onTapReviewOrder = onTapReviewOrder,
        viewModel = viewModel
    )
}

@Composable
fun CheckoutScreen(
    viewModel: CheckoutViewModel,
    state: CheckoutState,
    onTapBack: () -> Unit,
    onTapReviewOrder: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    var cardNumber by mutableStateOf("")
    var expiryDate by mutableStateOf("")
    var cvv by mutableStateOf("")
    var name by mutableStateOf("")
    var fullAddress by mutableStateOf("")

    if (state.checkoutStatus == CheckoutStatus.ERROR) {
        scope.launch {
            snackBarHostState.showSnackbar(state.error.toString())
        }
    }

    if (state.checkoutStatus == CheckoutStatus.SUCCESS) {
//        onTapReviewOrder();
        scope.launch {
            snackBarHostState.showSnackbar("Order Place Success")
        }
    }



    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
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
            snackbarHost = {
                SnackbarHost(hostState = snackBarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = Color.Magenta,
                        contentColor = Color.White
                    )
                }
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
                        PaymentDetail(
                            cardNumber = cardNumber,
                            expiryDate = expiryDate,
                            cvv = cvv,
                            name = name,
                            onCardNumberChanged = { text ->
                                cardNumber = text
                            },
                            onExpiryChanged = { text ->
                                expiryDate = text
                            },
                            onCvvChanged = { text ->
                                cvv = text

                            },
                            onNameChanged = { text ->
                                name = text

                            }
                        )
                    }

                    item {
                        DeliveryAddress(
                            address = fullAddress,
                            onAddressChanged = { text ->
                                fullAddress = text
                            }
                        )
                    }

                    item {
                        SaveForFutureView()
                    }
                }

                ButtonView(
                    label = "Place Order",
                    onClick = {
//                        onTapReviewOrder();
                        viewModel.onPlaceHolder(
                            cardNumber = cardNumber,
                            expiryDate = expiryDate,
                            cvv = cvv,
                            name = name,
                            address = fullAddress,
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .offset(y = -MARGIN_MEDIUM_2).padding(horizontal = MARGIN_MEDIUM_2),
                )
            }
        }

        if (state.checkoutStatus == CheckoutStatus.LOADING) {
            LoadingView()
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
fun DeliveryAddress(address: String, onAddressChanged: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        CheckoutTitleText("Delivery Address")
        TextFieldView(
            hintText = "Full  Address",
            minLine = 5,
            value = address,
            onValueChanged = onAddressChanged
        )
    }
}

@Composable
fun PaymentDetail(
    cardNumber: String,
    expiryDate: String,
    cvv: String,
    name: String,
    onCardNumberChanged: (String) -> Unit,
    onExpiryChanged: (String) -> Unit,
    onCvvChanged: (String) -> Unit,
    onNameChanged: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        CheckoutTitleText("Payment Details")
        TextFieldView(
            hintText = "Card Number",
            value = cardNumber,
            onValueChanged = onCardNumberChanged
        )
        Row(horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
            Box(
                modifier = Modifier.weight(1f)
            ) {
                TextFieldView(
                    hintText = "MM/YY",
                    value = expiryDate,
                    onValueChanged = onExpiryChanged
                )
            }
            Box(
                modifier = Modifier.weight(1f)
            ) {
                TextFieldView(hintText = "CVV", value = cvv, onValueChanged = onCvvChanged)
            }
        }
        TextFieldView(hintText = "Name on Card", value = name, onValueChanged = onNameChanged)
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