package com.example.auth.ui.state

import android.os.Message
import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Error(val error: String) : AuthState()
    data class Success(val message: String) : AuthState()

}

sealed class AuthIntent {
    data class SignUp(val request: SignUpDomainRequest) : AuthIntent()
    data class Login(val request: LoginDomainRequest) : AuthIntent()
}