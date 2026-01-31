package com.example.pmis_android_studio.ui.screens

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R

class AIAssistantActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        val spChatMessages = findViewById<LinearLayout>(R.id.spChatMessages)
        val txtUserInput = findViewById<EditText>(R.id.txtUserInput)
        val btnSend = findViewById<Button>(R.id.btnSend)

        btnSend.setOnClickListener {
            val userText = txtUserInput.text.toString()
            if (userText.isNotBlank()) {
                // Add user's message
                addMessage(spChatMessages, "You: $userText", true)
                // Add AI response (minimal static response for now)
                addMessage(spChatMessages, "AI: Sorry, I can't do much yet!", false)
                txtUserInput.text.clear()
                // Scroll to bottom
                val scrollView = findViewById<ScrollView>(R.id.scrollChat)
                scrollView.post { scrollView.fullScroll(ScrollView.FOCUS_DOWN) }
            }
        }
    }

    private fun addMessage(container: LinearLayout, message: String, isUser: Boolean) {
        val textView = TextView(this)
        textView.text = message
        textView.setPadding(16, 16, 16, 16)
        textView.setTextColor(android.graphics.Color.WHITE)
        textView.setBackgroundColor(
            if (isUser) android.graphics.Color.parseColor("#007ACC")
            else android.graphics.Color.parseColor("#3E3E42")
        )
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 16)
        if (isUser) params.gravity = android.view.Gravity.END
        textView.layoutParams = params
        container.addView(textView)
    }
}