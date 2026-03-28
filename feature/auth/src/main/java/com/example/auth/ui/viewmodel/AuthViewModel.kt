package com.example.auth.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest
import com.example.auth.domain.model.response.SuccessFullDomainResponse
import com.example.auth.domain.repository.AuthRepository
import com.example.auth.ui.state.AuthIntent
import com.example.auth.ui.state.AuthState
import com.example.common.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class AuthViewModel @Inject constructor(private val authRepository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state  :  StateFlow<AuthState> = _state

    val intent = Channel<AuthIntent>(Channel.UNLIMITED)

    init {
        handleIntent()
    }

    private fun handleIntent(){
        viewModelScope.launch {
            intent.consumeAsFlow().collect {
                when(it){
                    is AuthIntent.SignUp -> signUp(it.request)
                    is AuthIntent.Login -> login(it.request)
                }
            }
        }
    }

    private fun login(request: LoginDomainRequest) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = authRepository.login(request)
                response.collect { result ->
                    when (result) {
                        is NetworkResult.Success -> _state.value =
                            AuthState.Success(
                                result.data?.message ?:
                                "LoginSuccessful"
                            )

                        is NetworkResult.Error -> _state.value =
                            AuthState.Error(result.message.toString())

                        is NetworkResult.Loading -> _state.value = AuthState.Loading
                    }
                }
            } catch (e : Exception) {
                _state.value = AuthState.Error(e.message.toString())
            }
        }
    }
    private fun signUp(request: SignUpDomainRequest) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = authRepository.signUp(request)
                response.collect { result ->
                    when (result) {
                        is NetworkResult.Success -> _state.value =
                            AuthState.Success(result.data?.success.toString())

                        is NetworkResult.Error -> _state.value =
                            AuthState.Error(result.message.toString())

                        is NetworkResult.Loading -> _state.value = AuthState.Loading
                    }
                }
            } catch (e : Exception) {
                _state.value = AuthState.Error(e.message.toString())
            }
        }
    }
}