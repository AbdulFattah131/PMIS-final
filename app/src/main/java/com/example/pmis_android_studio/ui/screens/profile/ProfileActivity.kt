package com.example.pmis_android_studio.ui.screens.profile

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.utils.PrefsHelper
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)

        // Fetch data from SharedPreferences
        tvName.text = PrefsHelper.getString(this, "user_name")
        tvEmail.text = PrefsHelper.getString(this, "user_email")

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_ai

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tasks -> startActivitySafe(TasksActivity::class.java)
                R.id.nav_finance -> startActivitySafe(FinanceActivity::class.java)
                R.id.nav_wellness -> startActivitySafe(WellnessActivity::class.java)
                R.id.nav_analytics -> startActivitySafe(AnalyticsActivity::class.java)
                R.id.nav_ai -> true // already here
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