package org.example.foodorder.core.persistence

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import org.example.foodorder.auth.data.vos.UserVO
import org.example.foodorder.auth.persistence.daos.UserDao
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO
import org.example.foodorder.orders.persistence.daos.CartDao
import org.example.foodorder.orders.persistence.daos.DeliAddressDao
import org.example.foodorder.orders.persistence.daos.PaymentMethodDao

@Database(
    entities = [UserVO::class, FoodItemVO::class, PaymentMethodVO::class, DeliveryAddressVO::class],
    version = 1,
    exportSchema = false
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    abstract fun cartDao(): CartDao

    abstract fun paymentMethodDao(): PaymentMethodDao

    abstract fun deliAddressDao(): DeliAddressDao
}

@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}