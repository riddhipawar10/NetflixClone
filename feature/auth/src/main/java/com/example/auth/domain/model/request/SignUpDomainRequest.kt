package com.example.auth.domain.model.request

data class SignUpDomainRequest(
    val name : String? =  "",
    val email : String? =  "",
    val password : String? =  ""
)
