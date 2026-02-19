package com.example.pmis_android_studio.ui.screens

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.MenuItem
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.AiRequestModel
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import com.example.pmis_android_studio.network.ApiClient
import com.example.pmis_android_studio.network.OpenAiApi
import com.example.pmis_android_studio.BuildConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

class AIAssistantActivity : AppCompatActivity() {

    private lateinit var rvHistory: RecyclerView
    private lateinit var aiAdapter: AIAssistantAdapter
    private val client = OkHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "AI Assistant"
        supportActionBar?.setDisplayHomeAsUpEnabled(false) // No back arrow on main screens

        val spChatMessages = findViewById<LinearLayout>(R.id.spChatMessages)
        val txtUserInput = findViewById<EditText>(R.id.txtUserInput)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val scrollView = findViewById<ScrollView>(R.id.scrollChat)
        val db = DatabaseProvider.getDatabase(this)

        // Setup RecyclerView for history
        rvHistory = findViewById(R.id.rvAiHistory)
        aiAdapter = AIAssistantAdapter(emptyList())
        rvHistory.layoutManager = LinearLayoutManager(this)
        rvHistory.adapter = aiAdapter

        lifecycleScope.launch {
            db.aiRequestDao().getAllRequests().collectLatest { list ->
                aiAdapter.update(list)
            }
        }

        btnSend.setOnClickListener {
            val userText = txtUserInput.text.toString().trim()
            if (userText.isNotBlank()) {
                txtUserInput.text.clear()
                addMessage(spChatMessages, "You: $userText", true)

                // Use a proper Coroutine for the network call
                askAI(userText, spChatMessages, scrollView)
            }
        }
    }

    private fun askAI(query: String, container: LinearLayout, scroll: ScrollView) {
        val url = "http://10.0.2.2:5000/chat" // Use backend proxy
        val json = org.json.JSONObject().apply { put("prompt", query) }
        val body = okhttp3.RequestBody.create("application/json".toMediaType(), json.toString())
        val request = okhttp3.Request.Builder()
            .url(url)
            .post(body)
            .build()
        client.newCall(request).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {
                runOnUiThread {
                    addMessage(container, "Error: Cannot connect to AI backend.", false)
                }
            }
            override fun onResponse(call: okhttp3.Call, response: okhttp3.Response) {
                response.use {
                    val responseData = it.body?.string() ?: ""
                    try {
                        val jsonObject = org.json.JSONObject(responseData)
                        val aiResponse = jsonObject.optString("reply", "No response field found")
                        runOnUiThread {
                            addMessage(container, aiResponse, false)
                            scroll.post { scroll.fullScroll(ScrollView.FOCUS_DOWN) }
                            saveToHistory(query, aiResponse)
                        }
                    } catch (e: Exception) {
                        runOnUiThread { addMessage(container, "JSON Parse Error", false) }
                    }
                }
            }
        })
    }

    private fun saveToHistory(prompt: String, response: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            val db = DatabaseProvider.getDatabase(this@AIAssistantActivity)
            db.aiRequestDao().insertRequest(AiRequestModel(
                prompt = prompt,
                response = response,
                date = System.currentTimeMillis()
            ))
        }
    }

    private fun addMessage(container: LinearLayout, message: String, isUser: Boolean) {
        val textView = TextView(this).apply {
            text = message
            setPadding(32, 24, 32, 24)
            setTextColor(Color.WHITE)
            background = if (isUser) getDrawable(R.drawable.bg_user_bubble) else getDrawable(R.drawable.bg_ai_bubble)
        }
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            gravity = if (isUser) Gravity.END else Gravity.START
            setMargins(0, 8, 0, 8)
        }
        textView.layoutParams = params
        container.addView(textView)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.menu_main -> {
                openMainScreen(com.example.pmis_android_studio.MainActivity::class.java)
                true
            }
            R.id.menu_analytics -> {
                openMainScreen(com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity::class.java)
                true
            }
            R.id.menu_profile -> {
                openNonMainScreen(com.example.pmis_android_studio.ui.screens.profile.ProfileActivity::class.java)
                true
            }
            R.id.menu_settings -> {
                openNonMainScreen(com.example.pmis_android_studio.ui.screens.settings.SettingsActivity::class.java)
                true
            }
            R.id.menu_login -> {
                openNonMainScreen(com.example.pmis_android_studio.login.LoginActivity::class.java)
                true
            }
            R.id.menu_details -> {
                openNonMainScreen(com.example.pmis_android_studio.ui.screens.details.DetailsActivity::class.java)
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