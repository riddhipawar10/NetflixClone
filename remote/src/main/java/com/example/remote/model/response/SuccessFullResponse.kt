package com.example.remote.model.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SuccessFullResponse(
    @SerializedName("success") @Expose val success: String = "",
)
