package com.yakubishka.randomUser.di

import com.yakubishka.randomUser.data.network.IRetrofitConfigurator
import com.yakubishka.randomUser.data.network.UserNetworkApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface FeatureApi {

    companion object {

        @Singleton
        @Provides
        fun provideUserApi(configurator: IRetrofitConfigurator): UserNetworkApi =
            configurator.build().create(UserNetworkApi::class.java)
    }
}