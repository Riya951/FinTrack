package com.example.fintrack.presentation.loans

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Query
import androidx.room.util.query
import com.example.fintrack.data.local.dao.LoanDao
import com.example.fintrack.data.local.entity.LoanEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoansViewModel @Inject constructor(
    private val loanDao: LoanDao
) : ViewModel() {
    private val _uiState =
        MutableStateFlow(LoansUiState())

    val uiState =
        _uiState.asStateFlow()

    init {
        observeLoans()
    }

    private fun observeLoans() {

        viewModelScope.launch {

            loanDao.getAllLoans().collect { loans ->

                _uiState.update {
                    it.copy(
                        loans = filterLoans(
                            loans = loans,
                            query = it.searchQuery,
                            tab = it.selectedTab
                        )
                    )
                }
            }
        }
    }

    fun updateSearch(query: String) {
        _uiState.update {
            it.copy(
                searchQuery = query
            )
        }
        refreshFilters()
    }

    fun updateTab(tab: String) {
        _uiState.update {
            it.copy(
                selectedTab = tab
            )
        }
        refreshFilters()
    }

    private fun refreshFilters() {
        viewModelScope.launch {
            loanDao.getAllLoans().first().let { loans ->
                val state = _uiState.value

                _uiState.update {
                    it.copy(
                        loans = filterLoans(
                            loans,
                            state.searchQuery,
                            state.selectedTab
                        )
                    )
                }
            }
        }
    }

    private fun filterLoans(
        loans: List<LoanEntity>,
        query: String,
        tab: String
    ): List<LoanEntity> {
        return loans.filter { loan ->
            val matchesSearch =
                loan.borrowerName.contains(
                    query,
                    ignoreCase = true

                )

            val matchesTab = when (tab) {
                "Active" ->
                    loan.paidAmount < loan.amount

                "Collected" ->
                    loan.paidAmount >= loan.amount

                "Overdue" ->
                    loan.paidAmount < loan.amount

                else -> true
            }
            matchesSearch && matchesTab
        }
    }
}
