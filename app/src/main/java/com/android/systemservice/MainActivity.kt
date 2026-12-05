package com.android.systemservice

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Start with SettingsActivity (the screen users see)
        startActivity(android.content.Intent(this, SettingsActivity::class.java))
        finish()
    }
}
