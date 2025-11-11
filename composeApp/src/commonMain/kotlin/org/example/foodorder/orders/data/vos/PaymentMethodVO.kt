package org.example.foodorder.orders.data.vos

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "payment_method")
data class PaymentMethodVO(
    @SerialName("id")
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = false)
    val id: Int? = 0,

    @SerialName("card_number")
    @ColumnInfo(name = "card_number")
    val cardNumber: String,

    @SerialName("expiry_date")
    @ColumnInfo(name = "expiry_date")
    val expiryDate: String,

    @SerialName("cvv")
    @ColumnInfo(name = "cvv")
    val cvv: Int,

    @SerialName("name_on_card")
    @ColumnInfo(name = "name_on_card")
    val nameOnCard: String,

    @SerialName("created_at")
    @ColumnInfo(name = "created_at")
    val createdAt: String? = "",

    @SerialName("updated_at")
    @ColumnInfo(name = "updated_at")
    val updatedAt: String? = ""
)