package com.yakubishka.randomUser.data.network

import retrofit2.Retrofit

internal interface IRetrofitConfigurator {

    fun build(): Retrofit
}