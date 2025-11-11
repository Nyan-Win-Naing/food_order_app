package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.empty_cart
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_SMALL
import org.jetbrains.compose.resources.painterResource

@Composable
fun EmptyCartView(modifier: Modifier, onTapBackHome: () -> Unit) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)
    ) {
        Image(
            painterResource(Res.drawable.empty_cart),
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )
        Text(
            "Cart List is currently empty.\n You can add order items to cart list from preferable restaurants.",
            color = Color.Gray,
            fontSize = TEXT_SMALL,
            textAlign = TextAlign.Center,
        )
        Button(
            onClick = {
                onTapBackHome()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = PRIMARY_COLOR,
            ),
            shape = RoundedCornerShape(MARGIN_MEDIUM),
        ) {
            Text("Back to Home", color = Color.White)
        }
    }
}