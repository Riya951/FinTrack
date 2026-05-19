package com.example.fintrack.presentation.newloan

data class NewLoanUiState(
    val borrowerName: String = "",
    val phone: String = "",
    val amount: String = "",
    val interestRate: String = "",
    val periodMonths: String = "1",
    val startDate: String = "",
    val notes: String = "",
    val totalInterest: Double = 0.0,
    val totalAmount: Double = 0.0,
    val dueDate: String = ""
)