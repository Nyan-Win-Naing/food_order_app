package org.example.foodorder.profile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ForgetPasswordScreen(onTapBack: () -> Unit, onTapContinue: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "Forget Password",
                onTapBack = {
                    onTapBack()
                },
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_CARD_MEDIUM_2
                )
            ) {

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)) {
                        Text(
                            "Forgot your password?",
                            fontWeight = FontWeight.Bold,
                            fontSize = TEXT_REGULAR_3X,
                        )
                        Text(
                            "Enter the email address associated with your account, and we'll send you a link to reset your password.",
                            fontSize = TEXT_REGULAR,
                            lineHeight = TextUnit(value = 1.5f, type = TextUnitType.Em)
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))
                }

                item {
                    TextFieldView(hintText = "Email", value = "", onValueChanged = {})
                }
            }

            ButtonView(
                label = "Continue",
                onClick = {
                    onTapContinue()
                },
                modifier = Modifier.align(alignment = Alignment.BottomCenter)
                    .offset(y = -MARGIN_MEDIUM_2).padding(horizontal = MARGIN_MEDIUM_2).fillMaxWidth()
            )
        }
    }
}

@Composable
@Preview
fun ForgetPasswordScreenPreview() {
    ForgetPasswordScreen(onTapBack = {}, onTapContinue = {})
}