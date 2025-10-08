package com.example.a08102025_dev_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val button = findViewById<Button>(R.id.nextbutton)
        button.setOnClickListener{
            val input = findViewById<EditText>(R.id.inputid).text.toString()
            val intent = Intent (this, MainActivity2::class.java)
            intent.putExtra("INPUT", input)
            startActivity(intent)
            finish()
        }
    }
}