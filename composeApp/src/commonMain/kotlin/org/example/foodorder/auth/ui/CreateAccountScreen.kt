package org.example.foodorder.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.example.foodorder.auth.state.RegisterState
import org.example.foodorder.auth.state.RegisterStatus
import org.example.foodorder.auth.viewmodel.RegisterViewModel
import org.example.foodorder.components.ButtonView
import org.example.foodorder.components.LoadingView
import org.example.foodorder.components.TextFieldView
import org.example.foodorder.core.HINT_TEXT_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_SMALL

@Composable
fun CreateAccountRoute(viewModel: RegisterViewModel, navigateToHome: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()


    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.registerStatus) {
        if (state.registerStatus == RegisterStatus.ERROR) {
            scope.launch {
                snackBarHostState.showSnackbar(state.error)
            }
        }

        if (state.registerStatus == RegisterStatus.SUCCESS) {
            navigateToHome();
        }
    }

    CreateAccountScreen(
        state = state,
        onTapCreateAccount = { email, password, fullName ->
            viewModel.onTapRegister(email = email, password = password, fullName = fullName)
        },
        snackBarHostState = snackBarHostState
    )
}

@Composable
fun CreateAccountScreen(
    state: RegisterState,
    onTapCreateAccount: (String, String, String) -> Unit,
    snackBarHostState: SnackbarHostState
) {

    val focusManager = LocalFocusManager.current

    var email by mutableStateOf("");
    var password by mutableStateOf("");
    var name by mutableStateOf("");

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = Color.White,
            topBar = {
                AuthAppBar()
            },
            snackbarHost = {
                SnackbarHost(hostState = snackBarHostState)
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
                    TextFieldView(
                        hintText = "Name", value = name,
                        onValueChanged = { text ->
                            name = text
                        },
                    )
                    TextFieldView(
                        hintText = "Email", value = email,
                        onValueChanged = { text ->
                            email = text
                        },
                    )
                    TextFieldView(
                        hintText = "Password",
                        value = password,
                        onValueChanged = { text -> password = text },
                    )
                    ButtonView(
                        label = "Create account",
                        onClick = {
                            focusManager.clearFocus()
                            onTapCreateAccount(email, password, name);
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

        if(state.registerStatus == RegisterStatus.LOADING) {
            LoadingView()
        }
    }
}