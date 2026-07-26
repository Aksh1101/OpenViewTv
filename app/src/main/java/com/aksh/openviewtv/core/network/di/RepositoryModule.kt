package com.aksh.openviewtv.core.network.di


import com.aksh.openviewtv.core.repository.PixabayVideoRepository
import com.aksh.openviewtv.core.repository.VideoRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindVideoRepository(
        repository: PixabayVideoRepository
    ): VideoRepository
}