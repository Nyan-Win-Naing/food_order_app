package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.example.foodorder.orders.cart.state.CartState
import org.example.foodorder.orders.cart.state.CartStatus
import org.example.foodorder.orders.cart.state.GetDeliAddressesAndPaymentsState
import org.example.foodorder.orders.cart.state.GetDeliAddressesAndPaymentsStatus
import org.example.foodorder.orders.cart.state.SelectedAdrPayStatus
import org.example.foodorder.orders.cart.viewmodel.CartViewModel
import org.example.foodorder.orders.cart.viewmodel.GetDeliAddressesAndPaymentViewModel

@Composable
fun CartRoute(
    viewModel: CartViewModel,
    getDeliAddressesAndPaymentViewModel: GetDeliAddressesAndPaymentViewModel,
    onTapBackHome: () -> Unit,
    onTapBack: () -> Unit,
    navigateToCheckout: () -> Unit,
    navigateToReviewOrder: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val deliAddressAndPaymentState by getDeliAddressesAndPaymentViewModel.state.collectAsStateWithLifecycle()

    CartScreen(
        viewModel = viewModel,
        deliAddressesAndPaymentViewModel = getDeliAddressesAndPaymentViewModel,
        state = state,
        deliAddressesAndPaymentsState = deliAddressAndPaymentState,
        onTapBack = onTapBack,
        onTapPlaceOrder = {
            getDeliAddressesAndPaymentViewModel.getDeliAddressAndPaymentList()
        },
        onTapBackHome = onTapBackHome,
        navigateToCheckout = {
            navigateToCheckout()
        },
        navigateToReviewOrder = navigateToReviewOrder
    )
}

@Composable
fun CartScreen(
    viewModel: CartViewModel,
    deliAddressesAndPaymentViewModel: GetDeliAddressesAndPaymentViewModel,
    state: CartState,
    deliAddressesAndPaymentsState: GetDeliAddressesAndPaymentsState,
    onTapBackHome: () -> Unit,
    onTapBack: () -> Unit,
    onTapPlaceOrder: () -> Unit,
    navigateToCheckout: () -> Unit,
    navigateToReviewOrder: () -> Unit
) {

    var openChooseAddressAndPaymentDialog by remember { mutableStateOf(false) }

    if(state.selectedAdrPayStatus == SelectedAdrPayStatus.SUCCESS) {
        viewModel.resetSelectedAdrAndPaymentStatus()
        navigateToReviewOrder()
    }

    if(deliAddressesAndPaymentsState.getDeliAddressesAndPaymentsStatus == GetDeliAddressesAndPaymentsStatus.SUCCESS) {
        val deliAddressList = deliAddressesAndPaymentsState.deliAddressList
        val paymentMethodList = deliAddressesAndPaymentsState.paymentList

        if(deliAddressList.isNotEmpty() && paymentMethodList.isNotEmpty()) {
            deliAddressesAndPaymentViewModel.resetState()
            openChooseAddressAndPaymentDialog = true
        } else {
            deliAddressesAndPaymentViewModel.resetState()
            navigateToCheckout()
        }
    }

    when {
        openChooseAddressAndPaymentDialog -> {
            val deliAddressList = deliAddressesAndPaymentsState.deliAddressList
            val paymentMethodList = deliAddressesAndPaymentsState.paymentList

            ChooseAddressAndPaymentDialog(
                onDismissRequest = {
                    openChooseAddressAndPaymentDialog = false
                },
                deliveryAddressList = deliAddressList,
                paymentMethodList = paymentMethodList,
                onTapAddNew = {
                    navigateToCheckout()
                },
                onTapContinue = {
                    viewModel.onTapContinue()

                },
                cartViewModel = viewModel,
                cartState = state
            )
        }
    }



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
            val cartStatus: CartStatus = state.cartStatus

            // Loading
            if (cartStatus == CartStatus.LOADING) {
                CircularProgressIndicator(
                    color = PRIMARY_COLOR,
                    modifier = Modifier.align(alignment = Alignment.Center)
                )
            }

            // Success
            if (cartStatus == CartStatus.SUCCESS) {
                // Check Cart List is Empty or Not
                val cartList = state.cartList
                if (cartList.isEmpty()) {
                    EmptyCartView(
                        onTapBackHome = onTapBackHome,
                        modifier = Modifier.align(alignment = Alignment.Center)
                            .padding(horizontal = MARGIN_LARGE)
                    )
                }

                if (cartList.isNotEmpty()) {
                    LazyColumn(
                        contentPadding = PaddingValues(
                            horizontal = MARGIN_MEDIUM_2,
                            vertical = MARGIN_MEDIUM_2,
                        ),
                        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
                    ) {
                        items(cartList.count()) { index ->
                            CartItemView(
                                cartItem = cartList[index],
                                onTapAdd = { foodItem ->
                                    foodItem?.let {
                                        viewModel.onTapAdd(foodItem)
                                    }
                                },
                                onTapRemove = { foodItem ->
                                    foodItem?.let {
                                        viewModel.onTapRemove(foodItem)
                                    }
                                },
                            )
                        }

                        item {
                            HorizontalDivider(
                                color = Color.Black.copy(alpha = 0.1f),
                                modifier = Modifier.padding(vertical = MARGIN_MEDIUM_2)
                            )
                        }

                        item {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    "Total",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = TEXT_REGULAR_3X
                                )
                                Text(
                                    "$${state.totalPrice}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = TEXT_REGULAR_3X
                                )
                            }
                        }


                        item {
                            ButtonView(
                                label = if (deliAddressesAndPaymentsState.getDeliAddressesAndPaymentsStatus == GetDeliAddressesAndPaymentsStatus.LOADING) "Loading....." else "Place Order",
                                onClick = {
                                    val status = deliAddressesAndPaymentsState.getDeliAddressesAndPaymentsStatus;
                                    if(status == GetDeliAddressesAndPaymentsStatus.LOADING) {
                                        return@ButtonView;
                                    }
//                                    openChooseAddressAndPaymentDialog = true
                                    onTapPlaceOrder()

                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }

            }

            // Error
            if (cartStatus == CartStatus.ERROR) {
                Text(
                    state.error,
                    modifier = Modifier.align(alignment = Alignment.Center),
                    textAlign = TextAlign.Center,
                )
            }

        }
    }
}