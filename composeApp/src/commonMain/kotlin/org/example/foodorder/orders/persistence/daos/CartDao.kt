package org.example.foodorder.orders.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.example.foodorder.orders.data.vos.FoodItemVO

@Dao
interface CartDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFoodItems(foodItems: List<FoodItemVO>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSingleFoodItem(foodItem: FoodItemVO)

    @Query("SELECT * FROM shopping_cart WHERE id = :id LIMIT 1")
    suspend fun getFoodItemById(id: Int): FoodItemVO?

    @Query("SELECT * FROM shopping_cart")
    suspend fun getAllFoodItems(): List<FoodItemVO>

    @Query("DELETE FROM shopping_cart")
    suspend fun deleteAllFoodItems()

    @Query("DELETE FROM shopping_cart WHERE id = :id")
    suspend fun deleteFoodItemById(id: Int)
}