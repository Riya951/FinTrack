package com.example.fintrack.di

import android.content.Context
import androidx.room.Room
import com.example.fintrack.data.local.dao.LoanDao
import com.example.fintrack.data.local.database.LoanDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): LoanDatabase {

        return Room.databaseBuilder(
            context,
            LoanDatabase::class.java,
            "loan_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideLoanDao(
        database: LoanDatabase
    ): LoanDao {

        return database.loanDao()
    }
}