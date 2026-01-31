package com.example.pmis_android_studio.ui.components.loaders

import android.view.View

fun showLoading(view: View) {
    view.visibility = View.VISIBLE
}

fun hideLoading(view: View) {
    view.visibility = View.GONE
}