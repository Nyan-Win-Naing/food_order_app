package org.example.foodorder.orders.data.vos

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.format.DayOfWeekNames
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.byUnicodePattern
import kotlinx.datetime.format.char
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderVO(
    @SerialName("id")
    val id: Int,

    @SerialName("order_number")
    val orderNumber: String,

    @SerialName("total_cost")
    val totalCost: Double,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("updated_at")
    val updatedAt: String,

    @SerialName("delivery_address")
    val deliveryAddress: DeliveryAddressVO,

    @SerialName("payment_method")
    val paymentMethod: PaymentMethodVO,

    @SerialName("food_items")
    val foodItems: List<FoodItemVO>,


    ) {
    @OptIn(FormatStringsInDatetimeFormats::class)
    fun getFormattedDate(): String {
        return LocalDateTime.parse(input = createdAt.split("Z").first()).format(
            LocalDateTime.Format {
                dayOfWeek(DayOfWeekNames.ENGLISH_FULL)
                char(' ')
                monthName(MonthNames.ENGLISH_ABBREVIATED)

                day()
            }
        )

    }
}