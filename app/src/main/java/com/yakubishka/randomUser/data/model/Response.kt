package com.yakubishka.randomUser.data.model

import com.google.gson.annotations.SerializedName

data class Response<T>(
    @SerializedName("results")
    val result: T
)