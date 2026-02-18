package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.TransactionModel
import com.example.pmis_android_studio.data.storage.TransactionDao
import kotlinx.coroutines.flow.Flow

class FinanceRepository(private val transactionDao: TransactionDao) {

    fun getAllTransactions(): Flow<List<TransactionModel>> = transactionDao.getAllTransactions()

    fun getIncome(): Flow<List<TransactionModel>> = transactionDao.getIncome()

    fun getExpenses(): Flow<List<TransactionModel>> = transactionDao.getExpenses()

    suspend fun addTransaction(transaction: TransactionModel) = transactionDao.insertTransaction(transaction)
    suspend fun deleteTransaction(transaction: TransactionModel) = transactionDao.deleteTransaction(transaction)
    fun getTotalIncome(): Flow<Float?> = transactionDao.getTotalIncome()
    fun getTotalExpenses(): Flow<Float?> = transactionDao.getTotalExpenses()
}
