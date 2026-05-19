package com.example.fintrack.presentation.dashboard

data class DashboardUiState(
    val totalLent: Double = 0.0,
    val expectedReturn: Double = 0.0,
    val totalCollected: Double = 0.0,
    val activeLoans: Int = 0,
    val overdueLoans: Int = 0,
    val collectedLoans: Int = 0
)