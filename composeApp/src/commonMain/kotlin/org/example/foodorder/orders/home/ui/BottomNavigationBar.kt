package org.example.foodorder.orders.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import foodorderapp.composeapp.generated.resources.Res
import foodorderapp.composeapp.generated.resources.home
import foodorderapp.composeapp.generated.resources.order
import foodorderapp.composeapp.generated.resources.profile
import org.example.foodorder.core.BOTTOM_BAR_COLOR
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun BottomNavigationBar(selectedItem: String, onChanged: (String) -> Unit) {

    val bottomNavigationItems = listOf(
        BottomNavigationItemData("Home", Res.drawable.home),
        BottomNavigationItemData("Orders", Res.drawable.order),
        BottomNavigationItemData("Profile", Res.drawable.profile),
    )

    Column {
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.2f))
        NavigationBar(containerColor = BOTTOM_BAR_COLOR) {
            bottomNavigationItems.forEach {
                NavigationBarItem(
                    selected = selectedItem == it.name,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = Color.Black,
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = BOTTOM_NAV_UNSELECTED_COLOR,
                        unselectedTextColor = BOTTOM_NAV_UNSELECTED_COLOR,
                    ),
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = null,
                            modifier = Modifier.size(if (selectedItem == it.name) 22.dp else MARGIN_MEDIUM_3)
                        )
                    },
                    label = {
                        Text(
                            it.name,
                            fontWeight = if (selectedItem == it.name) FontWeight.SemiBold else FontWeight.Normal
                        )
                    },
                    onClick = {
                        onChanged(it.name);
                    },
                )
            }
        }
    }
}

data class BottomNavigationItemData(val name: String, val icon: DrawableResource)