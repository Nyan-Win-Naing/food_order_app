package org.example.foodorder.auth.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.TEXT_REGULAR

@Composable
fun HaveAnAccount(onTapSignUp: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM),
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            "Don't have an account?",
            fontSize = TEXT_REGULAR,
        )
        Text(
            "Sign Up",
            fontWeight = FontWeight.SemiBold,
            color = BOTTOM_NAV_UNSELECTED_COLOR,
            modifier = Modifier.clickable {
                onTapSignUp();
            },
        )
    }
}