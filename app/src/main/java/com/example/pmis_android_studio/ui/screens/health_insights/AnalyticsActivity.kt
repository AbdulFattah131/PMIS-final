package com.example.pmis_android_studio.ui.screens.health_insights

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class AnalyticsActivity : AppCompatActivity() {

    private lateinit var rvAnalyticsCards: RecyclerView
    private val analyticsItems = listOf(
        "Task Completion",
        "Monthly Balance",
        "Wellness Score",
        "Active Goals",
        "Steps Walked"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_analytics)

        // RecyclerView setup
        rvAnalyticsCards = findViewById(R.id.rvAnalyticsCards)
        rvAnalyticsCards.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvAnalyticsCards.adapter = AnalyticsAdapter(analyticsItems)

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_analytics // highlight Analytics initially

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
                R.id.nav_analytics -> true // already here
                R.id.nav_ai -> {
                    startActivity(Intent(this, AIAssistantActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}