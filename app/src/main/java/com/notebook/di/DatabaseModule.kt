package com.notebook.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import com.notebook.data.dao.RecordDb
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        RecordDb::class.java,
        "record"
    ).build()

    @Singleton
    @Provides
    fun provideDao(database: RecordDb) = database.recordDao()
}