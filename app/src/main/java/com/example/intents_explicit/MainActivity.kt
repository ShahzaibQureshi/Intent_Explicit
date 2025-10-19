package com.example.intents_explicit

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val SwitchButton2 = findViewById<Button>(R.id.btnSwitchActivity2)
        SwitchButton2.setOnClickListener {
            //Open a new activity
        intent = Intent(applicationContext, MainActivity2::class.java)
            startActivity(intent)
        }
            }
}