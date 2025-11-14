package com.yakubishka.randomUser.data.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.time.Duration
import javax.inject.Inject

internal class RetrofitConfigurator @Inject constructor() : IRetrofitConfigurator {

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(
            interceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        ).callTimeout(Duration.ofMinutes(5))
        .build()

    override fun build(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    private companion object {

        const val BASE_URL = "https://randomuser.me/"
    }
}