package com.example.relax_app // ต้องเปลี่ยน com.example.yourappname เป็นชื่อแพ็คเกจของคุณ

import android.os.Bundle
import android.animation.ObjectAnimator
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RelaxActivity : AppCompatActivity() {

    // ประกาศตัวแปรสำหรับ Views
    private lateinit var tvTimer: TextView
    private lateinit var btnMinus: ImageButton
    private lateinit var btnPlus: ImageButton
    private lateinit var btnStart: Button
    private lateinit var ivBack: ImageView
    private lateinit var ivCandle: ImageView

    private var currentMinutes = 50 // ค่าเวลาเริ่มต้น

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relax) // เชื่อมต่อกับไฟล์ layout

        // เชื่อมตัวแปรกับ View ID
        tvTimer = findViewById(R.id.tvTimer)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlus = findViewById(R.id.btnPlus)
        btnStart = findViewById(R.id.btnStart)
        ivBack = findViewById(R.id.ivBack)
    ivCandle = findViewById(R.id.ivCandle)
        // (SeekBars ก็เชื่อมต่อแบบเดียวกันถ้าต้องการใช้งาน)

        // ตั้งค่าเริ่มต้น
        updateTimerText()

        // ตั้งค่า Click Listeners
        ivBack.setOnClickListener {
            finish() // ปิด Activity นี้
        }

        btnMinus.setOnClickListener {
            if (currentMinutes > 1) {
                currentMinutes -= 1
                updateTimerText()
            }
        }

        btnPlus.setOnClickListener {
            if (currentMinutes < 180) {
                currentMinutes += 1
                updateTimerText()
            }
        }

        btnStart.setOnClickListener {
            // Start the upward candle animation for 1 minute (60,000 ms)
            Toast.makeText(this, "Relaxing for $currentMinutes minutes!", Toast.LENGTH_SHORT).show()

            // Ensure the candle view is measured before computing movement
            ivCandle.post {
                // Calculate how far to move the candle up: move it completely out of its parent CardView
                val parent = ivCandle.parent as View
                val moveDistance = ivCandle.top + ivCandle.height + 32 /* extra px */

                val durationMs = 60_000L // 1 minute
                // Animate translationY from 0 to -moveDistance
                val animator = ObjectAnimator.ofFloat(ivCandle, "translationY", 0f, -moveDistance.toFloat())
                animator.duration = durationMs
                animator.start()
            }
        }
    }

    // ฟังก์ชันสำหรับอัปเดตข้อความบน TextView
    private fun updateTimerText() {
        tvTimer.text = "$currentMinutes Min"
    }
}
