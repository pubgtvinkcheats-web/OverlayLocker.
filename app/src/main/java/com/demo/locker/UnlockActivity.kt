package com.demo.locker

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class UnlockActivity : Activity() {
    private val CORRECT = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(60, 60, 60, 60)
        }
        val label = TextView(this).apply {
            text = "Введите код"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.BLACK)
        }
        val input = EditText(this).apply {
            hint = "код"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                    android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD
        }
        val btn = Button(this).apply {
            text = "Разблокировать"
            setOnClickListener {
                if (input.text.toString() == CORRECT) {
                    stopService(Intent(this@UnlockActivity, LockerService::class.java))
                    finish()
                } else {
                    Toast.makeText(this@UnlockActivity, "Неверно", Toast.LENGTH_SHORT).show()
                }
            }
        }
        layout.addView(label)
        layout.addView(input)
        layout.addView(btn)
        setContentView(layout)
    }
}
