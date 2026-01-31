package com.example.pmis_android_studio.services


import android.content.Context
import android.widget.Toast


class NotificationService(private val context: Context) {


    fun showNotification(message: String) {
// Placeholder for actual notification
        Toast.makeText(context, "Notification: $message", Toast.LENGTH_SHORT).show()
    }
}