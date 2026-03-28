package com.example.remote.model.request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SignUpRequest (
    @SerializedName("name") @Expose val name: String? = "",
    @SerializedName("email") @Expose val email: String? = "",
    @SerializedName("password") @Expose val password: String? = ""
)
