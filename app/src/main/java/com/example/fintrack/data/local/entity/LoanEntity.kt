package com.example.fintrack.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loans")
data class LoanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val borrowerName: String,

    val amount: Double,

    val paidAmount: Double,

    val interestRate: Double,

    val dueDate: String,

    val createdAt: Long

)
