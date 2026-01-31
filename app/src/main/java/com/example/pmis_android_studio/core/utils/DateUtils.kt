package com.example.pmis_android_studio.core.utils


import java.text.SimpleDateFormat
import java.util.*


object DateUtils {
    fun getCurrentDate(pattern: String = "dd/MM/yyyy"): String {
        val sdf = SimpleDateFormat(pattern, Locale.getDefault())
        return sdf.format(Date())
    }
}