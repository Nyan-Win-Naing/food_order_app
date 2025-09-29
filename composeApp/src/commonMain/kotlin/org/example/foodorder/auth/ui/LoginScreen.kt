package org.example.foodorder.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.info
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.HINT_TEXT_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_SMALL
import org.jetbrains.compose.resources.painterResource

@Composable
fun LoginScreen(onTapLogIn: () -> Unit) {

    var email by mutableStateOf("");
    var password by mutableStateOf("");

    Scaffold(
        containerColor = Color.White,
        topBar = {
            AuthAppBar()
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            Column(
                modifier = Modifier.padding(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM_2
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
            ) {
                AuthTitleText(title = "Welcome Back")
                TextFieldView(hintText = "Email")
                TextFieldView(hintText = "Password")
                Text("Forgot password?", color = HINT_TEXT_COLOR, fontSize = TEXT_REGULAR)
                ButtonView(
                    label = "Log In",
                    onClick = {
                        onTapLogIn()
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

