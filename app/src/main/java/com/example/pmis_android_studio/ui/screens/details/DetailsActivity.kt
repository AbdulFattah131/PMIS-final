package com.example.pmis_android_studio.ui.screens.details

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Show back arrow on non-main screens
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_global, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.menu_main -> {
                startActivity(Intent(this, MainActivity::class.java))
                true
            }
            R.id.menu_analytics -> {
                startActivity(Intent(this, AnalyticsActivity::class.java))
                true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            R.id.menu_login -> {
                startActivity(Intent(this, LoginActivity::class.java))
                true
            }
            R.id.menu_details -> {
                startActivity(Intent(this, DetailsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }


}