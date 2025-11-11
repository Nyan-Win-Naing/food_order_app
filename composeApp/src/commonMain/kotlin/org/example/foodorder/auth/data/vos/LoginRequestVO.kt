package org.example.foodorder.auth.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestVO(
    @SerialName("email")
    val email: String,

    @SerialName("password")
    val password: String,

    @SerialName("fullname")
    val fullName: String?,
)