package com.example.auth.data.mapper

import com.example.auth.domain.model.request.LoginDomainRequest
import com.example.auth.domain.model.request.SignUpDomainRequest
import com.example.auth.domain.model.response.LoginDomainResponse
import com.example.auth.domain.model.response.SuccessFullDomainResponse
import com.example.auth.domain.model.response.UserDomainResponse
import com.example.remote.model.request.LoginRequest
import com.example.remote.model.request.SignUpRequest
import com.example.remote.model.response.LoginResponse
import com.example.remote.model.response.SuccessFullResponse
import com.example.remote.model.response.User

fun SignUpDomainRequest.toDomain(): SignUpRequest{
    return SignUpRequest(
        name = name,
        email = email,
        password = password
    )
}

fun SuccessFullResponse.toDomain() : SuccessFullDomainResponse{
    return SuccessFullDomainResponse(success = success)
}


fun LoginDomainRequest.toDomain(): LoginRequest{
    return LoginRequest(
        email = email,
        password = password
    )
}

fun LoginResponse.toDomain(): LoginDomainResponse{
    return LoginDomainResponse(
        message = message,
        token = token,
        user = user.toDomain(),
        tmdbApiKey = tmdbApiKey
    )
}

fun User.toDomain(): UserDomainResponse{
    return UserDomainResponse(
        id = id,
        name = name,
        email = email
    )
}