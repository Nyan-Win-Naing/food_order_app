package org.example.foodorder.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.HINT_TEXT_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_SMALL

@Composable
fun CreateAccountScreen(onTapCreateAccount: () -> Unit) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            AuthAppBar()
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            Column(
                modifier = Modifier.padding(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM_2
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
            ) {
                AuthTitleText(title = "Create your account")
                TextFieldView(hintText = "Name")
                TextFieldView(hintText = "Email")
                TextFieldView(hintText = "Password")
                ButtonView(
                    label = "Create account",
                    onClick = {
                        onTapCreateAccount();
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "By continuing, you agree to our Terms of Service and Privacy Policy",
                    color = HINT_TEXT_COLOR,
                    fontSize = TEXT_SMALL,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}