package com.expensetracker.app.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.expensetracker.app.model.Transaction
import java.util.*

@Dao
interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: Transaction): Long

    @Query("DELETE FROM transaction WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT * FROM transaction ORDER BY timestamp DESC")
    suspend fun getAll(): List<Transaction>

    @Query("SELECT SUM(amount) FROM transaction WHERE type = 'income'")
    suspend fun getTotalIncome(): Double

    @Query("SELECT SUM(amount) FROM transaction WHERE type = 'expense'")
    suspend fun getTotalExpense(): Double

    @Query("SELECT * FROM transaction WHERE type = 'income' ORDER BY timestamp DESC")
    suspend fun getIncomes(): List<Transaction>

    @Query("SELECT * FROM transaction WHERE type = 'expense' ORDER BY timestamp DESC")
    suspend fun getExpenses(): List<Transaction>
}
