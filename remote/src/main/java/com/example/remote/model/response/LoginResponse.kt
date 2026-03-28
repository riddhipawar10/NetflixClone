package com.example.remote.model.response

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("message")val message: String,
    @SerializedName("token")val token: String,
    @SerializedName("user")val user: User,
    @SerializedName("tmdbApiKey")val tmdbApiKey: String
)

data class User(
    @SerializedName("id") val id : String,
    @SerializedName("name") val name : String,
    @SerializedName("email") val email : String
)
