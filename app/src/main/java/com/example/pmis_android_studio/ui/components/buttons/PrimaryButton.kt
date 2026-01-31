package com.example.pmis_android_studio.ui.components.buttons


import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton


class PrimaryButton(context: Context, attrs: AttributeSet) : AppCompatButton(context, attrs) {
    init {
// You can add common logic here
        isAllCaps = false
    }
}