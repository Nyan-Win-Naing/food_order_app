package org.example.foodorder.profile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.foodorder.components.AppBarWithBack
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.MARGIN_MEDIUM
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.TEXT_REGULAR
import org.example.foodorder.core.TEXT_REGULAR_3X

@Composable
fun AboutScreen(onTapBack: () -> Unit) {

    Scaffold(
        containerColor = Color.White,
        topBar = {
            AppBarWithBack(
                title = "About",
                onTapBack = {
                    onTapBack()
                },
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = MARGIN_MEDIUM_2,
                    vertical = MARGIN_MEDIUM
                ),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            ) {
                item {
                    OurMission()
                }

                item {
                    CompanyInformation()
                }

                item {
                    ContactUsSectionView()
                }
            }
        }
    }
}

@Composable
fun ContactUsSectionView() {

    val contactList = listOf(
        TitleAndDescriptionItemData(
            title = "Customer Support",
            description = "support@flavordash.com"
        ),
        TitleAndDescriptionItemData(
            title = "Business Inquries",
            description = "business@flavordash.com"
        )

    )

    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        AboutScreenTitleText(title = "Contact Us")
        contactList.forEach {
            TitleAndDescView(modifier = Modifier, titleAndDesc = it)
        }
    }
}

@Composable
fun CompanyInformation() {

    val companyInfoList = listOf(
        TitleAndDescriptionItemData(title = "Company Name", description = "FlavorDash Inc."),
        TitleAndDescriptionItemData(title = "Founded", description = "2018"),
        TitleAndDescriptionItemData(title = "Headquarters", description = "ScanFrancisco.CA"),
    )

    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)) {
        AboutScreenTitleText(title = "Company Information")
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            maxItemsInEachRow = 2,
        ) {
            companyInfoList.forEach {
                TitleAndDescView(modifier = Modifier.weight(0.5f), titleAndDesc = it)
            }
        }
    }
}

@Composable
fun TitleAndDescView(modifier: Modifier, titleAndDesc: TitleAndDescriptionItemData) {
    Column(modifier = modifier) {
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.1f), thickness = 1.dp)
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))
        Text(titleAndDesc.title, color = BOTTOM_NAV_UNSELECTED_COLOR, fontSize = TEXT_REGULAR)
        Text(titleAndDesc.description)
    }
}

@Composable
fun OurMission() {
    Column(verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)) {
        AboutScreenTitleText(title = "Our Mission")
        Text(
            "At FlavorDash, we're dedicated to connecting food lovers with their favorite local restaurants. Our mission is to make ordering food online simple, fast, and reliable, while supporting the growth of local businesses.",
            fontSize = TEXT_REGULAR,
        )
    }
}

@Composable
fun AboutScreenTitleText(title: String) {
    Text(
        title,
        fontWeight = FontWeight.Bold,
        fontSize = TEXT_REGULAR_3X
    )
}

data class TitleAndDescriptionItemData(val title: String, val description: String)