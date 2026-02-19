package com.example.pmis_android_studio.ui.screens.health_insights

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity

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

        // Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens

        // RecyclerView
        rvAnalyticsCards = findViewById(R.id.rvAnalyticsCards)
        rvAnalyticsCards.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvAnalyticsCards.adapter = AnalyticsAdapter(analyticsItems)
    }

    // Toolbar menu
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
}
