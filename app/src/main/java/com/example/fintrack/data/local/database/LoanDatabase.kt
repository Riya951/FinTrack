package com.example.fintrack.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.fintrack.data.local.dao.LoanDao
import com.example.fintrack.data.local.entity.LoanEntity

@Database(
    entities = [LoanEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LoanDatabase : RoomDatabase(){
    abstract fun loanDao(): LoanDao

}