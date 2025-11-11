package org.example.foodorder.orders.detail.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import kotlinx.coroutines.launch
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.detail.state.DetailState
import org.example.foodorder.orders.detail.viewmodel.DetailViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DetailRoute(viewModel: DetailViewModel, onTapBack: () -> Unit, onTapCart: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()


    println("Detail Status is ======> ${state.detailStatus}")
    DetailScreen(
        state = state, onTapBack = onTapBack, onTapCart = onTapCart,
        addToCart = { foodItem ->
            if ((foodItem.quantity ?: 0) == 0) {
                viewModel.addToCart(foodItem)
            } else {
                viewModel.removeFromCart(foodItem)
            }
        },
    )
}

@Composable
fun DetailScreen(
    state: DetailState,
    onTapBack: () -> Unit,
    onTapCart: () -> Unit,
    addToCart: (FoodItemVO) -> Unit
) {


    var selectedCategory by remember {
        mutableStateOf(
            ""
        )
    }

    LaunchedEffect(state.restaurantDetail) {
        selectedCategory = state.restaurantDetail?.getFoodCategoryList()?.first() ?: "";
    }

    // Scroll To Position
    val verticalScrollState = rememberLazyListState()
    val horizontalScrollState = rememberLazyListState()

    val coroutineScope = rememberCoroutineScope()

    var selectedTabIndex by remember { mutableStateOf(0) }
    var selectedItemIndex by remember { mutableStateOf(0) }


    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = state.restaurantDetail?.name ?: "",
                onTapBack = {
                    onTapBack();
                },
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                state = verticalScrollState,
            ) {
                item {
                    DetailCoverImage(imageUrl = state.restaurantDetail?.imageUrl ?: "")
                }

                stickyHeader {
                    Surface(color = Color.White) {
                        Column {
                            DetailCategoryListView(
                                foodCategoryList = state.restaurantDetail?.getFoodCategoryList()
                                    ?: listOf(),
                                selectedCategory = selectedCategory,
                                horizontalLazyState = horizontalScrollState,
                                onTapCategory = { value, index ->
                                    selectedCategory = value

                                    coroutineScope.launch {
                                        selectedItemIndex = index + 2
                                        selectedTabIndex = index
                                        horizontalScrollState.animateScrollToItem(
                                            selectedTabIndex
                                        )
                                        verticalScrollState.animateScrollToItem(
                                            selectedItemIndex,
//                                            scrollOffset = -100
                                        )
                                    }
                                },
                            )
                            HorizontalDivider(
                                modifier = Modifier.padding(top = 1.dp),
                                color = BOTTOM_NAV_UNSELECTED_COLOR.copy(alpha = 0.2f),
                                thickness = 1.dp
                            )
                        }
                    }
                }


                state.restaurantDetail?.foodCategories?.let {
                    items(state.restaurantDetail.foodCategories.count()) { index ->
                        FoodListByCategory(
                            categoryVO = state.restaurantDetail.foodCategories[index],
                            addToCart = addToCart
                        )
                    }
                }

            }

            if (state.isShowCart) {
                ButtonView(
                    label = "View My Cart",
                    onClick = {
                        onTapCart()
                    },
                    modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_2).fillMaxWidth()
                        .offset(y = -MARGIN_MEDIUM_2).align(Alignment.BottomCenter),
                )
            }
        }
    }
}

@Composable
fun DetailCoverImage(imageUrl: String) {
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
        modifier = Modifier.fillMaxWidth().height(200.dp)
    )
}