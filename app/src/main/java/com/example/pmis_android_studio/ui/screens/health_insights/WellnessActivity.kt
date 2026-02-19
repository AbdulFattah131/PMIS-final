package com.example.pmis_android_studio.ui.screens.health_insights

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.LogWellnessActivity
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


class WellnessActivity : AppCompatActivity() {

    private lateinit var rvWellness: RecyclerView
    private lateinit var adapter: WellnessEntryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wellness)

        // ---------- Toolbar setup ----------
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // RecyclerView setup
        rvWellness = findViewById(R.id.rvWellnessEntries)
        adapter = WellnessEntryAdapter(emptyList())
        rvWellness.layoutManager = LinearLayoutManager(this)
        rvWellness.adapter = adapter

        val db = DatabaseProvider.getDatabase(this)

        // collect wellness entries flow
        lifecycleScope.launch {
            db.wellnessDao().getAllEntries().collectLatest { list ->
                adapter.update(list)
            }
        }

        // ---------- Quick Action Buttons ----------
        findViewById<MaterialButton>(R.id.btnLogWellness).setOnClickListener {
            // open the LogWellnessActivity to record a wellness entry
            startActivity(Intent(this, LogWellnessActivity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnAddTask).setOnClickListener {
            startActivity(Intent(this, TasksActivity::class.java)) // example action
        }
        findViewById<MaterialButton>(R.id.btnLogExpense).setOnClickListener {
            startActivity(Intent(this, FinanceActivity::class.java)) // example action
        }

        // ---------- Bottom Navigation ----------
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_wellness

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    true
                }
                R.id.nav_finance -> {
                    startActivity(Intent(this, FinanceActivity::class.java))
                    true
                }
                R.id.nav_wellness -> true // already here
                R.id.nav_tasks -> {
                    startActivity(Intent(this, TasksActivity::class.java))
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

    // ---------- Inflate Toolbar menu ----------
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_global, menu) // use your menu_global.xml
        return true
    }

    // ---------- Handle Toolbar menu clicks ----------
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
