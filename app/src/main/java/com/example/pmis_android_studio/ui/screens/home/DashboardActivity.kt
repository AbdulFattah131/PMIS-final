package com.example.pmis_android_studio.ui.screens.home

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.pmis_android_studio.AddTaskActivity
import com.example.pmis_android_studio.LogExpenseActivity
import com.example.pmis_android_studio.LogWellnessActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import android.widget.Toast
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnAddTask: MaterialButton
    private lateinit var btnLogExpense: MaterialButton
    private lateinit var btnLogWellness: MaterialButton

    private lateinit var childLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // ---------- Toolbar setup ----------
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens

        // Initialize quick action buttons
        btnAddTask = findViewById(R.id.btnAddTask)
        btnLogExpense = findViewById(R.id.btnLogExpense)
        btnLogWellness = findViewById(R.id.btnLogWellness)

        // register launcher to receive result OK from child activities
        childLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                // child activity saved something; notify user and refresh if needed
                Toast.makeText(this, "Saved successfully", Toast.LENGTH_SHORT).show()
                // TODO: call any dashboard refresh logic here (e.g., reload stats)
            }
        }

        // ---------- Bottom Navigation ----------
        setupBottomNavigation()

        // ---------- Quick Action Buttons ----------
        setupQuickActions()
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_dashboard

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> true
                R.id.nav_finance -> {
                    openActivity(FinanceActivity::class.java)
                    true
                }
                R.id.nav_tasks -> {
                    openActivity(TasksActivity::class.java)
                    true
                }
                R.id.nav_wellness -> {
                    openActivity(WellnessActivity::class.java)
                    true
                }
                R.id.nav_ai -> {
                    openActivity(AIAssistantActivity::class.java)
                    true
                }
                else -> false
            }
        }
    }

    private fun setupQuickActions() {
        btnAddTask.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            childLauncher.launch(intent)
        }

        btnLogExpense.setOnClickListener {
            val intent = Intent(this, LogExpenseActivity::class.java)
            childLauncher.launch(intent)
        }

        btnLogWellness.setOnClickListener {
            val intent = Intent(this, LogWellnessActivity::class.java)
            childLauncher.launch(intent)
        }
    }

    // ---------- Toolbar Menu ----------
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

    // Helper function to start activity without creating multiple instances
    private fun openActivity(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        intent.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
    }
}
