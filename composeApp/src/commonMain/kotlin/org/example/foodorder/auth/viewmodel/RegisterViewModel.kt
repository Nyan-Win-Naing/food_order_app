package org.example.foodorder.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.auth.data.AuthRepository
import org.example.foodorder.auth.data.vos.LoginRequestVO
import org.example.foodorder.auth.state.LoginStatus
import org.example.foodorder.auth.state.RegisterState
import org.example.foodorder.auth.state.RegisterStatus

class RegisterViewModel : ViewModel() {
    val authRepository = AuthRepository

    private val _state = MutableStateFlow(RegisterState())

    val state = _state.asStateFlow()

    fun onTapRegister(email: String, password: String, fullName: String) {
        _state.update {
            it.copy(registerStatus = RegisterStatus.LOADING)
        }

        viewModelScope.launch {
            try {
                val loggedInUser = authRepository.register(
                    LoginRequestVO(
                        email = email,
                        password = password,
                        fullName = fullName
                    )
                )

                _state.update {
                    it.copy(
                        registerStatus = RegisterStatus.SUCCESS,
                        loggedInUser = loggedInUser
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(error = e.message ?: "Register Error", registerStatus = RegisterStatus.ERROR)
                }
            }
        }
    }
}