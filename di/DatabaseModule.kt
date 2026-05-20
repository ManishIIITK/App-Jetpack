package com.cipher.again.di

import android.content.Context
import androidx.room.Room
import com.cipher.again.data.local.dao.UserDao
import com.cipher.again.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule{

    @Provides
    @Singleton
    fun provideDatabase(
      @ApplicationContext  context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context, AppDatabase::class.java,"user_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao{
        return database.userDao()
    }
}