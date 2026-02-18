package com.example.pmis_android_studio.data.storage

import androidx.room.*
import com.example.pmis_android_studio.data.models.TransactionModel
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    // Get all transactions ordered by newest first
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionModel>>

    // Get only income transactions
    @Query("SELECT * FROM transactions WHERE type = 'income' ORDER BY date DESC")
    fun getIncome(): Flow<List<TransactionModel>>

    // Get only expense transactions
    @Query("SELECT * FROM transactions WHERE type = 'expense' ORDER BY date DESC")
    fun getExpenses(): Flow<List<TransactionModel>>

    // Insert transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionModel)

    // Get total income (for dashboard)
    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'income'")
    fun getTotalIncome(): Flow<Float?>

    // Get total expenses (for dashboard)
    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'expense'")
    fun getTotalExpenses(): Flow<Float?>

    // Delete transaction
    @Delete
    suspend fun deleteTransaction(transaction: TransactionModel)
}
