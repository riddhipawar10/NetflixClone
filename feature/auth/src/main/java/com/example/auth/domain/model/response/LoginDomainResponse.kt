package com.example.auth.domain.model.response

data class LoginDomainResponse(
    val message :  String,
    val token :  String,
    val user :  UserDomainResponse,
    val tmdbApiKey : String
)

data class UserDomainResponse(
    val id : String,
    val name : String,
    val email : String
)
