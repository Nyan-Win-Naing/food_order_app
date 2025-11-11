package org.example.foodorder.orders.data.vos

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "deli_addresses")
data class DeliveryAddressVO(
    @SerialName("id")
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = false)
    val id: Int? = 0,

    @SerialName("street_address")
    @ColumnInfo(name = "street_address")
    val streetAddress: String,

    @SerialName("created_at")
    @ColumnInfo(name = "created_at")
    val createdAt: String? = "",

    @SerialName("updated_at")
    @ColumnInfo(name = "updated_at")
    val updatedAt: String? = ""
)