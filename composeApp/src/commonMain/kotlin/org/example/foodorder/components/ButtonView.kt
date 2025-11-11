package org.example.foodorder.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import org.example.foodorder.core.LOGOUT_BUTTON_BACKGROUND
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.PRIMARY_COLOR

@Composable
fun ButtonView(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier,
    contentPadding: PaddingValues = PaddingValues(vertical = MARGIN_CARD_MEDIUM_2),
    isLogout: Boolean = false,
) {
    val haptic = LocalHapticFeedback.current
    Button(
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            onClick();
        },
        shape = RoundedCornerShape(MARGIN_CARD_MEDIUM_2),
        colors = ButtonDefaults.buttonColors(
            containerColor = if(isLogout) LOGOUT_BUTTON_BACKGROUND else PRIMARY_COLOR
        ),
        contentPadding = contentPadding,
        modifier = modifier,
    ) {
        Text(label, fontWeight = FontWeight.SemiBold, color = if(isLogout) Color.Black else Color.White)
    }
}