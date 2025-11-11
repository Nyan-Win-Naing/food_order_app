package org.example.foodorder.profile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_REGULAR_3X

@Composable
fun ResetPasswordScreen(onTapBack: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Reset Password",
                onTapBack = {
                    onTapBack()
                },
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_CARD_MEDIUM_2,
                ),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
            ) {
                item {
                    Text(
                        "Please enter your new password.",
                        fontWeight = FontWeight.Bold,
                        fontSize = TEXT_REGULAR_3X,
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
                        TextFieldView(hintText = "Password", value = "", onValueChanged = {})
                        TextFieldView(hintText = "Confirm Password", value = "", onValueChanged = {})
                    }
                }

            }

            ButtonView(
                label = "Continue",
                onClick = {

                },
                modifier = Modifier.align(alignment = Alignment.BottomCenter)
                    .offset(y = -MARGIN_MEDIUM_2).padding(horizontal = MARGIN_MEDIUM_2).fillMaxWidth()
            )
        }
    }
}