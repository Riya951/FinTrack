package com.example.fintrack.presentation.newloan

import android.icu.util.Calendar
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fintrack.data.local.dao.LoanDao
import com.example.fintrack.data.local.entity.LoanEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class NewLoanViewModel @Inject constructor(
    private val loanDao: LoanDao
) : ViewModel(){
    private val _uiState =
        MutableStateFlow(NewLoanUiState())
    val uiState =
        _uiState.asStateFlow()

    fun updateBorrowerName(value: String){
        _uiState.update {
            it.copy(
                borrowerName = value
            )
        }
    }

    fun updatePhone(value: String){
        _uiState.update {
            it.copy(phone = value)
        }
    }

    fun updateAmount(value: String){
        _uiState.update {
            it.copy(amount = value)
        }
        calculateProjection()
    }
    fun updateInterest(value: String){
        _uiState.update {
            it.copy(
                interestRate = value
            )
        }
        calculateProjection()
    }

    fun updatePeriod(value: String){
        _uiState.update {
            it.copy(
                periodMonths = value
            )
        }
        calculateProjection()
    }
    fun updateStartDate(value: String){
        _uiState.update {
            it.copy(
                startDate = value

            )
        }
        calculateProjection()

    }
    fun updateNotes(value: String){
        _uiState.update {
            it.copy(
                notes = value
            )
        }
    }
    private fun calculateProjection(){
        val state = _uiState.value
        val principal =
            state.amount.toDoubleOrNull() ?: 0.0

        val interest =
            state.interestRate.toDoubleOrNull()
                ?: 0.0
        val months =
            state.periodMonths.toIntOrNull()
                ?: 1
        val totalInterest =
            principal *
                    (interest / 100)*
                    (months / 12.0)
        val totalAmount =
            principal + totalInterest
        val dueDate =
            generateDueDate(months)

        _uiState.update {
            it.copy(
                totalInterest = totalInterest,
                totalAmount = totalAmount,
                dueDate = dueDate
            )
        }
    }
    private fun generateDueDate(
        months: Int
        ): String{
        val calendar =
            Calendar.getInstance()

        calendar.add(
            Calendar.MONTH,
            months
        )
        return SimpleDateFormat(
            "dd MM yyyy",
            Locale.getDefault()
        ).format(calendar.time)
    }
    fun saveLoan(){
        viewModelScope.launch {
            val state = _uiState.value
            loanDao.insertLoan(
                LoanEntity(
                    borrowerName =
                        state.borrowerName,
                    amount =
                        state.amount.toDouble(),

                    paidAmount = 0.0,
                    interestRate =
                        state.interestRate.toDouble(),
                    dueDate = state.dueDate,
                    createdAt =
                        System.currentTimeMillis()
                )
            )
        }
    }
}