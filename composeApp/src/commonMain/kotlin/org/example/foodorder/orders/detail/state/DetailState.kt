package org.example.foodorder.orders.detail.state

import org.example.foodorder.orders.data.vos.RestaurantVO

enum class DetailStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}

data class DetailState(
    val detailStatus: DetailStatus = DetailStatus.INITIAL,
    val restaurantDetail: RestaurantVO? = null,
    val error: String = "",
    val isShowCart: Boolean = false,
)