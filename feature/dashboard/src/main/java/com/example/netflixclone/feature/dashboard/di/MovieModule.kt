package com.example.netflixclone.feature.dashboard.di

import com.example.netflixclone.feature.dashboard.data.repository.MovieRepositoryImpl
import com.example.netflixclone.feature.dashboard.data.usecase.MovieUseCase
import com.example.netflixclone.feature.dashboard.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
object MovieModule {

    @Provides
    @Singleton
    fun provideMovieRepository(repository: MovieRepositoryImpl) : MovieRepository {
        return repository
    }

    @Singleton
    @Provides
    fun provideMovieUseCase(repository: MovieRepository) : MovieUseCase {
        return MovieUseCase(repository)
    }
}