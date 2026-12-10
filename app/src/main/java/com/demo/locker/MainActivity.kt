package com.demo.locker

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(60, 60, 60, 60)
            setBackgroundColor(Color.WHITE)
        }

        status = TextView(this).apply {
            text = "Добро пожаловать.\n\nНажми «Продолжить», чтобы выдать разрешение и включить защиту."
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(Color.BLACK)
        }

        val btn = Button(this).apply {
            text = "Продолжить"
            setOnClickListener { proceed() }
        }

        layout.addView(status)
        layout.addView(btn)
        setContentView(layout)

        if (Settings.canDrawOverlays(this)) {
            startLocker()
        }
    }

    private fun proceed() {
        if (!Settings.canDrawOverlays(this)) {
            startActivity(Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            ))
        } else {
            startLocker()
        }
    }

    override fun onResume() {
        super.onResume()
        if (Settings.canDrawOverlays(this)) {
            startLocker()
        }
    }

    private fun startLocker() {
        if (!Settings.canDrawOverlays(this)) return
        startForegroundService(Intent(this, LockerService::class.java))
    }
}
