package com.example.pmis_android_studio.ui.screens.productivity

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class TasksActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tasks)

        // Setup spinners
        val prioritySpinner = findViewById<Spinner>(R.id.spinner_priority)
        val statusSpinner = findViewById<Spinner>(R.id.spinner_status)

        val priorities = arrayOf("All Priorities", "High", "Medium", "Low")
        val statuses = arrayOf("All Status", "Active", "Completed")

        prioritySpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
            .apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        statusSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statuses)
            .apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        // Quick action buttons
        findViewById<MaterialButton>(R.id.btnAddTask).setOnClickListener { /* handle adding task */ }
        findViewById<MaterialButton>(R.id.btnLogExpense).setOnClickListener { /* handle logging expense */ }
        findViewById<MaterialButton>(R.id.btnLogWellness).setOnClickListener { /* handle logging wellness */ }

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_tasks

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tasks -> true
                R.id.nav_finance -> startActivitySafe(FinanceActivity::class.java)
                R.id.nav_wellness -> startActivitySafe(WellnessActivity::class.java)
                R.id.nav_analytics -> startActivitySafe(AnalyticsActivity::class.java)
                R.id.nav_ai -> startActivitySafe(AIAssistantActivity::class.java)
                else -> false
            }
        }
    }

    private fun startActivitySafe(cls: Class<*>): Boolean {
        return try {
            startActivity(Intent(this, cls))
            true
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to open ${cls.simpleName}", Toast.LENGTH_SHORT).show()
            false
        }
    }
}