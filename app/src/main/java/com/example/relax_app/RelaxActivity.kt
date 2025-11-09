package com.example.relax_app // ต้องเปลี่ยน com.example.yourappname เป็นชื่อแพ็คเกจของคุณ

import android.os.Bundle
import android.os.CountDownTimer
import android.text.InputType // (เพิ่ม) Import สำหรับกำหนดประเภทคีย์บอร์ด
import android.widget.Button
import android.widget.EditText // (เพิ่ม) Import สำหรับช่องพิมพ์
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog // (เพิ่ม) Import สำหรับ Dialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class RelaxActivity : AppCompatActivity() {

    // ประกาศตัวแปรสำหรับ Views
    private lateinit var tvTimer: TextView
    private lateinit var btnMinus: ImageButton
    private lateinit var btnPlus: ImageButton
    private lateinit var btnStart: Button
    private lateinit var ivBack: ImageView
    private lateinit var seekVolume: SeekBar
    private lateinit var seekFrequency: SeekBar

    private var currentMinutes: Long = 30 // ค่าเวลาเริ่มต้น
    // --- ตัวแปรสำหรับ Countdown Timer ---
    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false
    private var timeLeftInMillis: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relax) // เชื่อมต่อกับไฟล์ layout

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
                currentMinutes -= 5
                if(currentMinutes < 1) currentMinutes = 1 // กันไม่ให้ต่ำกว่า 1
                updateTimerText()
                updateTimerText()
            }
        }

        btnPlus.setOnClickListener {
            // เมื่อกดปุ่มเพิ่ม
            if (currentMinutes < 180) { // ตั้งค่าสูงสุด (เช่น 180 นาที)
                currentMinutes += 5
                updateTimerText()
            }
        }

        btnStart.setOnClickListener {
            // เมื่อกดปุ่ม Start
            if (isTimerRunning) {
                // ถ้ากำลังทำงาน: ให้หยุด (Pause)
                pauseTimer()
            } else {
                // ถ้าหยุดอยู่: ให้เริ่ม (Start)
                startTimer()
            }
            Toast.makeText(this, "Starting timer for $currentMinutes minutes!", Toast.LENGTH_SHORT).show()
        }
        // --- (เพิ่ม) Listener สำหรับ tvTimer ---
        // เมื่อกดที่ตัวเลขเวลา
        tvTimer.setOnClickListener {
            // อนุญาตให้แก้ไขได้ต่อเมื่อตัวจับเวลาไม่ได้ทำงานอยู่
            if (!isTimerRunning) {
                showSetTimeDialog()
            }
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
    /**
     * (เพิ่ม) ฟังก์ชันสำหรับแสดง Dialog ให้ผู้ใช้ป้อนเวลา
     */
    private fun showSetTimeDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Set Time (in minutes)")

        // สร้าง EditText (ช่องพิมพ์)
        val input = EditText(this)
        input.inputType = InputType.TYPE_CLASS_NUMBER // กำหนดให้คีย์บอร์ดเป็นตัวเลข
        input.setText(currentMinutes.toString()) // ใส่ค่าปัจจุบันเป็นค่าเริ่มต้น
        input.setSelection(input.text.length) // ให้เคอร์เซอร์อยู่ที่ท้ายข้อความ
        builder.setView(input)

        // ตั้งค่าปุ่ม "OK"
        builder.setPositiveButton("OK") { dialog, _ ->
            val inputText = input.text.toString()
            if (inputText.isNotEmpty()) {
                try {
                    val newMinutes = inputText.toLong()
                    // ตรวจสอบว่าค่าอยู่ใรช่วงที่เหมาะสม (เช่น 1 - 180 นาที)
                    if (newMinutes > 0 && newMinutes <= 180) {
                        currentMinutes = newMinutes
                        updateTimerText() // อัปเดตหน้าจอ
                    } else {
                        Toast.makeText(this, "Please enter a value between 1 and 180", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show()
                }
            }
            dialog.dismiss()
        }

        // ตั้งค่าปุ่ม "Cancel"
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        // สร้างและแสดง Dialog
        builder.create().show()
    }
    /**
     * ฟังก์ชันสำหรับเริ่มการนับถอยหลัง
     */
    private fun startTimer() {
        // สร้าง CountDownTimer โดยใช้เวลาจาก timeLeftInMillis
        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {

            // onTick จะถูกเรียกทุก 1 วินาที
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished // อัปเดตเวลาที่เหลือ
                updateCountdownText() // อัปเดตหน้าจอเป็น MM:SS
            }

            // onFinish จะถูกเรียกเมื่อนับถอยหลังเสร็จ
            override fun onFinish() {
                isTimerRunning = false
                btnStart.text = "Start" // เปลี่ยนปุ่มกลับเป็น "Start"
                toggleSettingButtons(true) // เปิดปุ่ม +/-
                Toast.makeText(this@RelaxActivity, "Time's up!", Toast.LENGTH_SHORT).show()

                // กลับไปแสดงเวลาที่ตั้งค่าไว้ (เช่น "30 Min")
                updateTimerText()
            }
        }.start() // เริ่มนับถอยหลัง

        isTimerRunning = true
        btnStart.text = "Stop" // เปลี่ยนข้อความบนปุ่มเป็น "Stop"
        toggleSettingButtons(false) // ปิดปุ่ม +/- ขณะจับเวลา
    }
    /**
     * ฟังก์ชันสำหรับหยุด (Pause) การนับถอยหลัง
     */
    private fun pauseTimer() {
        countDownTimer?.cancel() // สั่งหยุดตัวนับเวลา
        isTimerRunning = false
        btnStart.text = "Start" // เปลี่ยนปุ่มกลับเป็น "Start"
        toggleSettingButtons(true) // เปิดปุ่ม +/- ให้ตั้งค่าใหม่ได้
    }
    /**
     * อัปเดต TextView (tvTimer) ให้แสดงค่าเวลาเริ่มต้น (เช่น "30 Min")
     * และตั้งค่า timeLeftInMillis
     */
    private fun updateTimerText() {
        // แปลง currentMinutes เป็น milliseconds เพื่อเตรียมพร้อมสำหรับตัวนับ
        timeLeftInMillis = currentMinutes * 60 * 1000
        tvTimer.text = "$currentMinutes Min"
    }
    /**
     * อัปเดต TextView (tvTimer) ให้แสดงผลเป็นนาที:วินาที (MM:SS)
     */
    private fun updateCountdownText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60

        // จัด Format ให้เป็น "00:00"
        val timeLeftFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
        tvTimer.text = timeLeftFormatted
    }
    /**
     * เปิด/ปิด ปุ่ม +/-
     */
    private fun toggleSettingButtons(isEnabled: Boolean) {
        btnMinus.isEnabled = isEnabled
        btnPlus.isEnabled = isEnabled
    }

    /**
     * หยุดตัวนับเวลาเมื่อ Activity ถูกทำลาย (ป้องกัน Memory Leak)
     */
    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }

}
