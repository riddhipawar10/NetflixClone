package com.example.auth.ui.state

import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class SignUpSuccess(val message: String) : AuthState()
    data class LoginSuccess(val message: String) : AuthState()

    data class Error(val error: String) : AuthState()

}

sealed class AuthIntent {
    data class SignUp(val request: SignUpDomainRequest) : AuthIntent()
    data class Login(val request: LoginDomainRequest) : AuthIntent()
}