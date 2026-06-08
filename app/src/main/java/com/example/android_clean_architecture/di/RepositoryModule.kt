package com.example.android_clean_architecture.di

import com.example.android_clean_architecture.data.repository.MovieRepositoryImpl
import com.example.android_clean_architecture.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt Module for Repository bindings.
 * It binds the implementation in :data to the interface in :domain.
 * Moved to :app module to centralize dependency graph management.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMovieRepository(
        movieRepositoryImpl: MovieRepositoryImpl
    ): MovieRepository
}
