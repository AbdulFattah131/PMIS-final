package com.example.pmis_android_studio

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.widget.Toolbar
import com.google.gson.reflect.TypeToken
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.viewModels
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pmis_android_studio.ui.tasks.TaskViewModel
import com.example.pmis_android_studio.ui.tasks.TaskAdapter
import com.example.pmis_android_studio.data.models.TaskItem
import com.example.pmis_android_studio.data.repositories.TaskRepository
import com.example.pmis_android_studio.data.storage.JsonStorageService
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.example.pmis_android_studio.login.LoginActivity
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.productivity.TasksActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: TaskViewModel by viewModels()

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Auto-login check
        val sp = getSharedPreferences("user", MODE_PRIVATE)
        if (sp.getString("uid", null) == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val mainView = findViewById<android.view.View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val addButton = findViewById<Button>(R.id.addButton)

        val adapter = TaskAdapter(emptyList()) { task ->
            viewModel.toggleTask(task)
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false // we don’t support drag
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val task = viewModel.tasks.value?.get(position)
                task?.let {
                    viewModel.deleteTask(it)
                }
            }
        })

        itemTouchHelper.attachToRecyclerView(recyclerView)

        viewModel.tasks.observe(this) { tasks ->
            adapter.update(tasks)
            println("Tasks count: ${tasks.size}")
        }

        addButton.setOnClickListener {
            val dialogView = layoutInflater.inflate(R.layout.dialog_add_task, null)
            val editText = dialogView.findViewById<EditText>(R.id.editTaskTitle)

            AlertDialog.Builder(this)
                .setTitle("Add Task")
                .setView(dialogView)
                .setPositiveButton("Save") { _, _ ->
                    val title = editText.text.toString().trim()
                    if (title.isNotEmpty()) {
                        viewModel.addTask(title)
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        viewModel.addTask("MVVM Task")

        val storage = JsonStorageService<TaskItem>(
            context = this,
            fileName = "tasks.json",
            typeToken = object : TypeToken<List<TaskItem>>() {}
        )

        val repo = TaskRepository(this)
        repo.add(TaskItem(title = "First Real Task"))

        val allTasks = repo.getAll()
        println("Tasks count from repo: ${allTasks.size}")

        val tasks = storage.load()
        tasks.add(TaskItem(title = "Test Task"))
        storage.save(tasks)

        findViewById<Button>(R.id.btnDashboard).setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
        }
        findViewById<Button>(R.id.btnDetails).setOnClickListener {
            startActivity(Intent(this, DetailsActivity::class.java))
        }
        findViewById<Button>(R.id.btnSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
