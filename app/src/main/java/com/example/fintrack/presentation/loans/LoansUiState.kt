package com.example.fintrack.presentation.loans

import com.example.fintrack.data.local.entity.LoanEntity

data class LoansUiState(
    val loans: List<LoanEntity> = emptyList(),
    val searchQuery: String = "",
    val selectedTab: String = "All"
)