package com.example.pmis_android_studio.ui.screens.productivity

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.AddTaskActivity
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.data.models.TaskModel
import com.example.pmis_android_studio.data.storage.AppDatabase
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import com.example.pmis_android_studio.login.LoginActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.ui.screens.health_insights.WellnessActivity
import com.example.pmis_android_studio.ui.screens.AIAssistantActivity
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class TasksActivity : AppCompatActivity() {

    private lateinit var database: AppDatabase
    private lateinit var rvTasks: RecyclerView
    private lateinit var adapter: TaskAdapter

    private lateinit var addTaskLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tasks)

        // Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens

        database = DatabaseProvider.getDatabase(this)

        // register launcher to get result from AddTaskActivity
        addTaskLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                // reload tasks when a new task was added
                loadTasks()
                Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show()
            }
        }

        // RecyclerView
        rvTasks = findViewById(R.id.rvTasks)
        adapter = TaskAdapter { task ->
            toggleTaskDone(task)
        }
        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        // initial load
        loadTasks()

        // Add Task Button -> open AddTaskActivity form
        findViewById<MaterialButton>(R.id.btnAddTask)?.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            addTaskLauncher.launch(intent)
        }

        // Delete All Button
        findViewById<MaterialButton>(R.id.btnDeleteTask)?.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val tasks = database.taskDao().getAllTasks()
                    tasks.forEach { database.taskDao().delete(it) }
                    loadTasks()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@TasksActivity, "Failed to delete tasks", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> startActivitySafe(DashboardActivity::class.java)
                R.id.nav_finance -> startActivitySafe(com.example.pmis_android_studio.ui.screens.productivity.FinanceActivity::class.java)
                R.id.nav_wellness -> startActivitySafe(WellnessActivity::class.java)
                R.id.nav_ai -> startActivitySafe(AIAssistantActivity::class.java)
                R.id.nav_tasks -> true
                else -> false
            }
        }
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
    override fun onResume() {
        super.onResume()
        loadTasks()
    }

    private fun loadTasks() {
        lifecycleScope.launch {
            try {
                val tasks = database.taskDao().getAllTasks()
                adapter.submitList(tasks)
                findViewById<View>(R.id.tvTasksEmpty).visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@TasksActivity, "Failed to load tasks", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun toggleTaskDone(task: TaskModel) {
        lifecycleScope.launch {
            try {
                task.isDone = !task.isDone
                database.taskDao().update(task)
                loadTasks()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@TasksActivity, "Failed to update task", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun startActivitySafe(cls: Class<*>): Boolean {
        return try {
            val intent = Intent(this, cls)
            startActivity(intent)
            true
        } catch (e: Exception) {
            Toast.makeText(this, "Failed to open ${cls.simpleName}", Toast.LENGTH_SHORT).show()
            false
        }
    }
}
