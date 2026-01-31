package com.example.pmis_android_studio.ui.components.dialogs


import android.app.AlertDialog
import android.content.Context


fun showConfirmationDialog(context: Context, title: String, message: String, onConfirm: () -> Unit) {
    AlertDialog.Builder(context)
        .setTitle(title)
        .setMessage(message)
        .setPositiveButton("Yes") { _, _ -> onConfirm() }
        .setNegativeButton("No", null)
        .show()
}