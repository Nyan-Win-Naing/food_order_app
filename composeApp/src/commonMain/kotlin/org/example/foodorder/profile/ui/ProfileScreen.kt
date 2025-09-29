package org.example.foodorder.profile.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.foodorder.components.ButtonView
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_3
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.MARGIN_XSMALL
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_3X
import org.example.foodorder.core.TEXT_SMALL
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ProfileScreen(onTapChangePassword: () -> Unit, onTapAboutUs: () -> Unit) {


    Scaffold(
        containerColor = Color.White,
        topBar = {
            ProfileAppBar()
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            Column {
                Box(modifier = Modifier.weight(1f)) {
                    LazyColumn(
                        contentPadding = PaddingValues(
                            horizontal = MARGIN_MEDIUM_2,
                            vertical = MARGIN_CARD_MEDIUM_2
                        )
                    ) {
                        item {
                            ProfileNameAndEmailView(
                                modifier = Modifier.clickable {
                                    onTapAboutUs()
                                },
                            )
                        }

                        item {
                            Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))
                        }

                        item {
                            SettingList(onTapChangePassword = onTapChangePassword)
                        }
                    }
                }

                ButtonView(
                    label = "Logout",
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().padding(horizontal = MARGIN_MEDIUM_2),
                    isLogout = true,
                )

                Spacer(modifier = Modifier.height(90.dp))
            }
        }
    }
}

@Composable
fun SettingList(onTapChangePassword: () -> Unit) {

    val settingItems = listOf(
        SettingItemData(label = "Edit Profile"),
        SettingItemData(label = "Change Password"),
        SettingItemData(label = "Payment Methods"),
        SettingItemData(label = "Notifications"),
        SettingItemData(label = "Settings"),
    )

    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_SMALL)) {
        settingItems.forEach {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
                    .clickable {
                        if (it.label == "Change Password") {
                            onTapChangePassword();
                        }
                    }.padding(vertical = MARGIN_MEDIUM_2)
            ) {
                Text(it.label)
                Icon(
                    Icons.Default.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(MARGIN_MEDIUM_3)
                )
            }
        }
    }
}

@Composable
fun ProfileNameAndEmailView(modifier: Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(MARGIN_XSMALL),
        modifier = modifier,
    ) {
        Text(
            "Sophia Carter",
            fontSize = TEXT_REGULAR_3X,
            fontWeight = FontWeight.Bold
        )
        Text(
            "sophia.carter@gmail.com",
            fontSize = TEXT_REGULAR,
            color = BOTTOM_NAV_UNSELECTED_COLOR,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileAppBar() {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        ),
        title = {
            Text(
                "Profile", fontSize = TEXT_REGULAR_3X,
                fontWeight = FontWeight.Bold, maxLines = 1,
            )
        }
    )
}

data class SettingItemData(val label: String);

@Composable
@Preview
fun ProfileScreenPreview() {
    ProfileScreen(onTapChangePassword = {}, onTapAboutUs = {})
}