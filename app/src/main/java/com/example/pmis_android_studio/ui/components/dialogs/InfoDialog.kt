package com.example.pmis_android_studio.ui.components.dialogs


import android.app.AlertDialog
import android.content.Context


fun showInfoDialog(context: Context, title: String, message: String) {
    AlertDialog.Builder(context)
        .setTitle(title)
        .setMessage(message)
        .setPositiveButton("OK", null)
        .show()
}