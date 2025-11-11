package org.example.foodorder.auth.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.example.foodorder.auth.data.vos.UserVO

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSingleUser(user: UserVO)

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getCurrentUser(): UserVO?

    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}