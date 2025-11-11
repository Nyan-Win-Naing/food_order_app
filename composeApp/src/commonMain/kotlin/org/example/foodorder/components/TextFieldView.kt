package org.example.foodorder.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import org.example.foodorder.core.HINT_TEXT_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.TEXT_FIELD_BACKGROUND_COLOR
import org.example.foodorder.core.TEXT_REGULAR

@Composable
fun TextFieldView(
    hintText: String,
    minLine: Int = 1,
    value: String,
    onValueChanged: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChanged,
        placeholder = {
            Text(
                hintText,
                color = HINT_TEXT_COLOR,
                fontSize = TEXT_REGULAR
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = TEXT_FIELD_BACKGROUND_COLOR,
            unfocusedContainerColor = TEXT_FIELD_BACKGROUND_COLOR,
            focusedBorderColor = TEXT_FIELD_BACKGROUND_COLOR,
            unfocusedBorderColor = TEXT_FIELD_BACKGROUND_COLOR,
        ),
        minLines = minLine,
        modifier = Modifier.clip(shape = RoundedCornerShape(MARGIN_CARD_MEDIUM_2))
            .fillMaxWidth(),
    )
}