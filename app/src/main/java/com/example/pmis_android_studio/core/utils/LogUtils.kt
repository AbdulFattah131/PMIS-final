package com.example.pmis_android_studio.core.utils


import android.util.Log


object LogUtils {
    fun d(tag: String, message: String) {
        Log.d(tag, message)
    }


    fun e(tag: String, message: String) {
        Log.e(tag, message)
    }
}