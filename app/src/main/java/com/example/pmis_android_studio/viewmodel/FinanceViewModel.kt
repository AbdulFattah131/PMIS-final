package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.TransactionModel
import com.example.pmis_android_studio.data.repositories.FinanceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FinanceViewModel(private val repository: FinanceRepository) : ViewModel() {

    private val _transactions = MutableStateFlow<List<TransactionModel>>(emptyList())
    val transactions: StateFlow<List<TransactionModel>> get() = _transactions

    private val _totalIncome = MutableStateFlow(0f)
    val totalIncome: StateFlow<Float> get() = _totalIncome

    private val _totalExpenses = MutableStateFlow(0f)
    val totalExpenses: StateFlow<Float> get() = _totalExpenses

    private val _balance = MutableStateFlow(0f)
    val balance: StateFlow<Float> get() = _balance

    init {
        refreshFinanceData()
    }

    private fun refreshFinanceData() {
        viewModelScope.launch {
            repository.getAllTransactions().collectLatest { _transactions.value = it }
        }
        viewModelScope.launch {
            repository.getTotalIncome().collectLatest { income ->
                _totalIncome.value = income ?: 0f
                _balance.value = _totalIncome.value - _totalExpenses.value
            }
        }
        viewModelScope.launch {
            repository.getTotalExpenses().collectLatest { expenses ->
                _totalExpenses.value = expenses ?: 0f
                _balance.value = _totalIncome.value - _totalExpenses.value
            }
        }
    }

    fun addTransaction(transaction: TransactionModel) = viewModelScope.launch {
        repository.addTransaction(transaction)
        // refreshFinanceData() will auto-update via Flow
    }

    fun deleteTransaction(transaction: TransactionModel) = viewModelScope.launch {
        repository.deleteTransaction(transaction)
    }
}
