package org.example.foodorder.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.example.foodorder.core.PRIMARY_COLOR

@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize().background(
            color = Color(
                red = 0f,
                green = 0f,
                blue = 0f,
                alpha = 0.4f,
            )
        ).clickable(enabled = false, onClick = {})
    ) {
        CircularProgressIndicator(
            color = PRIMARY_COLOR,
            modifier = Modifier.align(alignment = Alignment.Center),
        )
    }
}