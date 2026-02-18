package com.example.pmis_android_studio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.pmis_android_studio.data.models.TransactionModel
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import kotlinx.coroutines.launch

class LogExpenseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_expense)

        val etAmount = findViewById<EditText>(R.id.etExpenseAmount)
        val etDesc = findViewById<EditText>(R.id.etExpenseDesc)
        val btnSave = findViewById<Button>(R.id.btnSaveExpense)

        val db = DatabaseProvider.getDatabase(this)

        btnSave.setOnClickListener {

            val amountText = etAmount.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (amountText.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountText.toFloatOrNull()

            if (amount == null) {
                Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val category = if (desc.isNotEmpty()) desc else "Misc"
                    val transaction = TransactionModel(amount = amount, type = "expense", category = category, date = System.currentTimeMillis())
                    db.transactionDao().insertTransaction(transaction)
                    setResult(RESULT_OK)
                    Toast.makeText(this@LogExpenseActivity, "Expense saved!", Toast.LENGTH_SHORT).show()
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@LogExpenseActivity, "Failed to save expense", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
