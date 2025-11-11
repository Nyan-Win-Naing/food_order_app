package org.example.foodorder.orders.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RestaurantVO(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("image_url")
    val imageUrl: String,

    @SerialName("average_rating")
    val averageRating: Double,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("updated_at")
    val updatedAt: String,

    @SerialName("restaurant_categories")
    val restaurantCategories: List<RestaurantCategoryVO>?,

    @SerialName("food_categories")
    val foodCategories: List<FoodCategoryVO>?
) {
    fun getCategoryList(): String {
        val categories = restaurantCategories?.map { categoryVO -> categoryVO.name }
        return categories?.joinToString(", ") ?: ""
    }

    fun getFoodCategoryList(): List<String> {
        val foodCategoryList = foodCategories?.map { foodCategory -> foodCategory.name }
        println("Food Category List From VO is ====> $foodCategoryList");
        return foodCategoryList ?: listOf()
    }
}