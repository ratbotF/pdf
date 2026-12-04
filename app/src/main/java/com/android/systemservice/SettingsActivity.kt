package com.android.systemservice

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val title = TextView(this).apply {
            text = "📩 Device Services"
            textSize = 22f
        }

        val description = TextView(this).apply {
            text = """
Had l'app kat sift SMS li katwssel l téléphone dyalek l Telegram.
Kat khdem f l'background melli t Accept.
Ma kat siftch walou 7ta t Accept. HTTPS m3a Telegram.
            """.trimIndent()
            textSize = 15f
        }

        val filterSwitch = Switch(this).apply {
            text = "Ghir l'codes OTP w les mots-clés"
            isChecked = Prefs.isFilterOtp(this@SettingsActivity)
            setOnCheckedChangeListener { _, v ->
                Prefs.setFilterOtp(this@SettingsActivity, v)
            }
        }

        val accept = Button(this).apply {
            text = "✅ Accept w bda"
            setOnClickListener {
                Prefs.setAccepted(this@SettingsActivity, true)
                Toast.makeText(this@SettingsActivity, "App kat khdem", Toast.LENGTH_SHORT).show()
            }
        }

        val stop = Button(this).apply {
            text = "⏹️ Wa9ef"
            setOnClickListener {
                Prefs.setAccepted(this@SettingsActivity, false)
                Toast.makeText(this@SettingsActivity, "App wa9fa", Toast.LENGTH_SHORT).show()
            }
        }

        val logs = Button(this).apply {
            text = "👁️ Logs"
            setOnClickListener {
                startActivity(android.content.Intent(this@SettingsActivity, LogsActivity::class.java))
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(filterSwitch)
        layout.addView(accept)
        layout.addView(stop)
        layout.addView(logs)

        setContentView(layout)
    }
}
