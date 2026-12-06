package com.expensetracker.app.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Transaction(
    val id: Long = 0,
    val title: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val type: String = "expense", // "income" or "expense"
    val date: String = "",
    val timestamp: Long = 0
) : Parcelable
