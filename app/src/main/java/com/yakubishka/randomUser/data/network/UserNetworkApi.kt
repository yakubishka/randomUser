package com.yakubishka.randomUser.data.network

import com.yakubishka.randomUser.data.model.Response
import com.yakubishka.randomUser.data.model.UserDto
import retrofit2.http.GET

internal interface UserNetworkApi {

    @GET("api/?results=200&seed=2131")
    suspend fun getUsers(): Response<List<UserDto>>
}