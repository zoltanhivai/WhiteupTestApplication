package com.test.testwhite.di

import android.content.Context
import com.test.testwhite.data.repo.MusicManager
import com.test.testwhite.data.repo.PrefsManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun providePrefs(@ApplicationContext context: Context): PrefsManager =
        PrefsManager(context)

    @Provides
    @Singleton
    fun provideMusicManager(@ApplicationContext context: Context): MusicManager =
        MusicManager(context)
}