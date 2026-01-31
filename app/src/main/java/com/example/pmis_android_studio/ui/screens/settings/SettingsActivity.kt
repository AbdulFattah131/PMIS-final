package com.example.pmis_android_studio.ui.screens.settings

import android.content.Intent
import android.os.Bundle
import android.widget.Switch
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

class SettingsActivity : AppCompatActivity() {

    private lateinit var switchNotifications: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        switchNotifications = findViewById(R.id.switchNotifications)

        // Load saved preference
        switchNotifications.isChecked = PrefsHelper.getBoolean(this, "notifications_enabled")

        // Save preference on toggle
        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            PrefsHelper.saveBoolean(this, "notifications_enabled", isChecked)
        }

        // Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_ai // highlight AI Assistant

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