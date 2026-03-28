package com.example.auth.data.repository

import com.example.auth.data.mapper.toDomain
import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest
import com.example.auth.domain.model.response.LoginDomainResponse
import com.example.auth.domain.model.response.SuccessFullDomainResponse
import com.example.auth.domain.repository.AuthRepository
import com.example.common.utils.NetworkResult
import com.example.remote.api.AuthApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(private val authApi: AuthApi) : AuthRepository {

    override suspend fun signUp(request: SignUpDomainRequest): Flow<NetworkResult<SuccessFullDomainResponse>>  = flow{
        emit(NetworkResult.Loading())
        try {
            val response = authApi.signUp(request.toDomain())
            emit(NetworkResult.Success(response.toDomain()))
        } catch (e : Exception) {
            emit(NetworkResult.Error(e.message.toString()))
        }
    }

    override suspend fun login(request: LoginDomainRequest): Flow<NetworkResult<LoginDomainResponse>> =
        flow{
            emit(NetworkResult.Loading())
                try {
                    val response = authApi.login(request.toDomain())
                    emit(NetworkResult.Success(response.toDomain()))
                } catch (e : Exception) {
                    emit(NetworkResult.Error(e.message.toString()))
                }
        }
}