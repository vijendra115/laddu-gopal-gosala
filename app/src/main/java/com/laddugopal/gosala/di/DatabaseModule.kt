package com.laddugopal.gosala.di

import android.content.Context
import androidx.room.Room
import com.laddugopal.gosala.data.local.GosalaDatabase
import com.laddugopal.gosala.data.repository.LocalGosalaRepository
import com.laddugopal.gosala.domain.GosalaRepository
import dagger.Module
import dagger.Provides
import dagger.Binds
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
 @Provides @Singleton
 fun database(@ApplicationContext context:Context):GosalaDatabase =
  Room.databaseBuilder(context,GosalaDatabase::class.java,"gosala.db").fallbackToDestructiveMigration().build()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
 @Binds @Singleton abstract fun repository(local:LocalGosalaRepository):GosalaRepository
}
