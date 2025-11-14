package com.yakubishka.randomUser.data.model

import com.google.gson.annotations.SerializedName

internal data class UserDto(
    @SerializedName("name")
    val name: UserNameDto,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("picture")
    val picture: UserPictureDto,
    @SerializedName("location")
    val location: UserLocationDto,
)

internal data class UserNameDto(
    @SerializedName("title")
    val title: String,
    @SerializedName("first")
    val first: String,
    @SerializedName("last")
    val last: String,
)

internal data class UserPictureDto(
    @SerializedName("medium")
    val medium: String,
    @SerializedName("large")
    val large: String,
)

internal data class UserLocationDto(
    @SerializedName("city")
    val city: String,
    @SerializedName("country")
    val country: String,
)