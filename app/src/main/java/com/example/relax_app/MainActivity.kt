package com.example.relax_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGoToFocus: Button = findViewById(R.id.btnGoToFocus)
        val btnGoToRelax: Button = findViewById(R.id.btnGoToRelax)

        btnGoToFocus.setOnClickListener {
            // สร้าง Intent เพื่อเปิด FocusActivity
            val intent = Intent(this, FocusActivity::class.java)
            startActivity(intent)
        }

        btnGoToRelax.setOnClickListener {
            // สร้าง Intent เพื่อเปิด RelaxActivity
            val intent = Intent(this, RelaxActivity::class.java)
            startActivity(intent)
        }
    }
}