package com.example.pmis_android_studio.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amount: Float,
    val type: String, // "income" or "expense"
    val category: String,
    val date: Long // timestamp in millis
)
