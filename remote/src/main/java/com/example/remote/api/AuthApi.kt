package com.example.remote.api

import com.example.remote.model.request.LoginRequest
import com.example.remote.model.request.SignUpRequest
import com.example.remote.model.response.LoginResponse
import com.example.remote.model.response.SuccessFullResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/signup")
    suspend fun signUp(@Body request: SignUpRequest) : SuccessFullResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest) : LoginResponse
}