package org.example.foodorder.orders.detail.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.MARGIN_XSMALL
import org.example.foodorder.core.MARGIN_XXLARGE
import org.example.foodorder.core.TEXT_FIELD_BACKGROUND_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.example.foodorder.core.TEXT_SMALL
import org.example.foodorder.orders.data.vos.FoodCategoryVO
import org.example.foodorder.orders.data.vos.FoodItemVO

@Composable
fun FoodListByCategory(categoryVO: FoodCategoryVO, addToCart: (FoodItemVO) -> Unit) {
    Column(modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_2)) {
        Text(
            categoryVO.name,
            fontWeight = FontWeight.Bold,
            fontSize = TEXT_REGULAR_3X,
            modifier = Modifier.padding(vertical = MARGIN_LARGE)
        )

        Column(verticalArrangement = Arrangement.spacedBy(MARGIN_XLARGE)) {
//            (1..3).forEach {
//                FoodItemByCat()
//            }

            categoryVO.foodItems.forEach { foodItem ->
                FoodItemByCat(foodItem = foodItem, addToCart = addToCart)
            }
        }
    }
}

@Composable
fun FoodItemByCat(foodItem: FoodItemVO, addToCart: (FoodItemVO) -> Unit) {

    var isAdded by remember { mutableStateOf(false) };

    Row(
        horizontalArrangement = Arrangement.spacedBy(MARGIN_CARD_MEDIUM_2)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(MARGIN_SMALL)
        ) {
            Text(
                "Popular",
                color = BOTTOM_NAV_UNSELECTED_COLOR,
                fontSize = TEXT_REGULAR
            )
            Text(
                foodItem.name,
                fontWeight = FontWeight.Bold,
                fontSize = TEXT_REGULAR_2X
            )
            Text(
                foodItem.description,
                color = BOTTOM_NAV_UNSELECTED_COLOR,
                fontSize = TEXT_REGULAR
            )
            Box(
                modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_XXLARGE))
                    .background(color = TEXT_FIELD_BACKGROUND_COLOR)
                    .padding(horizontal = MARGIN_MEDIUM_2, vertical = MARGIN_XSMALL)
            ) {
                Text("${foodItem.price}$", fontSize = TEXT_SMALL, fontWeight = FontWeight.SemiBold)
            }
        }
        FoodImageSquare(
            imageUrl = foodItem.imageUrl,
            quantity = foodItem.quantity ?: 0,
            onTapAdd = {
//                isAdded = !isAdded;


                addToCart(foodItem);
            },
        )
    }
}

@Composable
fun FoodImageSquare(quantity: Int, onTapAdd: () -> Unit, imageUrl: String) {
    Box(

    ) {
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
            modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_CARD_MEDIUM_2))
                .width(width = 120.dp).height(130.dp)
        )
        Box(
            modifier = Modifier.align(Alignment.BottomEnd)
                .offset(x = -MARGIN_MEDIUM, y = -MARGIN_MEDIUM).border(
                    width = 1.dp,
                    color = BOTTOM_NAV_UNSELECTED_COLOR,
                    shape = CircleShape
                ).clip(shape = CircleShape).background(color = Color.White)
                .width(MARGIN_XLARGE)
                .height(MARGIN_XLARGE).clickable {
                    onTapAdd();
                },
            contentAlignment = Alignment.Center,
        ) {
            if (quantity == 0)
                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(MARGIN_LARGE)
                )
            else
                Text(quantity.toString(), fontSize = TEXT_REGULAR_2X, fontWeight = FontWeight.SemiBold)
        }
    }
}