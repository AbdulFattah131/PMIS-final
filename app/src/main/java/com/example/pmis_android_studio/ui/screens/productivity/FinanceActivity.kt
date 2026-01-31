package com.example.pmis_android_studio.ui.screens.productivity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import android.widget.Toast

class FinanceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_finance)

        // Quick Action Buttons
        findViewById<MaterialButton>(R.id.btnAddIncome).setOnClickListener {
            // handle adding income
        }
        findViewById<MaterialButton>(R.id.btnAddExpense).setOnClickListener {
            // handle adding expense
        }
        findViewById<MaterialButton>(R.id.btnSetGoal).setOnClickListener {
            // handle setting a goal
        }

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_finance

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tasks -> startActivitySafe(TasksActivity::class.java)
                R.id.nav_finance -> true // already here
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