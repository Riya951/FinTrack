package com.example.fintrack.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fintrack.data.local.dao.LoanDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val loanDao: LoanDao
) : ViewModel(){
    private val _uiState =
        MutableStateFlow(DashboardUiState())
    val uiState =
        _uiState.asStateFlow()
    init {
        observeDashboard()
    }
    private fun observeDashboard(){
        viewModelScope.launch {
            loanDao.getAllLoans().collect { loans ->
                val totalLent =
                    loans.sumOf { it.amount}
                val expectedReturn =
                        loans.sumOf {
                            it.amount +
                                    (it.amount *
                                            it.interestRate / 100)
                        }
                        val totalCollected =
                            loans.sumOf { it.paidAmount }
                        val activeLoans =
                            loans.count()
                        val overdueLoans =
                            loans.count{
                                it.paidAmount <it.amount
                            }
                        val collectedLoans = loans.count{
                            it.paidAmount >= it.amount
                        }

                        _uiState.value =
                            DashboardUiState(
                                totalLent = totalLent,

                                expectedReturn =
                                    expectedReturn,

                                totalCollected =
                                    totalCollected,
                                activeLoans =
                                    activeLoans,
                                overdueLoans =
                                    overdueLoans,
                                collectedLoans =
                                    collectedLoans

                            )
                        }
                }
            }
        }
