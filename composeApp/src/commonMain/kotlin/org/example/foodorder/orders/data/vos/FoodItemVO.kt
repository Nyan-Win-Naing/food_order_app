package org.example.foodorder.orders.data.vos

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Entity(tableName = "shopping_cart")
@Serializable
data class FoodItemVO(
    @SerialName("id")
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id")
    val id: Int,

    @SerialName("name")
    @ColumnInfo(name = "name")
    val name: String,

    @SerialName("image_url")
    @ColumnInfo(name = "image_url")
    val imageUrl: String,

    @SerialName("description")
    @ColumnInfo(name = "description")
    val description: String,

    @SerialName("price")
    @ColumnInfo(name = "price")
    val price: Double,

    @SerialName("created_at")
    @ColumnInfo(name = "created_at")
    val createdAt: String?,

    @SerialName("updated_at")
    @ColumnInfo(name = "updated_at")
    val updatedAt: String?,

    @SerialName("quantity")
    @ColumnInfo(name = "quantity")
    val quantity: Int?,
)