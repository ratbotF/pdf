package com.android.systemservice

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LogsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "📜 Logs"
            textSize = 20f
        }

        val scroll = ScrollView(this)
        val logsText = TextView(this).apply { textSize = 13f }
        scroll.addView(logsText)

        val refresh = Button(this).apply {
            text = "🔄 Rafraîchir"
            setOnClickListener { logsText.text = Logs.dump(this@LogsActivity) }
        }

        val clear = Button(this).apply {
            text = "🗑️ Ms7"
            setOnClickListener {
                Logs.clear(this@LogsActivity)
                logsText.text = "(khawi)"
            }
        }

        layout.addView(title)
        layout.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        layout.addView(refresh)
        layout.addView(clear)

        setContentView(layout)
        logsText.text = Logs.dump(this)
    }
}
