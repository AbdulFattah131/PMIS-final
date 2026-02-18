package com.example.pmis_android_studio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.pmis_android_studio.data.models.TaskModel
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import kotlinx.coroutines.launch

class AddTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val titleField = findViewById<EditText>(R.id.etTaskTitle)
        val descField = findViewById<EditText>(R.id.etTaskDesc)
        val saveBtn = findViewById<Button>(R.id.btnSaveTask)

        val db = DatabaseProvider.getDatabase(this)

        saveBtn.setOnClickListener {
            val title = titleField.text.toString().trim()
            val desc = descField.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Enter a task title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val task = TaskModel(title = title)
                    db.taskDao().insert(task)
                    setResult(RESULT_OK)
                    Toast.makeText(this@AddTaskActivity, "Task saved!", Toast.LENGTH_SHORT).show()
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@AddTaskActivity, "Failed to save task", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }
}