package org.example.foodorder.orders.home.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.cart
import foodorderapp.composeapp.generated.resources.home
import foodorderapp.composeapp.generated.resources.order
import foodorderapp.composeapp.generated.resources.profile
import org.example.foodorder.core.BOTTOM_BAR_COLOR
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_LARGE
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.TEXT_REGULAR_2X
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.example.foodorder.orders.home.state.HomeState
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HomeScreen(homeState: HomeState, onTapFood: (Int) -> Unit, onTapCart: () -> Unit) {

    Scaffold(
        containerColor = Color.White,
        topBar = {
            HomeScreenAppBar(onTapCart = onTapCart)
        },

        ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM_2
                ),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_3)
            ) {
                items(count = homeState.restaurantList.count()) { index ->
                    FoodItemView(
                        restaurantVO = homeState.restaurantList[index],
                        onTapFood = onTapFood
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenAppBar(onTapCart: () -> Unit) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
        ),
        title = {
            Text(
                "Restaurants Near You...",
                maxLines = 1,
                fontSize = TEXT_REGULAR_3X,
                fontWeight = FontWeight.Bold,
            )
        },
        actions = {
            IconButton(
                onClick = {
                    onTapCart()
                },
                modifier = Modifier.padding(end = MARGIN_CARD_MEDIUM_2)
            ) {
                Icon(
                    painterResource(Res.drawable.cart),
                    contentDescription = null,
                    tint = BOTTOM_NAV_UNSELECTED_COLOR,
                    modifier = Modifier.size(MARGIN_LARGE),
                )
            }
        }
    )
}