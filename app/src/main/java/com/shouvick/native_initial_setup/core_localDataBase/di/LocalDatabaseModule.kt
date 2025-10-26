package com.shouvick.native_initial_setup.core_localDataBase.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object LocalDatabaseModule {

//    @Provides
//    @Singleton
//    fun provideDataBase(@ApplicationContext context : Context) : Database {
//       return Room.databaseBuilder(context = context, klass = ).build()
//
//    }
}