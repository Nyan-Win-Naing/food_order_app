package org.example.foodorder.orders.detail.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.foodorder.core.BOTTOM_NAV_UNSELECTED_COLOR
import org.example.foodorder.core.CATEGORY_BORDER_BOTTOM_COLOR
import org.example.foodorder.core.MARGIN_14
import org.example.foodorder.core.MARGIN_CARD_MEDIUM_2
import org.example.foodorder.core.MARGIN_MEDIUM_2
import org.example.foodorder.core.MARGIN_SMALL
import org.example.foodorder.core.MARGIN_XLARGE
import org.example.foodorder.core.TEXT_REGULAR

@Composable
fun DetailCategoryListView(
    foodCategoryList: List<String>,
    selectedCategory: String,
    onTapCategory: (String, Int) -> Unit,
    horizontalLazyState: LazyListState,
) {

//    val categoryItems = listOf<String>("Category 1", "Category 2", "Category 3", "Category 4");

    Column {
        LazyRow(
            contentPadding = PaddingValues(
                start = MARGIN_MEDIUM_2,
                end = MARGIN_MEDIUM_2,
            ),
            state = horizontalLazyState,
            horizontalArrangement = Arrangement.spacedBy(MARGIN_XLARGE)
        ) {
            itemsIndexed(foodCategoryList) { index, category ->
                Text(
                    category,
                    fontWeight = if (selectedCategory == category) FontWeight.Bold else FontWeight.SemiBold,
                    fontSize = TEXT_REGULAR,
                    color = if (selectedCategory == category) Color.Black else BOTTOM_NAV_UNSELECTED_COLOR,
                    modifier = Modifier.drawBehind {
                        val borderSize = 4.dp.toPx()
                        drawLine(
                            color = if (selectedCategory == category) Color.Black else CATEGORY_BORDER_BOTTOM_COLOR,
                            start = Offset(0f, size.height),
                            end = Offset(size.width, size.height),
                            strokeWidth = borderSize,
                            cap = StrokeCap.Round
                        )
                    }.padding(
                        top = MARGIN_14,
                        bottom = MARGIN_14,
                        start = MARGIN_SMALL,
                        end = MARGIN_SMALL,
                    ).clickable {
                        onTapCategory(category, index);
                    }
                )
            }
        }

    }
}