package org.example.foodorder.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.auth.data.AuthRepository
import org.example.foodorder.auth.data.vos.LoginRequestVO
import org.example.foodorder.auth.state.LoginState
import org.example.foodorder.auth.state.LoginStatus

class LoginViewModel : ViewModel() {
    val authRepository = AuthRepository

    private val _state = MutableStateFlow(LoginState())

    val state = _state.asStateFlow()

    fun onTapLogin(email: String, password: String): Unit {
        _state.update {
            it.copy(loginStatus = LoginStatus.LOADING)
        }
        viewModelScope.launch {
            try {
                val loggedInUser = authRepository.login(
                    LoginRequestVO(
                        email = email,
                        password = password,
                        fullName = null
                    )
                )
                _state.update {
                    it.copy(
                        loginStatus = LoginStatus.SUCCESS,
                        loggedInUser = loggedInUser
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(error = e.message ?: "", loginStatus = LoginStatus.ERROR)
                }
            }
        }
    }
}