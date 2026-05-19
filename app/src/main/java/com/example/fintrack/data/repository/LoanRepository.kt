package com.example.fintrack.data.repository

import com.example.fintrack.data.local.dao.LoanDao
import com.example.fintrack.data.local.entity.LoanEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoanRepository @Inject constructor(
    private val loanDao: LoanDao
){
    fun getAllLoans(): Flow<List<LoanEntity>>{
        return loanDao.getAllLoans()
    }

    suspend fun insertLoan(
        loan : LoanEntity
    ){
        loanDao.insertLoan(loan)
    }
    suspend fun deleteLoan(
        loan: LoanEntity
    ){
        loanDao.deleteLoan(loan)
    }
}