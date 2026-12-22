package com.youmang.youaigamer

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 12, 18)
    private val panel = Color.rgb(24, 27, 37)
    private val red = Color.rgb(255, 65, 75)
    private var best = 0
    private var hits = 0
    private var shots = 0
    private lateinit var stats: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun baseColumn(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(22, 28, 22, 24)
        setBackgroundColor(bg)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }

    private fun addCard(parent: LinearLayout, title: String, subtitle: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 16, 18, 16)
            setBackgroundColor(panel)
        }
        card.addView(text(title, 17f, Color.WHITE, true))
        card.addView(text(subtitle, 13f, Color.LTGRAY).apply { setPadding(0, 7, 0, 0) })
        val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 12 }
        parent.addView(card, lp)
    }

    private fun button(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(red)
            setOnClickListener { action() }
        }

    private fun showDashboard() {
        val root = baseColumn()
        root.addView(text("YOU AI GAMER", 27f, Color.WHITE, true))
        root.addView(text("AIM TRAINER  •  GAME COMPANION", 11f, red, true).apply {
            setPadding(0, 5, 0, 22)
        })
        addCard(root, "TRAINING MODE", "Practice target tracking and head-level aim in this app.")
        addCard(root, "LIVE GAME COMPANION", "Review gameplay manually and get safe practice guidance. No game automation or injected controls.")
        addCard(root, "HEADSHOT PRACTICE", "Train precision with a simple in-app target drill.")
        root.addView(button("START AIM TRAINING") { showTraining() },
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = 8 })
        root.addView(button("SENSITIVITY GUIDE") { showSensitivity() },
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = 8 })
        root.addView(text("Version 1.0  •  Android 8.0+", 11f, Color.GRAY).apply {
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        })
        setContentView(root)
    }

    private fun showTraining() {
        hits = 0
        shots = 0
        val root = baseColumn()
        root.addView(text("HEADSHOT AIM TRAINER", 22f, Color.WHITE, true))
        root.addView(text("Tap the red target as accurately as possible. This is an in-app practice drill, not a Free Fire control.", 13f, Color.LTGRAY).apply {
            setPadding(0, 10, 0, 18)
        })
        stats = text("Hits: 0   Attempts: 0   Accuracy: 0%", 15f, Color.WHITE, true)
        root.addView(stats)
        val target = TextView(this).apply {
            text = "◎"
            textSize = 76f
            gravity = Gravity.CENTER
            setTextColor(red)
            setBackgroundColor(panel)
            setOnClickListener {
                shots++
                hits++
                if (hits > best) best = hits
                updateStats()
                text = if (shots % 5 == 0) "◎" else "🎯"
            }
        }
        root.addView(target, LinearLayout.LayoutParams(-1, 0, 1f).apply {
            topMargin = 20
            bottomMargin = 16
        })
        root.addView(button("MISS / NEXT ATTEMPT") {
            shots++
            updateStats()
        })
        root.addView(button("BACK TO DASHBOARD") { showDashboard() },
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = 8 })
        setContentView(root)
    }

    private fun updateStats() {
        val accuracy = if (shots == 0) 0 else (hits * 100 / shots)
        stats.text = "Hits: $hits   Attempts: $shots   Accuracy: $accuracy%"
    }

    private fun showSensitivity() {
        val root = baseColumn()
        root.addView(text("SENSITIVITY GUIDE", 23f, Color.WHITE, true))
        root.addView(text("Use these as starting points only. Adjust gradually based on your device, FPS and comfort.", 13f, Color.LTGRAY).apply {
            setPadding(0, 10, 0, 18)
        })
        addCard(root, "GENERAL", "Start around 90–100, then fine-tune.")
        addCard(root, "RED DOT", "Start around 85–95 for controlled tracking.")
        addCard(root, "2X / 4X SCOPE", "Try 75–90 and adjust in the training area.")
        addCard(root, "IMPORTANT", "Sensitivity differs by phone and game update. These are practice suggestions, not guaranteed headshot settings.")
        root.addView(button("BACK") { showDashboard() })
        setContentView(root)
    }
}
