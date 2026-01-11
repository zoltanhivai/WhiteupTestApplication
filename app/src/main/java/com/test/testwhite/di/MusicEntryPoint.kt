package com.test.testwhite.di

import com.test.testwhite.data.repo.MusicManager
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface MusicEntryPoint {
    fun musicManager(): MusicManager
}