package com.example.datastore.module

import android.content.Context
import com.example.datastore.NetflixDatastore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DatastoreModule {

    @Singleton
    @Provides
    fun provideNetflixDatastore(@ApplicationContext context: Context): NetflixDatastore {
        return NetflixDatastore(context)
    }
}