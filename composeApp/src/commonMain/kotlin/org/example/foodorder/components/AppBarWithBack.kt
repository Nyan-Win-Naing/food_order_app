package org.example.foodorder.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.TEXT_REGULAR_2X

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarWithBack(title: String, onTapBack: () -> Unit) {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
        ),
        title = {
            Text(
                title,
                fontWeight = FontWeight.Bold,
                fontSize = TEXT_REGULAR_2X,
            )
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    onTapBack();
                },
            ) {
                Icon(
                    Icons.AutoMirrored.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    modifier = Modifier.size(
                        MARGIN_XLARGE
                    )
                )
            }
        },
    )
}