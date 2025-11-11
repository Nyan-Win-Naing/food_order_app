package org.example.foodorder.orders.cart.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.window.Dialog

@Composable
fun FullScreenDialog(onClose: () -> Unit) {
    Dialog(
        onDismissRequest = onClose
    ) {
        Box(modifier = Modifier.fillMaxSize().background(color = Color.Yellow)) {

        }
    }
}