package com.example.pmis_android_studio.ui.screens.productivity

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.TransactionModel
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import com.example.pmis_android_studio.data.storage.AppDatabase // Added this import
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FinanceActivity : AppCompatActivity() {

    private lateinit var rvTransactions: RecyclerView
    private lateinit var txnAdapter: TransactionAdapter
    // Fix 1: Store the database as a class property so it can be accessed in other functions
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_finance)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens

        // Initialize the database
        db = DatabaseProvider.getDatabase(this)

        rvTransactions = findViewById(R.id.rvTransactions)
        txnAdapter = TransactionAdapter()
        rvTransactions.layoutManager = LinearLayoutManager(this@FinanceActivity)
        rvTransactions.adapter = txnAdapter

        lifecycleScope.launch {
            db.transactionDao().getAllTransactions().collectLatest { list ->
                txnAdapter.submitList(list)
                findViewById<View>(R.id.rvTransactionsEmpty).visibility =
                    if (list.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        findViewById<MaterialButton>(R.id.btnAddIncome).setOnClickListener {
            // Fix 2: Passing 'db' correctly
            showTransactionDialog(db, "income")
        }

        findViewById<MaterialButton>(R.id.btnAddExpense).setOnClickListener {
            // Ensure this activity exists in your manifest
            startActivity(Intent(this, com.example.pmis_android_studio.LogExpenseActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnSetGoal).setOnClickListener {
            showGoalDialog()
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_finance
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> startActivitySafe(DashboardActivity::class.java)
                R.id.nav_finance -> true
                R.id.nav_wellness -> startActivitySafe(WellnessActivity::class.java)
                R.id.nav_tasks -> startActivitySafe(TasksActivity::class.java)
                R.id.nav_ai -> startActivitySafe(AIAssistantActivity::class.java)
                else -> false
            }
        }
    }

    // Fix 3: Change parameter type from 'DatabaseProvider' to 'AppDatabase'
    private fun showTransactionDialog(database: AppDatabase, type: String) {
        val amountInput = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
            hint = "Amount"
        }

        val categoryInput = EditText(this).apply { hint = "Category (optional)" }

        val layout = LinearLayoutCompat(this).apply {
            orientation = LinearLayoutCompat.VERTICAL
            val lp = LinearLayoutCompat.LayoutParams(
                LinearLayoutCompat.LayoutParams.MATCH_PARENT,
                LinearLayoutCompat.LayoutParams.WRAP_CONTENT
            )
            setPadding(50, 20, 50, 0) // Better visual padding
            amountInput.layoutParams = lp
            categoryInput.layoutParams = lp
            addView(amountInput)
            addView(categoryInput)
        }

        AlertDialog.Builder(this)
            .setTitle(if (type == "income") "Add Income" else "Add Expense")
            .setView(layout)
            .setPositiveButton("Save") { _, _ ->
                val amountText = amountInput.text.toString()
                val amount = amountText.toFloatOrNull()
                val category = categoryInput.text.toString().trim().ifEmpty { type.replaceFirstChar { it.uppercase() } }

                if (amount == null) {
                    Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                lifecycleScope.launch {
                    try {
                        database.transactionDao().insertTransaction(
                            TransactionModel(
                                amount = amount,
                                type = type,
                                category = category,
                                date = System.currentTimeMillis()
                            )
                        )
                        // Use this context for Toast
                        Toast.makeText(this@FinanceActivity, "${type.replaceFirstChar { it.uppercase() }} added", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        e.printStackTrace()
                        Toast.makeText(this@FinanceActivity, "Failed to add $type", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showGoalDialog() {
        val input = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
            hint = "0.00"
        }
        AlertDialog.Builder(this)
            .setTitle("Set Savings Goal")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val amount = input.text.toString().toFloatOrNull()
                if (amount == null) {
                    Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Goal set: $amount", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_global, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.menu_main -> {
                openMainScreen(MainActivity::class.java)
                true
            }
            R.id.menu_analytics -> {
                openMainScreen(AnalyticsActivity::class.java)
                true
            }
            R.id.menu_profile -> {
                openNonMainScreen(ProfileActivity::class.java)
                true
            }
            R.id.menu_settings -> {
                openNonMainScreen(SettingsActivity::class.java)
                true
            }
            R.id.menu_login -> {
                openNonMainScreen(LoginActivity::class.java)
                true
            }
            R.id.menu_details -> {
                openNonMainScreen(DetailsActivity::class.java)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun openMainScreen(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }

    private fun openNonMainScreen(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        startActivity(intent)
    }

    private fun startActivitySafe(cls: Class<*>): Boolean {
        return try {
            val intent = Intent(this, cls)
            intent.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to open ${cls.simpleName}", Toast.LENGTH_SHORT).show()
            false
        }
    }
}