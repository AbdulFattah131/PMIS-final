package com.example.pmis_android_studio.ui.base

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity

open class BaseActivity : AppCompatActivity() {

    protected lateinit var toolbar: Toolbar

    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        setupToolbar()
    }

    /**
     * Initializes the toolbar if present in the layout
     */
    private fun setupToolbar() {
        val tb = findViewById<Toolbar>(R.id.toolbar)
        tb?.let {
            toolbar = it
            setSupportActionBar(toolbar)
            supportActionBar?.setDisplayHomeAsUpEnabled(true) // back button
            supportActionBar?.setDisplayShowTitleEnabled(true)
        }
    }

    /**
     * Inflate menu in toolbar
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_global, menu)
        return true
    }

    /**
     * Handle toolbar menu clicks
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> { // back button
                onBackPressed()
                true
            }
            R.id.menu_profile -> {
                startActivitySafe(ProfileActivity::class.java)
                true
            }
            R.id.menu_settings -> {
                startActivitySafe(SettingsActivity::class.java)
                true
            }
            R.id.menu_details -> {
                // Implement details screen if needed
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * Helper to safely start activities
     */
    private fun startActivitySafe(cls: Class<*>) {
        try {
            val intent = Intent(this, cls)
            intent.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
