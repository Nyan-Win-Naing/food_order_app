package org.example.foodorder.orders.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.example.foodorder.orders.data.vos.DeliveryAddressVO
import org.example.foodorder.orders.data.vos.PaymentMethodVO

@Dao
interface PaymentMethodDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPaymentMethods(paymentMethods: List<PaymentMethodVO>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSinglePaymentMethod(paymentMethod: PaymentMethodVO)

    @Query("SELECT * FROM payment_method WHERE id = :id LIMIT 1")
    suspend fun getPaymentMethodById(id: Int): PaymentMethodVO?

    @Query("SELECT * FROM payment_method")
    suspend fun getAllPaymentMethods(): List<PaymentMethodVO>

    @Query("DELETE FROM payment_method")
    suspend fun deleteAllPaymentMethods()
}