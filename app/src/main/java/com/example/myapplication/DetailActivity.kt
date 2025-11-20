package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {

    private lateinit var btnS: Button
    private lateinit var btnM: Button
    private lateinit var btnL: Button
    private lateinit var btnBuy: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        btnS = findViewById(R.id.btnS)
        btnM = findViewById(R.id.btnM)
        btnL = findViewById(R.id.btnL)
        btnBuy = findViewById(R.id.buyNowBtn)



        val buttons = listOf(btnS, btnM, btnL)

        fun select(button: Button) {
            buttons.forEach {
                it.isSelected = (it == button)
                it.setTextColor(if (it.isSelected) Color.parseColor("#A45B39") else Color.parseColor("#222222"))
            }
        }

        btnBuy.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }

        btnS.setOnClickListener { select(btnS) }
        btnM.setOnClickListener { select(btnM) }
        btnL.setOnClickListener { select(btnL) }

        select(btnM)
    }
}