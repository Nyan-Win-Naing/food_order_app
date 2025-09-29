package org.example.foodorder.auth.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.info
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthAppBar() {

    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
        ),
        title = {},
        actions = {
            Icon(
                painterResource(Res.drawable.info),
                contentDescription = null,
                modifier = Modifier.padding(end = MARGIN_CARD_MEDIUM_2).size(MARGIN_MEDIUM_3)
            )
        },
    )
}