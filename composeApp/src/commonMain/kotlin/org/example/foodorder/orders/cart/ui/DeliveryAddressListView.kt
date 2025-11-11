package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.orders.cart.viewmodel.CartViewModel
import org.example.foodorder.orders.data.vos.DeliveryAddressVO

@Composable
fun DeliveryAddressListView(
    cartViewModel: CartViewModel,
    deliAddressList: List<DeliveryAddressVO>,
    chosenAddress: DeliveryAddressVO?,
) {

    println("Delivery Address List View Rebuilt")
    Column {
        Text("Delivery Addresses", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))
        deliAddressList.forEach { deliAddress ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    colors = RadioButtonDefaults.colors(
                        selectedColor = PRIMARY_COLOR
                    ),
                    selected = deliAddress.id == chosenAddress?.id,
                    onClick = {
                        cartViewModel.onSelectAddress(deliAddress)
                    }
                )

                Spacer(modifier = Modifier.width(MARGIN_SMALL))

                Text(
                    deliAddress.streetAddress, fontSize = TEXT_REGULAR,
                    modifier = Modifier.clickable {
                        cartViewModel.onSelectAddress(deliAddress)
                    },
                )
            }
        }
    }
}