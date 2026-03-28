package com.example.auth.domain.repository

import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest
import com.example.auth.domain.model.response.LoginDomainResponse
import com.example.auth.domain.model.response.SuccessFullDomainResponse
import com.example.common.utils.NetworkResult
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun signUp(request: SignUpDomainRequest) : Flow<NetworkResult<SuccessFullDomainResponse>>
    suspend fun login(request: LoginDomainRequest) : Flow<NetworkResult<LoginDomainResponse>>
}