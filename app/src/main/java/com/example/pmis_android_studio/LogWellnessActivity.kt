package com.example.pmis_android_studio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.pmis_android_studio.data.models.WellnessEntryModel
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import kotlinx.coroutines.launch
import java.util.Calendar

class LogWellnessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_wellness)

        val etNote = findViewById<EditText>(R.id.etWellnessNote)
        val btnSave = findViewById<Button>(R.id.btnSaveWellness)

        val db = DatabaseProvider.getDatabase(this)

        btnSave.setOnClickListener {

            val note = etNote.text.toString().trim()

            if (note.isEmpty()) {
                Toast.makeText(this, "Enter wellness note", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // compute start of today millis to use as primary key
            val cal = Calendar.getInstance()
            cal.set(Calendar.HOUR_OF_DAY, 0)
            cal.set(Calendar.MINUTE, 0)
            cal.set(Calendar.SECOND, 0)
            cal.set(Calendar.MILLISECOND, 0)
            val todayStart = cal.timeInMillis

            lifecycleScope.launch {
                try {
                    val entry = WellnessEntryModel(
                        date = todayStart,
                        mood = 3, // default neutral
                        sleepHours = 7.0f, // default
                        note = note
                    )
                    db.wellnessDao().insertEntry(entry)
                    setResult(RESULT_OK)
                    Toast.makeText(this@LogWellnessActivity, "Wellness logged!", Toast.LENGTH_SHORT).show()
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@LogWellnessActivity, "Failed to log wellness", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
