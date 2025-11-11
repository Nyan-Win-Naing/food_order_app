package org.example.foodorder.auth.state

import org.example.foodorder.auth.data.vos.UserVO

enum class LoginStatus {
    INITIAL,
    LOADING,
    SUCCESS,
    ERROR,
}
data class LoginState(
    val loginStatus: LoginStatus = LoginStatus.INITIAL,
    val loggedInUser: UserVO? = null,
    val error: String = "",
)