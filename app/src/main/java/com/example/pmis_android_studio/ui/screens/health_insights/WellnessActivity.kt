package com.example.pmis_android_studio.ui.screens.health_insights

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class WellnessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wellness)

        // Quick Action Buttons
        findViewById<MaterialButton>(R.id.btnLogWellness).setOnClickListener {
            // TODO: Handle Log Wellness click
        }
        findViewById<MaterialButton>(R.id.btnAddTask).setOnClickListener {
            // TODO: Handle Add Task click
        }
        findViewById<MaterialButton>(R.id.btnLogExpense).setOnClickListener {
            // TODO: Handle Log Expense click
        }

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_wellness // highlight Wellness at startup

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tasks -> {
                    startActivity(Intent(this, TasksActivity::class.java))
                    true
                }
                R.id.nav_finance -> {
                    startActivity(Intent(this, FinanceActivity::class.java))
                    true
                }
                R.id.nav_wellness -> true // already here
                R.id.nav_analytics -> {
                    startActivity(Intent(this, AnalyticsActivity::class.java))
                    true
                }
                R.id.nav_ai -> {
                    startActivity(Intent(this, AIAssistantActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}