package com.example.a08102025_dev_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)


        val inputtext = intent.extras?.getString("INPUT")
        findViewById<TextView>(R.id.entertext).setText(inputtext)
        findViewById<Button>(R.id.appCompatButton).setOnClickListener{
            val intent = Intent (this, MainActivity3::class.java)
            intent.putExtra("INPUT", inputtext)
            startActivity(intent)
            finish()
        }

    }
}