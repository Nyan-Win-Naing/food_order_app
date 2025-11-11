package org.example.foodorder.auth.network.api_service.impls

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.example.foodorder.auth.data.vos.LoginRequestVO
import org.example.foodorder.auth.data.vos.UserVO
import org.example.foodorder.auth.network.api_service.AuthApiService
import org.example.foodorder.core.network.HttpClientProvider
import org.example.foodorder.core.network.transformResult
import org.example.foodorder.core.utils.LOGIN
import org.example.foodorder.core.utils.REGISTER

object AuthApiServiceImpl: AuthApiService {
    override suspend fun login(
        loginRequestVO: LoginRequestVO
    ): UserVO? {
        val httpResponse = HttpClientProvider.httpClient.post(LOGIN) {
            setBody(loginRequestVO)
        }
        return transformResult<UserVO?>(httpResponse)
    }

    override suspend fun register(loginRequestVO: LoginRequestVO): UserVO? {
        val httpResponse = HttpClientProvider.httpClient.post(REGISTER) {
            setBody(loginRequestVO)
        }

        return transformResult<UserVO?>(httpResponse)
    }
}