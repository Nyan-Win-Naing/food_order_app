package org.example.foodorder.auth.network.api_service

import org.example.foodorder.auth.data.vos.LoginRequestVO
import org.example.foodorder.auth.data.vos.UserVO

interface AuthApiService {
    suspend fun login(loginRequestVO: LoginRequestVO): UserVO?
    suspend fun register(loginRequestVO: LoginRequestVO): UserVO?
}