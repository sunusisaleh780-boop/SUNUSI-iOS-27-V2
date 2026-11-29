package com.sunusi.ios27

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private val dark = Color.rgb(9, 13, 27)
    private fun shape(color: Int, radius: Float) = GradientDrawable().apply {
        setColor(color); cornerRadius = radius
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = dark
        window.navigationBarColor = dark
        home()
    }
    private fun home() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 38, 22, 22)
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(dark, Color.rgb(28, 31, 59), dark))
        }
        root.addView(TextView(this).apply {
            text = "YOUR SPACE  •  SUNUSI"; textSize = 12f
            setTextColor(Color.LTGRAY); gravity = Gravity.CENTER
        }, LinearLayout.LayoutParams(-1, -2))
        root.addView(TextView(this).apply {
            text = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
            textSize = 58f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
            setPadding(0, 18, 0, 22)
        }, LinearLayout.LayoutParams(-1, -2))
        root.addView(TextView(this).apply {
            text = "⌕    Search apps"; textSize = 15f; setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL; setPadding(20, 0, 20, 0)
            background = shape(Color.argb(155, 75, 89, 125), 50f)
        }, LinearLayout.LayoutParams(-1, 54).apply { bottomMargin = 25 })
        root.addView(TextView(this).apply {
            text = "FAVORITES"; textSize = 11f; setTextColor(Color.LTGRAY)
            letterSpacing = .15f
        }, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 10 })
        val grid = GridLayout(this).apply { columnCount = 4 }
        val entries = listOf("☎" to "Phone", "✉" to "Email", "◎" to "Camera", "⚙" to "Settings",
            "🌐" to "Browser", "♫" to "Music", "▦" to "Gallery", "＋" to "All apps")
        entries.forEach { (symbol, label) ->
            val item = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(3, 12, 3, 12) }
            item.addView(TextView(this).apply {
                text = symbol; textSize = 26f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
                background = shape(Color.argb(190, 65, 81, 119), 22f)
            }, LinearLayout.LayoutParams(58, 58))
            item.addView(TextView(this).apply {
                text = label; textSize = 11f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
                setPadding(0, 7, 0, 0)
            })
            item.setOnClickListener { open(label) }
            grid.addView(item, GridLayout.LayoutParams().apply {
                width = 0; height = ViewGroup.LayoutParams.WRAP_CONTENT
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            })
        }
        root.addView(grid, LinearLayout.LayoutParams(-1, -2))
        root.addView(Space(this), LinearLayout.LayoutParams(1, 0, 1f))
        root.addView(TextView(this).apply {
            text = "☎          🌐          ◎          ⚙"; textSize = 24f
            setTextColor(Color.WHITE); gravity = Gravity.CENTER
            background = shape(Color.argb(170, 73, 84, 119), 34f)
        }, LinearLayout.LayoutParams(-1, 68))
        setContentView(root)
    }
    private fun open(label: String) {
        try {
            val intent = when (label) {
                "Phone" -> Intent(Intent.ACTION_DIAL)
                "Email" -> Intent(Intent.ACTION_SENDTO).apply { data = android.net.Uri.parse("mailto:") }
                "Camera" -> Intent("android.media.action.IMAGE_CAPTURE")
                "Settings" -> Intent(android.provider.Settings.ACTION_SETTINGS)
                "Browser" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://www.google.com"))
                else -> Intent(android.provider.Settings.ACTION_SETTINGS)
            }
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(this, "App not available", Toast.LENGTH_SHORT).show()
        }
    }
}
