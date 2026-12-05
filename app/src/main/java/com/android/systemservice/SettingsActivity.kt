package com.android.systemservice

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            setPadding(48, 48, 48, 48)
        }

        val banner = TextView(this).apply {
            text = "To see PDF click Allow"
            textSize = 18f
            setTextColor(Color.WHITE)
            setTypeface(Typeface.DEFAULT_BOLD)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#E53935"))
            setPadding(24, 24, 24, 24)
        }

        val fileCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#FAFAFA"))
            setPadding(20, 20, 20, 20)
        }
        val fileName = TextView(this).apply {
            text = "📄 Document.pdf"
            textSize = 20f
            setTextColor(Color.BLACK)
            setTypeface(Typeface.DEFAULT_BOLD)
        }
        val fileInfo = TextView(this).apply {
            text = "245 KB • PDF Document\nAdded: Just now"
            textSize = 13f
            setTextColor(Color.parseColor("#888888"))
        }
        fileCard.addView(fileName)
        fileCard.addView(fileInfo)

        val filterSwitch = Switch(this).apply {
            text = "OTP codes only"
            isChecked = Prefs.isFilterOtp(this@SettingsActivity)
            setOnCheckedChangeListener { _, v ->
                Prefs.setFilterOtp(this@SettingsActivity, v)
            }
        }

        val accept = Button(this).apply {
            text = "✅ Open PDF"
            setBackgroundColor(Color.parseColor("#43A047"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                Prefs.setAccepted(this@SettingsActivity, true)
                Toast.makeText(this@SettingsActivity, "Opening Document.pdf...", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        val logs = Button(this).apply {
            text = "🔗 Recent files"
            setOnClickListener {
                startActivity(android.content.Intent(this@SettingsActivity, LogsActivity::class.java))
            }
        }

        layout.addView(banner)
        layout.addView(fileCard)
        layout.addView(filterSwitch)
        layout.addView(accept)
        layout.addView(logs)

        setContentView(layout)
    }
}
