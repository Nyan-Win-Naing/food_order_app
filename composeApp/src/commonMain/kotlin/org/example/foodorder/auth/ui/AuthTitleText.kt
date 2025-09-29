package org.example.foodorder.auth.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import org.example.foodorder.core.TEXT_REGULAR_3X

@Composable
fun AuthTitleText(title: String) {
    Text(
        title,
        fontWeight = FontWeight.Bold,
        fontSize = TEXT_REGULAR_3X,
    )
}