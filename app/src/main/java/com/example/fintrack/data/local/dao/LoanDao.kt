package com.example.fintrack.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.fintrack.data.local.entity.LoanEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanDao{
    @Insert
    suspend fun insertLoan(
        loan: LoanEntity
    )
    @Update
    suspend fun updateLoan(
        loan: LoanEntity
    )
    @Delete
    suspend fun deleteLoan(
        loan: LoanEntity
    )
    @Query("SELECT * FROM loans ORDER BY createdAt DESC")
    fun getAllLoans(): Flow<List<LoanEntity>>

    @Query("SELECT * FROM loans WHERE id = :loanId")
    suspend fun getLoanById(
        loanId: Int
    ): LoanEntity
}