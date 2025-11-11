package org.example.foodorder.auth.state

import org.example.foodorder.auth.data.vos.UserVO

enum class RegisterStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}
data class RegisterState(
    val registerStatus: RegisterStatus = RegisterStatus.INITIAL,
    val loggedInUser: UserVO? = null,
    val error: String = "",
)