package org.example.foodorder.orders.home.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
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
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.orders.data.vos.RestaurantVO

@Composable
fun FoodItemView(restaurantVO: RestaurantVO, onTapFood: (Int) -> Unit) {
    Column(
        modifier = Modifier.clickable{
            onTapFood(restaurantVO.id)
        }
    ) {
        FoodImage(imageUrl = restaurantVO.imageUrl)
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM))
        Text(restaurantVO.name, fontWeight = FontWeight.Bold, fontSize = TEXT_REGULAR_2X)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(MARGIN_SMALL)) {
                Text(restaurantVO.getCategoryList(), color = BOTTOM_NAV_UNSELECTED_COLOR, fontSize = TEXT_REGULAR)
                Text("${restaurantVO.averageRating} ⭐ (3,300+)", color = BOTTOM_NAV_UNSELECTED_COLOR, fontSize = TEXT_REGULAR)
            }
            ButtonView(
                label = "Order",
                onClick = {
                    onTapFood(restaurantVO.id)
                },
                modifier = Modifier,
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_SMALL
                ),
            )
        }
    }
}

@Composable
fun FoodImage(imageUrl: String) {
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
            .fillMaxWidth().height(200.dp)
    )
}