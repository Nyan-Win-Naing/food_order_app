package org.example.foodorder.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.info
import io.ktor.client.request.invoke
import kotlinx.coroutines.launch
import org.example.foodorder.auth.state.LoginState
import org.example.foodorder.auth.state.LoginStatus
import org.example.foodorder.auth.viewmodel.LoginViewModel
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.LoadingView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.HINT_TEXT_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.PRIMARY_COLOR
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_SMALL
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun LoginRoute(
    viewModel: LoginViewModel,
    onNavigateHomeScreen: () -> Unit,
    onNavigateRegisterScreen: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.loginStatus) {
        if (state.loginStatus == LoginStatus.ERROR) {
            scope.launch {
                snackBarHostState.showSnackbar(state.error)
            }
        }

        if (state.loginStatus == LoginStatus.SUCCESS) {
            onNavigateHomeScreen();
        }
    }

    LoginScreen(
        state = state,
        onTapLogIn = { email, password ->
            viewModel.onTapLogin(email, password)
        },
        snackBarHostState = snackBarHostState,
        onNavigateRegisterScreen = onNavigateRegisterScreen,
    )
}

@Composable
fun LoginScreen(
    state: LoginState,
    onTapLogIn: (String, String) -> Unit,
    snackBarHostState: SnackbarHostState,
    onNavigateRegisterScreen: () -> Unit,
) {

    // Keyboard Focus Manager
    val focusManager = LocalFocusManager.current

    var email by mutableStateOf("");
    var password by mutableStateOf("");


    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = Color.White,
            snackbarHost = {
                SnackbarHost(hostState = snackBarHostState)
            },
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
                    TextFieldView(
                        hintText = "Email",
                        value = email,
                        onValueChanged = { text -> email = text },
                    )
                    TextFieldView(
                        hintText = "Password", value = password,
                        onValueChanged = { text ->
                            password = text
                        },
                    )
                    Text(
                        "Forgot password?",
                        color = HINT_TEXT_COLOR,
                        fontSize = TEXT_REGULAR,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End,
                    )
                    ButtonView(
                        label = "Log In",
                        onClick = {
                            // Clear Keyboard Focus
                            focusManager.clearFocus()
                            onTapLogIn(email, password)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    HaveAnAccount(onTapSignUp = onNavigateRegisterScreen)
                }
            }
        }

        if (state.loginStatus == LoginStatus.LOADING) {
            LoadingView()
        }
    }

}


