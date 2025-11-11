package org.example.foodorder.orders.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.example.foodorder.orders.data.vos.DeliveryAddressVO

@Dao
interface DeliAddressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeliAddresses(addresses: List<DeliveryAddressVO>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSingleDeliAddress(address: DeliveryAddressVO)

    @Query("SELECT * FROM deli_addresses WHERE id = :id LIMIT 1")
    suspend fun getDeliAddressById(id: Int): DeliveryAddressVO?

    @Query("SELECT * FROM deli_addresses")
    suspend fun getAllDeliAddresses(): List<DeliveryAddressVO>

    @Query("DELETE FROM deli_addresses")
    suspend fun deleteAllDeliAddresses()
}