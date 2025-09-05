package com.example.lab_week_02_c

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_standard).setOnClickListener {
            startActivity(Intent(this, StandardActivity::class.java))
        }

        findViewById<Button>(R.id.btn_singleTop).setOnClickListener {
            startActivity(Intent(this, SingleTopActivity::class.java))
        }
    }
}