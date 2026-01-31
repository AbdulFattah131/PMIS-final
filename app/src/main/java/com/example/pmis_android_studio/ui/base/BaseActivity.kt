package com.example.pmis_android_studio.ui.base

import android.content.Intent
import android.widget.ImageButton
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity

open class BaseActivity : AppCompatActivity() {

    protected fun setupTopMenu() {
        val btnMenu = findViewById<ImageButton>(R.id.btnMenu)

        btnMenu?.setOnClickListener {
            val popup = PopupMenu(this, btnMenu)
            popup.menuInflater.inflate(R.menu.menu_global, popup.menu)

            popup.setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.menu_profile -> {
                        startActivity(Intent(this, ProfileActivity::class.java))
                        true
                    }
                    R.id.menu_settings -> {
                        startActivity(Intent(this, SettingsActivity::class.java))
                        true
                    }
                    R.id.menu_details -> true
                    else -> false
                }
            }
            popup.show()
        }
    }
}