package com.example.pr16_2_v4_khokhlov

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.edit
import android.content.SharedPreferences

class MainActivity : AppCompatActivity() {
    public val APP_PREFERENCES = "mysettings"
    public val APP_PREFERENCES_LAUNCH_COUNT = "launch_count"
    lateinit var settings: SharedPreferences
    private lateinit var rootLayout: ConstraintLayout
    private lateinit var resetButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        settings = getSharedPreferences(APP_PREFERENCES, MODE_PRIVATE)
        rootLayout = findViewById(R.id.rootLayout)
        resetButton = findViewById(R.id.resetButton)
        var launchCount = settings.getInt(APP_PREFERENCES_LAUNCH_COUNT, 0)
        launchCount++
        updateBackground(launchCount)
        var prefEditor = settings.edit()
        prefEditor.putInt(APP_PREFERENCES_LAUNCH_COUNT, launchCount)
        prefEditor.apply()
        resetButton.setOnClickListener {
            resetCounter()
        }
    }

    fun updateBackground(launchCount: Int) {
        val color = when {
            launchCount == 1 -> Color.RED
            launchCount % 2 == 0 -> Color.GREEN
            else -> Color.BLUE
        }
        rootLayout.setBackgroundColor(color)
    }

    fun resetCounter() {
        var prefEditor = settings.edit()
        prefEditor.putInt(APP_PREFERENCES_LAUNCH_COUNT, 0)
        prefEditor.apply()
        recreate()
    }
}