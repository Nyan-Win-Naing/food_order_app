package org.example.foodorder.orders.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import foodorderapp.composeapp.generated.resources.arrow_right
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun OrderScreen() {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            OrderAppBar()
        }
    ) { innerPadding ->
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(innerPadding)) {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = MARGIN_MEDIUM_2),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
            ) {
                items((1..3).toList()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
                        OrderCircleImage()
                        Column(
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                "Taco Fiesta",
                                fontWeight = FontWeight.SemiBold,
                            )
                            Text(
                                "Tacos, Burritos, Quesadillas",
                                fontSize = TEXT_REGULAR,
                                color = BOTTOM_NAV_UNSELECTED_COLOR
                            )
                            Text(
                                "Wednesday Nov 9 · 3 items",
                                fontSize = TEXT_REGULAR,
                                color = BOTTOM_NAV_UNSELECTED_COLOR
                            )
                        }
                        Icon(
                            painterResource(Res.drawable.arrow_right),
                            contentDescription = null,
                            modifier = Modifier.size(MARGIN_MEDIUM_2)
                        )
                    }
                }
            }
        }

    }
}

@Composable
fun OrderCircleImage() {
    SubcomposeAsyncImage(
        model = ImageRequest.Builder(LocalPlatformContext.current)
            .data("https://static.spotapps.co/spots/01/f9746415074da99bb049e4b96e1659/full")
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
        modifier = Modifier.clip(shape = CircleShape)
            .width(60.dp).height(60.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderAppBar() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
        ),
        title = {
            Text(
                "Orders", maxLines = 1,
                fontSize = TEXT_REGULAR_3X,
                fontWeight = FontWeight.Bold,
            )
        },
    )
}

@Preview
@Composable
fun OrderScreenPreview() {
    OrderScreen()
}