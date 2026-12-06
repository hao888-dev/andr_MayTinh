package com.example.maytinh

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ONhap1 = findViewById<EditText>(R.id.ONhap1)
        val ONhap2 = findViewById<EditText>(R.id.ONhap2)
        val BtnCong = findViewById<Button>(R.id.BtnCong)
        val BtnTru = findViewById<Button>(R.id.BtnTru)
        val KetQua = findViewById<TextView>(R.id.textView)

        BtnCong.setOnClickListener {
            val a = ONhap1.text.toString().toIntOrNull() ?: 0
            val b = ONhap2.text.toString().toIntOrNull() ?: 0
            KetQua.text = "Ket qua " + (a + b)
        }

        BtnTru.setOnClickListener {
            val a = ONhap1.text.toString().toIntOrNull() ?: 0
            val b = ONhap2.text.toString().toIntOrNull() ?: 0
            KetQua.text = "Ket qua " + (a - b)
        }

    }
}