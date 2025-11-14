package com.yakubishka.randomUser.di

import com.yakubishka.randomUser.data.network.IRetrofitConfigurator
import com.yakubishka.randomUser.data.network.RetrofitConfigurator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface AppModule  {

    @Binds
    @Singleton
    fun bindRetrofit(impl: RetrofitConfigurator): IRetrofitConfigurator
}