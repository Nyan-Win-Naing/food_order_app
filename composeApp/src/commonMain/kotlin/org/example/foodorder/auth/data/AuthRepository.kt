package org.example.foodorder.auth.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.example.foodorder.auth.data.vos.LoginRequestVO
import org.example.foodorder.auth.data.vos.UserVO
import org.example.foodorder.auth.network.api_service.AuthApiService
import org.example.foodorder.auth.network.api_service.impls.AuthApiServiceImpl
import org.example.foodorder.core.persistence.AppDatabaseProvider

object AuthRepository {
    val authApiService: AuthApiService = AuthApiServiceImpl

    val appDatabase = AppDatabaseProvider.appDatabase

    suspend fun login(loginRequestVO: LoginRequestVO): UserVO? {
        return withContext(Dispatchers.IO) {
            val response = authApiService.login(loginRequestVO)

            launch {
                appDatabase.userDao().deleteAllUsers();
                response?.let {
                    appDatabase.userDao().insertSingleUser(response)
                }
            }
            return@withContext response
        }
    }

    suspend fun register(loginRequestVO: LoginRequestVO): UserVO? {
        return withContext(Dispatchers.IO) {
            val response = authApiService.register(loginRequestVO)
            launch {
                appDatabase.userDao().deleteAllUsers();
                response?.let {
                    appDatabase.userDao().insertSingleUser(response)
                }
            }
            return@withContext response
        }
    }

    suspend fun getCurrentUser() : UserVO? {
        return appDatabase.userDao().getCurrentUser()
    }
}