package org.example.foodorder.core

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.food_order_sans_bold
import foodorderapp.composeapp.generated.resources.food_order_sans_medium
import foodorderapp.composeapp.generated.resources.food_order_sans_regular
import foodorderapp.composeapp.generated.resources.food_order_sans_semibold
import org.jetbrains.compose.resources.Font

@Composable
fun FoodOrderFontFamily() = FontFamily(
    Font(Res.font.food_order_sans_regular, FontWeight.Normal),
    Font(Res.font.food_order_sans_medium, FontWeight.Medium),
    Font(Res.font.food_order_sans_semibold, FontWeight.SemiBold),
    Font(Res.font.food_order_sans_bold, FontWeight.Bold),
)

@Composable
fun FoodOrderTypography() = Typography().run {
    val fontFamily = FoodOrderFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
};