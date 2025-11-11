package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.add
import foodorderapp.composeapp.generated.resources.remove
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun CartItemView(
    cartItem: FoodItemVO?,
    onTapAdd: (FoodItemVO?) -> Unit,
    onTapRemove: (FoodItemVO?) -> Unit
) {
    var openAlertDialog by remember { mutableStateOf(false) }

    when {
        openAlertDialog -> {
            ConfirmDialog(
                onDismissRequest = {
                    openAlertDialog = false
                },
                onConfirmation = {
                    openAlertDialog = false
                    onTapRemove(cartItem);
                },
                dialogTitle = "Remove ${cartItem?.name} ?",
                dialogText = "Are you sure to remove item from cart list?",
            )
        }
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CartImage(imageUrl = cartItem?.imageUrl ?: "")
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                MARGIN_MEDIUM
            )
        ) {
            Text(
                cartItem?.name ?: "",
                fontSize = 15.sp,
            )

            CountSectionView(
                cartItem?.quantity ?: 0,
                onTapAdd = {
                    onTapAdd(cartItem);
                },
                onTapRemove = {

                    if ((cartItem?.quantity ?: 0) > 1) {
                        onTapRemove(cartItem);
                    } else {
                        openAlertDialog = true
                    }
                },
            )

        }
        Text(
            "$${cartItem?.price ?: 0}"
        )
    }
}

@Composable
fun CountSectionView(quantity: Int, onTapAdd: () -> Unit, onTapRemove: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)) {
        IncreaseButton(image = Res.drawable.remove, onTap = onTapRemove)
        Text(quantity.toString())
        IncreaseButton(image = Res.drawable.add, onTapAdd)
    }
}

@Composable
fun IncreaseButton(image: DrawableResource, onTap: () -> Unit) {
    Box(
        modifier = Modifier.clip(shape = CircleShape).background(color = Color.White)
            .border(
                width = 1.dp,
                color = BOTTOM_NAV_UNSELECTED_COLOR,
                shape = CircleShape
            )
            .width(MARGIN_XLARGE)
            .height(MARGIN_XLARGE).clickable {
                onTap()
            },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painterResource(image),
            contentDescription = null,
            modifier = Modifier.size(MARGIN_MEDIUM_3)
        )
    }
}

@Composable
fun CartImage(imageUrl: String) {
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
        modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_MEDIUM)).width(75.dp)
            .height(75.dp)
    )
}