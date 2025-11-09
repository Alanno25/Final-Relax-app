package com.example.relax_app // ต้องเปลี่ยน com.example.yourappname เป็นชื่อแพ็คเกจของคุณ

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FocusActivity : AppCompatActivity() {

    // ประกาศตัวแปรสำหรับ Views
    private lateinit var tvTimer: TextView
    private lateinit var btnMinus: ImageButton
    private lateinit var btnPlus: ImageButton
    private lateinit var btnStart: Button
    private lateinit var ivBack: ImageView
    private lateinit var seekVolume: SeekBar
    private lateinit var seekFrequency: SeekBar

    private var currentMinutes = 50 // ค่าเวลาเริ่มต้น

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_focus) // เชื่อมต่อกับไฟล์ layout

        // เชื่อมตัวแปรกับ View ID
        tvTimer = findViewById(R.id.tvTimer)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlus = findViewById(R.id.btnPlus)
        btnStart = findViewById(R.id.btnStart)
        ivBack = findViewById(R.id.ivBack)
        seekVolume = findViewById(R.id.seekVolume)
        seekFrequency = findViewById(R.id.seekFrequency)

        // ตั้งค่าเริ่มต้น
        updateTimerText()

        // ตั้งค่า Click Listeners สำหรับปุ่มต่างๆ
        ivBack.setOnClickListener {
            // เมื่อกดปุ่มย้อนกลับ
            finish() // ปิด Activity นี้และกลับไปหน้าก่อนหน้า
        }

        btnMinus.setOnClickListener {
            // เมื่อกดปุ่มลบ
            if (currentMinutes > 1) { // ตั้งค่าขั้นต่ำ (เช่น 1 นาที)
                currentMinutes -= 1
                updateTimerText()
            }
        }

        btnPlus.setOnClickListener {
            // เมื่อกดปุ่มเพิ่ม
            if (currentMinutes < 180) { // ตั้งค่าสูงสุด (เช่น 180 นาที)
                currentMinutes += 1
                updateTimerText()
            }
        }

        btnStart.setOnClickListener {
            // เมื่อกดปุ่ม Start
            // TODO: ใส่ Logic การเริ่มจับเวลา (CountdownTimer) ที่นี่
            Toast.makeText(this, "Starting timer for $currentMinutes minutes!", Toast.LENGTH_SHORT).show()
        }

        // ตั้งค่า Listener สำหรับ SeekBars (ตัวอย่าง)
        seekVolume.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // TODO: ใส่ Logic ปรับระดับเสียง
                // progress คือค่า 0-100
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        seekFrequency.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // TODO: ใส่ Logic ปรับความถี่
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    // ฟังก์ชันสำหรับอัปเดตข้อความบน TextView
    private fun updateTimerText() {
        tvTimer.text = "$currentMinutes Min"
    }
}
