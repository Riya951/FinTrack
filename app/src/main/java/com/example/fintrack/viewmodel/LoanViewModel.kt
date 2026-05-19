package com.example.fintrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fintrack.data.local.entity.LoanEntity
import com.example.fintrack.data.repository.LoanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoanViewModel @Inject constructor(
    private val repository: LoanRepository
) : ViewModel(){
    val loans = repository.getAllLoans()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = emptyList()
        )

    fun addLoan(
        loan: LoanEntity
    ){
        viewModelScope.launch {
            repository.insertLoan(loan)
        }
    }

    fun deleteLoan(
        loan: LoanEntity
    ){
        viewModelScope.launch {
            repository.deleteLoan(loan)
        }
    }
}