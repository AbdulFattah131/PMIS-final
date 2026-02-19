package com.example.pmis_android_studio.ui.screens.health_insights

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.res.ResourcesCompat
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
        supportActionBar?.title = "Wellness"
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens
        // Set Montserrat font for toolbar title
        val toolbarTitle = toolbar.getChildAt(0)
        if (toolbarTitle is TextView) {
            val montserrat = ResourcesCompat.getFont(this, R.font.montserrat_bold)
            toolbarTitle.typeface = montserrat
        }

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
        val montserrat = ResourcesCompat.getFont(this, R.font.montserrat_bold)
        val btnLogWellness = findViewById<MaterialButton>(R.id.btnLogWellness)
        val btnAddTask = findViewById<MaterialButton>(R.id.btnAddTask)
        val btnLogExpense = findViewById<MaterialButton>(R.id.btnLogExpense)
        btnLogWellness.typeface = montserrat
        btnAddTask.typeface = montserrat
        btnLogExpense.typeface = montserrat
        btnLogWellness.setOnClickListener {
            startActivity(Intent(this, LogWellnessActivity::class.java))
        }
        btnAddTask.setOnClickListener {
            startActivity(Intent(this, TasksActivity::class.java))
        }
        btnLogExpense.setOnClickListener {
            startActivity(Intent(this, FinanceActivity::class.java))
        }

        // ---------- Bottom Navigation ----------
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_wellness
        // Set Montserrat font for bottom nav items
        for (i in 0 until bottomNav.menu.size()) {
            val menuItem = bottomNav.menu.getItem(i)
            val spanString = android.text.SpannableString(menuItem.title)
            spanString.setSpan(android.text.style.TypefaceSpan("sans-serif-medium"), 0, spanString.length, 0)
            menuItem.title = spanString
        }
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
        menuInflater.inflate(R.menu.menu_global, menu)
        return true
    }

    // ---------- Handle Toolbar menu clicks ----------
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
