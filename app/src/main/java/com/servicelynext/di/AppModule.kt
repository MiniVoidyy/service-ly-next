package com.servicelynext.di

import com.servicelynext.domain.InMemoryServiceRepository
import com.servicelynext.domain.ServiceRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideServiceRepository(): ServiceRepository {
        return InMemoryServiceRepository()
    }
}
