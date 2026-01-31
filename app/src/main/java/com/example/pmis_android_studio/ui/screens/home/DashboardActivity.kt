package com.example.pmis_android_studio.ui.screens.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import android.widget.Toast

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_tasks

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
                R.id.nav_wellness -> {
                    startActivity(Intent(this, WellnessActivity::class.java))
                    true
                }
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

        // Quick Action Buttons
        findViewById<MaterialButton>(R.id.btnAddTask).setOnClickListener {
            startActivity(Intent(this, TasksActivity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnLogExpense).setOnClickListener {
            startActivity(Intent(this, FinanceActivity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnLogWellness).setOnClickListener {
            startActivity(Intent(this, WellnessActivity::class.java))
        }
    }
}