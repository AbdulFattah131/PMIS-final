package com.example.pmis_android_studio.ui.screens.profile

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.utils.PrefsHelper
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // --- Toolbar Setup ---
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            finish() // back to previous activity
        }

        // --- Views ---
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)

        // Fetch data from SharedPreferences
        tvName.text = PrefsHelper.getString(this, "user_name")
        tvEmail.text = PrefsHelper.getString(this, "user_email")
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
    // --- Helper Function ---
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
